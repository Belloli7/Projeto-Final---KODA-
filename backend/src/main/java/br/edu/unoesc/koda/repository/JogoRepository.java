
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.unoesc.koda.model.Jogo;

/** Executa consultas, cadastro, edição e desativação do catálogo no PostgreSQL. */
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

    private static final RowMapper<Jogo> MAPPER =
            (rs, rowNum) -> new Jogo(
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

    public List<Jogo> listarAtivos() {

        return jdbc.query(
                BASE_SELECT + " GROUP BY j.id ORDER BY j.titulo",
                MAPPER
        );
    }

    public record CategoriaDisponivel(Long id, String nome) {}

    public List<CategoriaDisponivel> listarCategorias() {
        return jdbc.query("SELECT id, nome FROM categoria ORDER BY nome",
                (rs, linha) -> new CategoriaDisponivel(
                        rs.getLong("id"), rs.getString("nome")));
    }

    public boolean categoriaExiste(Long categoriaId) {
        Integer total = jdbc.queryForObject(
                "SELECT COUNT(*) FROM categoria WHERE id = ?",
                Integer.class, categoriaId);
        return total != null && total > 0;
    }

    public Jogo cadastrarJogo(String titulo, String slug, String descricao,
            java.math.BigDecimal preco, String imagemUrl, Long categoriaId) {
        Long id = jdbc.queryForObject("""
                INSERT INTO jogo (titulo, slug, descricao, preco, imagem_url, ativo)
                VALUES (?, ?, ?, ?, ?, TRUE) RETURNING id
                """, Long.class, titulo, slug, descricao, preco, imagemUrl);
        jdbc.update("INSERT INTO jogo_categoria (jogo_id, categoria_id) VALUES (?, ?)",
                id, categoriaId);
        return buscarAtivoPorId(id)
                .orElseThrow(() -> new IllegalStateException("Jogo criado nao encontrado."));
    }

    /**
     * Deve ser chamado dentro de uma transação: atualiza o jogo ativo e substitui
     * suas categorias sem alterar item_pedido, pedido ou biblioteca.
     */
    public Optional<Jogo> editarJogo(Long id, String titulo, String descricao,
            java.math.BigDecimal preco, String imagemUrl, Long categoriaId) {
        int alterados = jdbc.update("""
                UPDATE jogo
                   SET titulo = ?, descricao = ?, preco = ?, imagem_url = ?
                 WHERE id = ? AND ativo = TRUE
                """, titulo, descricao, preco, imagemUrl, id);
        if (alterados == 0) return Optional.empty();
        jdbc.update("DELETE FROM jogo_categoria WHERE jogo_id = ?", id);
        jdbc.update("INSERT INTO jogo_categoria (jogo_id, categoria_id) VALUES (?, ?)",
                id, categoriaId);
        return buscarAtivoPorId(id);
    }

    /** Desativa com ativo = FALSE, preservando pedidos e bibliotecas. */
    public boolean desativarJogo(Long id) {
        return jdbc.update("UPDATE jogo SET ativo = FALSE WHERE id = ? AND ativo = TRUE", id) == 1;
    }

    public Optional<Jogo> buscarAtivoPorId(long id) {

        List<Jogo> jogos = jdbc.query(
                BASE_SELECT + " AND j.id = ? GROUP BY j.id",
                MAPPER,
                id
        );

        return jogos.stream().findFirst();
    }
}
