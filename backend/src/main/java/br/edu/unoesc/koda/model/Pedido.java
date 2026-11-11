
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/** Representa um pedido com status ABERTO, PAGO ou CANCELADO. */
public class Pedido {

    private final Long id;
    private final Long usuarioId;
    private final String status;
    private final BigDecimal valorTotal;

    public Pedido(
            Long id,
            Long usuarioId,
            String status,
            BigDecimal valorTotal) {

        this.id = Objects.requireNonNull(id);
        this.usuarioId = Objects.requireNonNull(usuarioId);
        this.status = Objects.requireNonNull(status);
        this.valorTotal = Objects.requireNonNull(valorTotal);
    }

    public Long getId() {
        return id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }
}
