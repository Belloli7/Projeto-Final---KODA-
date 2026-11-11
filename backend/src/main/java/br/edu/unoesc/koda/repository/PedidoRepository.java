
package br.edu.unoesc.koda.repository;

import br.edu.unoesc.koda.model.Pedido;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/** Persiste pedidos, itens, preços e histórico de compras. */
@Repository
public class PedidoRepository {

    private final JdbcTemplate jdbc;

    public PedidoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Pedido> MAPPER =
            (rs, linha) -> new Pedido(
                    rs.getLong("id"),
                    rs.getLong("usuario_id"),
                    rs.getString("status"),
                    rs.getBigDecimal("valor_total")
            );

    public List<Pedido> listarPorUsuario(Long usuarioId) {

        String sql = """
            SELECT id, usuario_id, status, valor_total
            FROM pedido
            WHERE usuario_id = ?
            ORDER BY id DESC
            """;

        return jdbc.query(sql, MAPPER, usuarioId);
    }

    public Optional<Pedido> buscarPorIdEUsuario(
            Long pedidoId,
            Long usuarioId) {

        String sql = """
            SELECT id, usuario_id, status, valor_total
            FROM pedido
            WHERE id = ?
              AND usuario_id = ?
            """;

        List<Pedido> pedidos = jdbc.query(
                sql,
                MAPPER,
                pedidoId,
                usuarioId
        );

        return pedidos.stream().findFirst();
    }

    public Long criarPedido(Long usuarioId) {

        String sql = """
            INSERT INTO pedido (usuario_id)
            VALUES (?)
            RETURNING id
            """;

        return jdbc.queryForObject(
                sql,
                Long.class,
                usuarioId
        );
    }

    /** Invoca a procedure SQL de cancelamento do pedido ABERTO. */
    public void cancelarPedido(Long pedidoId) {
        jdbc.update("CALL sp_cancelar_pedido(?)", pedidoId);
    }

    public int adicionarJogo(
            Long pedidoId,
            Long jogoId) {

        String sql = """
            INSERT INTO item_pedido
                (pedido_id, jogo_id, preco_unitario)
            SELECT
                p.id,
                j.id,
                j.preco
            FROM pedido p
            JOIN jogo j
                ON j.id = ?
                AND j.ativo = TRUE
            WHERE p.id = ?
              AND p.status = 'ABERTO'
            """;

        return jdbc.update(
                sql,
                jogoId,
                pedidoId
        );
    }

    public int atualizarTotal(Long pedidoId) {

        String sql = """
            UPDATE pedido p
            SET valor_total = (
                SELECT COALESCE(
                    SUM(ip.preco_unitario), 0
                )
                FROM item_pedido ip
                WHERE ip.pedido_id = p.id
            )
            WHERE p.id = ?
              AND p.status = 'ABERTO'
            """;

        return jdbc.update(sql, pedidoId);
    }
}
