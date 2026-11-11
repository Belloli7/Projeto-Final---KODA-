
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/** Representa um pagamento simulado associado a um pedido. */
public class Pagamento {

    private final Long id;
    private final Long pedidoId;
    private final String formaPagamento;
    private final BigDecimal valor;
    private final String status;

    public Pagamento(
            Long id,
            Long pedidoId,
            String formaPagamento,
            BigDecimal valor,
            String status) {

        this.id = Objects.requireNonNull(id);
        this.pedidoId = Objects.requireNonNull(pedidoId);
        this.formaPagamento = Objects.requireNonNull(
                formaPagamento
        );
        this.valor = Objects.requireNonNull(valor);
        this.status = Objects.requireNonNull(status);
    }

    public Long getId() {
        return id;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public String getStatus() {
        return status;
    }
}
