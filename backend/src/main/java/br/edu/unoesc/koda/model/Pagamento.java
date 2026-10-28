
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Representa um pagamento simulado na plataforma KODA.
 *
 * Armazena os dados de pagamento associados
 * a um pedido realizado por um cliente.
 *
 * Os pagamentos sao ficticios e nao envolvem
 * transacoes financeiras reais.
 *
 * Demonstra encapsulamento por meio de atributos
 * privados e metodos publicos de consulta.
 */
public class Pagamento {

    private final Long id;
    private final Long pedidoId;
    private final String formaPagamento;
    private final BigDecimal valor;
    private final String status;

    /**
     * Inicializa um pagamento com os dados
     * registrados no PostgreSQL.
     *
     * @param id identificador do pagamento
     * @param pedidoId identificador do pedido
     * @param formaPagamento forma de pagamento simulada
     * @param valor valor registrado no pagamento
     * @param status situacao atual do pagamento
     * @throws NullPointerException se algum
     *         argumento for nulo
     */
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

    /**
     * Retorna o identificador do pagamento.
     *
     * @return identificador do pagamento
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o pedido associado ao pagamento.
     *
     * @return identificador do pedido
     */
    public Long getPedidoId() {
        return pedidoId;
    }

    /**
     * Retorna a forma de pagamento utilizada.
     *
     * @return forma de pagamento SIMULADO
     */
    public String getFormaPagamento() {
        return formaPagamento;
    }

    /**
     * Retorna o valor do pagamento.
     *
     * @return valor registrado no pagamento
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     * Retorna a situacao atual do pagamento.
     *
     * @return status do pagamento
     */
    public String getStatus() {
        return status;
    }
}
