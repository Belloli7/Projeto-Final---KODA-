
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa um item de um pedido de compra
 * da plataforma KODA.
 *
 * Relaciona um jogo a um pedido e armazena
 * o preco unitario registrado no momento
 * da compra.
 *
 * Demonstra encapsulamento por meio de atributos
 * privados e metodos publicos de consulta.
 */
public class ItemPedido {

    private final Long id;
    private final Long pedidoId;
    private final Long jogoId;
    private final BigDecimal precoUnitario;

    /**
     * Inicializa um item de pedido.
     *
     * @param id identificador do item
     * @param pedidoId identificador do pedido
     * @param jogoId identificador do jogo
     * @param precoUnitario preco do jogo na compra
     * @throws NullPointerException se algum
     *         argumento for nulo
     */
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

    /**
     * Retorna o identificador do item.
     *
     * @return identificador do item
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o identificador do pedido.
     *
     * @return identificador do pedido
     */
    public Long getPedidoId() {
        return pedidoId;
    }

    /**
     * Retorna o identificador do jogo.
     *
     * @return identificador do jogo
     */
    public Long getJogoId() {
        return jogoId;
    }

    /**
     * Retorna o preco unitario registrado
     * no momento da compra.
     *
     * @return preco unitario do item
     */
    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }
}
