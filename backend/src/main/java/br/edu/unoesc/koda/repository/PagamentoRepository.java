
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Persiste pagamentos fictícios e usa procedures do PostgreSQL. */
@Repository
public class PagamentoRepository {

    private final JdbcTemplate jdbc;

    public PagamentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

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

    /** A procedure confirma pagamento e aciona a liberação da biblioteca. */
    public void confirmarPagamento(Long pagamentoId) {

        String sql = "CALL sp_confirmar_pagamento(?)";

        jdbc.update(sql, pagamentoId);
    }
}
