
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PedidoRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico responsavel pelas regras de negocio
 * dos pedidos de compra da plataforma KODA.
 *
 * Realiza a validacao dos jogos selecionados,
 * impede a repeticao de jogos em um pedido
 * e coordena o registro da compra no PostgreSQL.
 *
 * Tambem permite consultar o historico
 * de pedidos de um cliente autenticado.
 *
 * A criacao dos pedidos utiliza transacoes
 * para manter a consistencia dos dados.
 */
@Service
public class PedidoService {

    private final PedidoRepository repository;

    /**
     * Inicializa o servico de pedidos.
     *
     * O repositorio e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param repository repositorio responsavel
     *                   pela persistencia dos pedidos
     */
    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    /**
     * Cria um pedido com os jogos selecionados
     * pelo cliente da plataforma KODA.
     *
     * Inicialmente, verifica se o identificador
     * do usuario e valido e se foram selecionados
     * jogos para a compra.
     *
     * Valida os identificadores dos jogos e
     * utiliza um HashSet para impedir que um
     * mesmo jogo seja repetido no pedido.
     *
     * Em seguida, registra o pedido, adiciona
     * os jogos ativos e atualiza o valor total,
     * utilizando os precos registrados no banco.
     *
     * Todas as operacoes de criacao sao executadas
     * dentro de uma unica transacao no PostgreSQL.
     *
     * Se ocorrer uma excecao durante a operacao,
     * a transacao sera revertida, evitando
     * o registro de pedidos incompletos.
     *
     * @param usuarioId identificador do comprador
     * @param jogoIds lista de identificadores
     *                dos jogos selecionados
     * @return pedido criado com identificador,
     *         status e valor total calculado
     * @throws IllegalArgumentException quando
     *         o usuario for invalido, a lista
     *         estiver vazia, houver jogos repetidos
     *         ou algum jogo estiver indisponivel
     * @throws IllegalStateException quando
     *         nao for possivel atualizar ou
     *         recuperar o pedido criado
     */
    @Transactional
    public Pedido criarPedido(
            Long usuarioId,
            List<Long> jogoIds) {

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Usuario invalido."
            );
        }

        if (jogoIds == null || jogoIds.isEmpty()) {
            throw new IllegalArgumentException(
                "Selecione pelo menos um jogo."
            );
        }

        Set<Long> jogosUnicos = new HashSet<>();

        for (Long jogoId : jogoIds) {

            if (jogoId == null || jogoId <= 0) {
                throw new IllegalArgumentException(
                    "Identificador de jogo invalido."
                );
            }

            if (!jogosUnicos.add(jogoId)) {
                throw new IllegalArgumentException(
                    "Nao e permitido repetir jogos no pedido."
                );
            }
        }

        Long pedidoId = repository.criarPedido(usuarioId);

        for (Long jogoId : jogoIds) {

            int inseridos = repository.adicionarJogo(
                pedidoId,
                jogoId
            );

            if (inseridos != 1) {
                throw new IllegalArgumentException(
                    "Jogo inexistente ou indisponivel: "
                    + jogoId
                );
            }
        }

        int atualizados = repository.atualizarTotal(
            pedidoId
        );

        if (atualizados != 1) {
            throw new IllegalStateException(
                "Nao foi possivel atualizar o pedido."
            );
        }

        return repository.buscarPorIdEUsuario(
                pedidoId,
                usuarioId
        ).orElseThrow(() -> new IllegalStateException(
            "Pedido criado nao foi encontrado."
        ));
    }

    /**
     * Cancela um pedido apenas se pertencer ao usuario JWT e estiver ABERTO.
     * Nao estorna pagamentos ja aprovados; utiliza procedure transacional SQL.
     * @param usuarioId identificador extraido do JWT
     * @param pedidoId identificador do pedido a cancelar
     * @return pedido atualizado com status CANCELADO
     * @throws IllegalArgumentException quando pedido nao pertence ao cliente ou nao esta aberto
     */
    @Transactional
    public Pedido cancelarPedido(Long usuarioId, Long pedidoId) {
        if (usuarioId == null || usuarioId <= 0 || pedidoId == null || pedidoId <= 0) {
            throw new IllegalArgumentException("Usuario ou pedido invalido.");
        }
        Pedido pedido = repository.buscarPorIdEUsuario(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido nao encontrado para esta conta."));
        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new IllegalArgumentException("Somente pedidos abertos podem ser cancelados.");
        }
        repository.cancelarPedido(pedidoId);
        return repository.buscarPorIdEUsuario(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalStateException("Pedido cancelado nao encontrado."));
    }

    /**
     * Consulta o historico de pedidos de um cliente.
     *
     * Verifica se o identificador do usuario
     * informado e valido antes de realizar
     * a consulta no PostgreSQL.
     *
     * O repositorio retorna somente os pedidos
     * associados ao usuario informado.
     *
     * O identificador deve ser obtido do JWT
     * validado pelo Spring Security na camada
     * Controller.
     *
     * Os resultados sao organizados do pedido
     * mais recente para o mais antigo.
     *
     * @param usuarioId identificador do cliente
     *                  autenticado na plataforma
     * @return lista de pedidos pertencentes
     *         ao cliente ou lista vazia
     *         quando nao houver pedidos
     * @throws IllegalArgumentException quando
     *         o identificador do usuario for invalido
     */
    public List<Pedido> listarPedidos(Long usuarioId) {

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        return repository.listarPorUsuario(usuarioId);
    }
}
