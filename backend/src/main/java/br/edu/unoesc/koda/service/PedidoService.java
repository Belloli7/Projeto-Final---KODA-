
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PedidoRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Controla criação, histórico e cancelamento de pedidos. */
@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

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

    /** Somente o dono cancela pedidos ABERTOS; pedidos PAGOS permanecem. */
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

    public List<Pedido> listarPedidos(Long usuarioId) {

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        return repository.listarPorUsuario(usuarioId);
    }
}
