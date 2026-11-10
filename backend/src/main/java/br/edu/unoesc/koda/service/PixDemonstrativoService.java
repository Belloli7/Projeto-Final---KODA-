package br.edu.unoesc.koda.service;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PedidoRepository;

/**
 * Liga dois dispositivos durante uma simulacao academica de PIX.
 * Um token aleatorio, unico e temporario autoriza apenas um pagamento ficticio.
 * Nao ha chaves PIX, bancos, transferencias ou valores financeiros reais.
 * Os tokens existem somente na memoria e nao sobrevivem ao reinicio do backend.
 */
@Service
public class PixDemonstrativoService {

    private static final Duration VALIDADE = Duration.ofMinutes(5);
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private final Map<String, FluxoPix> fluxos = new ConcurrentHashMap<>();
    private final PedidoRepository pedidos;
    private final PagamentoService pagamentos;
    private final String baseUrlConfigurada;

    /**
     * @param pedidos repositorio de pedidos
     * @param pagamentos servico existente de pagamento ficticio
     * @param baseUrlConfigurada URL publica opcional do KODA acessivel pelo celular
     */
    public PixDemonstrativoService(PedidoRepository pedidos,
            PagamentoService pagamentos,
            @Value("${koda.pix.base-url:}") String baseUrlConfigurada) {
        this.pedidos = pedidos;
        this.pagamentos = pagamentos;
        this.baseUrlConfigurada = baseUrlConfigurada;
    }

    /** Sessao de simulacao vinculada ao dono do pedido, com prazo e estado. */
    private static final class FluxoPix {
        final Long pedidoId;
        final Long usuarioId;
        final Instant expiraEm;
        String status = "PENDENTE";

        FluxoPix(Long pedidoId, Long usuarioId) {
            this.pedidoId = pedidoId;
            this.usuarioId = usuarioId;
            this.expiraEm = Instant.now().plus(VALIDADE);
        }
    }

    /** Dados de exibicao do QR Code da nova sessao. */
    public record NovoPix(String token, String url, String status, long validadeSegundos) {}

    /**
     * Cria uma autorizacao temporaria para um pedido ABERTO do proprio cliente.
     * @param pedidoId identificador do pedido
     * @param usuarioId identificador recuperado do JWT
     * @return token secreto, URL do celular e validade em segundos
     */
    public NovoPix criar(Long pedidoId, Long usuarioId) {
        if (pedidoId == null || pedidoId <= 0 || usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException("Pedido ou cliente invalido.");
        }
        Pedido pedido = pedidos.buscarPorIdEUsuario(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido nao encontrado para esta conta."));
        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Somente pedidos ABERTOS podem gerar PIX demonstrativo.");
        }
        fluxos.entrySet().removeIf(e -> Instant.now().isAfter(e.getValue().expiraEm));
        // Novo QR invalida sessoes anteriores para o mesmo pedido.
        fluxos.entrySet().removeIf(e -> e.getValue().pedidoId.equals(pedidoId));
        byte[] bytes = new byte[32];
        ALEATORIO.nextBytes(bytes);
        String token = HexFormat.of().formatHex(bytes);
        fluxos.put(token, new FluxoPix(pedidoId, usuarioId));
        return new NovoPix(token, baseUrl() + "/pix-demo/" + token, "PENDENTE", VALIDADE.toSeconds());
    }

    /**
     * Consulta status somente com o JWT do mesmo proprietario.
     * @param pedidoId pedido da sessao
     * @param usuarioId proprietario extraido do JWT
     * @param token token vinculado ao QR Code
     * @return estado PENDENTE, REALIZADO, EXPIRADO ou ERRO
     */
    public String status(Long pedidoId, Long usuarioId, String token) {
        FluxoPix fluxo = fluxos.get(token);
        if (fluxo == null || !fluxo.pedidoId.equals(pedidoId) || !fluxo.usuarioId.equals(usuarioId)) {
            throw new IllegalArgumentException("PIX demonstrativo nao encontrado para este cliente.");
        }
        synchronized (fluxo) {
            if ("REALIZADO".equals(fluxo.status)) return "REALIZADO";
            if (Instant.now().isAfter(fluxo.expiraEm)) return "EXPIRADO";
            return fluxo.status;
        }
    }

    /**
     * Confirma simulacao uma unica vez, apos o celular abrir o QR.
     * A autorizacao e o token secreto temporario; nao e uma cobranca real.
     * @param token codigo aleatorio de 256 bits contido no link escaneado
     * @return status REALIZADO quando a procedure SQL confirmar o pagamento ficticio
     */
    public String confirmar(String token) {
        if (token == null || !token.matches("[0-9a-f]{64}")) {
            throw new IllegalArgumentException("Codigo QR invalido.");
        }
        FluxoPix fluxo = fluxos.get(token);
        if (fluxo == null) {
            throw new IllegalArgumentException("Codigo QR desconhecido ou expirado.");
        }
        synchronized (fluxo) {
            if ("REALIZADO".equals(fluxo.status)) {
                return "REALIZADO"; // Requisicao repetida nao duplica o pagamento.
            }
            if (Instant.now().isAfter(fluxo.expiraEm)) {
                throw new IllegalArgumentException("QR expirado. Gere outro no KODA.");
            }
            if (!"PENDENTE".equals(fluxo.status)) {
                throw new IllegalArgumentException("Este QR nao pode mais ser utilizado.");
            }
            // A validacao do dono, estados e valores ocorre no servico existente,
            // que possui transacao e usa as procedures/triggers do PostgreSQL.
            try {
                pagamentos.realizarPagamento(fluxo.pedidoId, fluxo.usuarioId);
                fluxo.status = "REALIZADO";
                return fluxo.status;
            } catch (RuntimeException erro) {
                fluxo.status = "ERRO";
                throw new IllegalArgumentException("Nao foi possivel confirmar a simulacao.", erro);
            }
        }
    }

    /**
     * URL do KODA que o celular pode abrir na mesma rede local.
     * Override opcional: koda.pix.base-url=http://IP-DO-PC:8080.
     */
    private String baseUrl() {
        String configurada = baseUrlConfigurada == null ? "" : baseUrlConfigurada.trim();
        if (!configurada.isEmpty()) {
            if (!configurada.matches("https?://[a-zA-Z0-9.:-]+")) {
                throw new IllegalStateException("koda.pix.base-url deve ser uma origem HTTP(S) sem caminho.");
            }
            return configurada.replaceAll("/+$", "");
        }
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            List<NetworkInterface> ativas = new ArrayList<>();
            while (interfaces != null && interfaces.hasMoreElements()) {
                NetworkInterface rede = interfaces.nextElement();
                if (rede.isUp() && !rede.isLoopback() && !rede.isVirtual()) ativas.add(rede);
            }
            ativas.sort(Comparator.comparingInt(rede -> {
                String nome = (rede.getName() + " " + rede.getDisplayName()).toLowerCase();
                return nome.contains("wi-fi") || nome.contains("wifi")
                    || nome.contains("wireless") || nome.contains("wlan") ? 0 : 1;
            }));
            for (NetworkInterface rede : ativas) {
                Enumeration<InetAddress> enderecos = rede.getInetAddresses();
                while (enderecos.hasMoreElements()) {
                    InetAddress ip = enderecos.nextElement();
                    if (ip instanceof Inet4Address && ip.isSiteLocalAddress()) {
                        return "http://" + ip.getHostAddress() + ":8080";
                    }
                }
            }
        } catch (Exception erro) {
            // O navegador recebe uma URL de fallback para verificacao local.
        }
        return "http://localhost:8080";
    }
}
