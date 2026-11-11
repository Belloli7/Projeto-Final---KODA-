
package br.edu.unoesc.koda.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.unoesc.koda.model.Jogo;

/** Consulta os jogos comprados na tabela biblioteca do PostgreSQL. */
@Repository
public class BibliotecaRepository {

    private final JdbcTemplate jdbc;

    public BibliotecaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Jogo> MAPPER =
            (rs, linha) -> new Jogo(
                    rs.getLong("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBigDecimal("preco"),
                    rs.getString("imagem_url"),
                    rs.getString("categorias")
            );

    /** A consulta retorna jogos do usuário autenticado, mesmo após desativação no catálogo. */
    public List<Jogo> listarPorUsuario(Long usuarioId) {

        String sql = """
            SELECT
                j.id,
                j.titulo,
                j.descricao,
                j.preco,
                j.imagem_url,
                COALESCE(
                    string_agg(
                        DISTINCT c.nome,
                        ', ' ORDER BY c.nome
                    ),
                    ''
                ) AS categorias
            FROM biblioteca b
            JOIN jogo j
                ON j.id = b.jogo_id
            LEFT JOIN jogo_categoria jc
                ON jc.jogo_id = j.id
            LEFT JOIN categoria c
                ON c.id = jc.categoria_id
            WHERE b.usuario_id = ?
            GROUP BY
                j.id,
                b.adquirido_em
            ORDER BY
                b.adquirido_em DESC,
                j.titulo
            """;

        return jdbc.query(sql, MAPPER, usuarioId);
    }
}
