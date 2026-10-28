
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa um pedido de compra na plataforma KODA.
 *
 * Armazena o identificador do pedido, o cliente
 * responsavel, o status e o valor total da compra.
 *
 * Demonstra encapsulamento por meio de atributos
 * privados e metodos publicos de consulta.
 */
public class Pedido {

    private final Long id;
    private final Long usuarioId;
    private final String status;
    private final BigDecimal valorTotal;

    /**
     * Inicializa um pedido com os dados registrados
     * no banco de dados PostgreSQL.
     *
     * @param id identificador do pedido
     * @param usuarioId identificador do cliente
     * @param status situacao atual do pedido
     * @param valorTotal valor total da compra
     * @throws NullPointerException se algum
     *         argumento for nulo
     */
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

    /**
     * Retorna o identificador do pedido.
     *
     * @return identificador do pedido
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o identificador do cliente
     * responsavel pelo pedido.
     *
     * @return identificador do cliente
     */
    public Long getUsuarioId() {
        return usuarioId;
    }

    /**
     * Retorna a situacao atual do pedido.
     *
     * @return ABERTO, PAGO ou CANCELADO
     */
    public String getStatus() {
        return status;
    }

    /**
     * Retorna o valor total do pedido.
     *
     * @return valor total da compra
     */
    public BigDecimal getValorTotal() {
        return valorTotal;
    }
}
