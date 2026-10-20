package br.edu.unoesc.koda.repository;

import br.edu.unoesc.koda.model.Jogo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/** Consultas JDBC parametrizadas ao catalogo de jogos. */
@Repository
public class JogoRepository {
    private final JdbcTemplate jdbc;

    private static final String BASE_SELECT = """
        SELECT j.id, j.titulo, j.descricao, j.preco, j.imagem_url,
               COALESCE(string_agg(c.nome, ', ' ORDER BY c.nome), '') AS categorias
        FROM jogo j
        LEFT JOIN jogo_categoria jc ON jc.jogo_id = j.id
        LEFT JOIN categoria c ON c.id = jc.categoria_id
        WHERE j.ativo = TRUE
        """;

    private static final RowMapper<Jogo> MAPPER = (rs, rowNum) -> new Jogo(
        rs.getLong("id"),
        rs.getString("titulo"),
        rs.getString("descricao"),
        rs.getBigDecimal("preco"),
        rs.getString("imagem_url"),
        rs.getString("categorias")
    );

    public JogoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /** @return jogos ativos cadastrados, em ordem alfabetica. */
    public List<Jogo> listarAtivos() {
        return jdbc.query(BASE_SELECT + " GROUP BY j.id ORDER BY j.titulo", MAPPER);
    }

    /** @param id identificador do jogo @return jogo ativo, quando existente. */
    public Optional<Jogo> buscarAtivoPorId(long id) {
        List<Jogo> jogos = jdbc.query(
            BASE_SELECT + " AND j.id = ? GROUP BY j.id", MAPPER, id
        );
        return jogos.stream().findFirst();
    }
}
