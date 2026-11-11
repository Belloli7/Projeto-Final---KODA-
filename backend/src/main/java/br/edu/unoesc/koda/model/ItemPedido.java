
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/** Registra um jogo e seu preço histórico em determinado pedido. */
public class ItemPedido {

    private final Long id;
    private final Long pedidoId;
    private final Long jogoId;
    private final BigDecimal precoUnitario;

    public ItemPedido(
            Long id,
            Long pedidoId,
            Long jogoId,
            BigDecimal precoUnitario) {

        this.id = Objects.requireNonNull(id);
        this.pedidoId = Objects.requireNonNull(pedidoId);
        this.jogoId = Objects.requireNonNull(jogoId);
        this.precoUnitario = Objects.requireNonNull(
                precoUnitario
        );
    }

    public Long getId() {
        return id;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public Long getJogoId() {
        return jogoId;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }
}
