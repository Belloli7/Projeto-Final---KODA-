
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PagamentoRepository;
import br.edu.unoesc.koda.repository.PedidoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Aplica as regras de pagamento exclusivamente simulado. */
@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoRepository pedidoRepository;

    public PagamentoService(
            PagamentoRepository pagamentoRepository,
            PedidoRepository pedidoRepository) {

        this.pagamentoRepository = pagamentoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    /** Só confirma pedidos ABERTOS com itens e valores consistentes. */
    @Transactional
    public Long realizarPagamento(
            Long pedidoId,
            Long usuarioId) {

        if (pedidoId == null || pedidoId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do pedido invalido."
            );
        }

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        Pedido pedido = pedidoRepository
                .buscarPorIdEUsuario(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                    "Pedido nao encontrado para este usuario."
                ));

        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new IllegalArgumentException(
                "O pedido nao esta aberto para pagamento."
            );
        }

        Long pagamentoId = pagamentoRepository
                .criarPagamentoPendente(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                    "Nao foi possivel criar o pagamento."
                ));

        pagamentoRepository.confirmarPagamento(
                pagamentoId
        );

        return pagamentoId;
    }
}
