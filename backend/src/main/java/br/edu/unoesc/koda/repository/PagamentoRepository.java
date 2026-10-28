
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Repositorio responsavel pela persistencia
 * dos pagamentos simulados da plataforma KODA.
 *
 * Utiliza Spring JDBC para executar comandos SQL
 * e acessar os dados armazenados no PostgreSQL.
 *
 * Permite registrar pagamentos pendentes e
 * confirmar pagamentos por meio da stored procedure
 * sp_confirmar_pagamento.
 *
 * Os pagamentos realizados pelo KODA sao ficticios
 * e nao envolvem transacoes financeiras reais.
 */
@Repository
public class PagamentoRepository {

    private final JdbcTemplate jdbc;

    /**
     * Inicializa o repositorio de pagamentos.
     *
     * O JdbcTemplate e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param jdbc ferramenta de acesso
     *             ao banco de dados PostgreSQL
     */
    public PagamentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Registra um pagamento simulado pendente
     * para um pedido pertencente ao usuario.
     *
     * Antes da insercao, o comando SQL verifica:
     *
     * <ul>
     *   <li>Se o pedido existe;</li>
     *   <li>Se pertence ao usuario informado;</li>
     *   <li>Se o pedido esta com status ABERTO;</li>
     *   <li>Se o valor total e maior que zero;</li>
     *   <li>Se o pedido possui itens;</li>
     *   <li>Se o total corresponde a soma dos itens.</li>
     * </ul>
     *
     * A restricao de unicidade do banco impede
     * dois pagamentos para o mesmo pedido.
     *
     * Caso o pagamento seja inserido, seu
     * identificador e retornado pelo PostgreSQL.
     *
     * @param pedidoId identificador do pedido
     * @param usuarioId identificador do comprador
     * @return Optional contendo o identificador
     *         do pagamento criado, ou Optional vazio
     *         quando nenhuma insercao for realizada
     */
    public Optional<Long> criarPagamentoPendente(
            Long pedidoId,
            Long usuarioId) {

        String sql = """
            INSERT INTO pagamento (pedido_id, valor)
            SELECT p.id, p.valor_total
            FROM pedido p
            WHERE p.id = ?
              AND p.usuario_id = ?
              AND p.status = 'ABERTO'
              AND p.valor_total > 0
              AND EXISTS (
                  SELECT 1
                  FROM item_pedido ip
                  WHERE ip.pedido_id = p.id
              )
              AND p.valor_total = (
                  SELECT SUM(ip.preco_unitario)
                  FROM item_pedido ip
                  WHERE ip.pedido_id = p.id
              )
            ON CONFLICT (pedido_id) DO NOTHING
            RETURNING id
            """;

        List<Long> pagamentos = jdbc.query(
                sql,
                (rs, linha) -> rs.getLong("id"),
                pedidoId,
                usuarioId
        );

        return pagamentos.stream().findFirst();
    }

    /**
     * Confirma um pagamento simulado utilizando
     * a stored procedure do PostgreSQL.
     *
     * A procedure sp_confirmar_pagamento verifica
     * as condicoes de pagamento do pedido e
     * atualiza os respectivos status.
     *
     * Quando a confirmacao e concluida,
     * o pagamento passa para APROVADO
     * e o pedido passa para PAGO.
     *
     * A mudanca de status do pedido aciona
     * a trigger responsavel por liberar
     * os jogos na biblioteca do comprador.
     *
     * A verificacao de propriedade do pedido
     * deve ocorrer na camada de servico
     * antes da chamada deste metodo.
     *
     * @param pagamentoId identificador do pagamento
     */
    public void confirmarPagamento(Long pagamentoId) {

        String sql = "CALL sp_confirmar_pagamento(?)";

        jdbc.update(sql, pagamentoId);
    }
}
