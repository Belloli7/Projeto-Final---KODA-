
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.unoesc.koda.model.Jogo;

/**
 * Repositorio responsavel pelas consultas e alteracoes do
 * catalogo de jogos da plataforma KODA.
 *
 * Utiliza Spring JDBC para acessar o PostgreSQL
 * e recuperar as informacoes dos jogos cadastrados.
 *
 * Disponibiliza operacoes para listar os jogos
 * ativos e consultar um jogo pelo identificador.
 *
 * As consultas utilizam parametros SQL para
 * evitar a concatenacao de dados fornecidos
 * pelos usuarios.
 */
@Repository
public class JogoRepository {

    private final JdbcTemplate jdbc;

    /**
     * Consulta SQL utilizada como base para
     * recuperar os dados dos jogos ativos.
     *
     * Relaciona as tabelas jogo, jogo_categoria
     * e categoria para obter os dados do catalogo
     * e as categorias associadas a cada jogo.
     */
    private static final String BASE_SELECT = """
        SELECT j.id, j.titulo, j.descricao, j.preco, j.imagem_url,
               COALESCE(string_agg(c.nome, ', ' ORDER BY c.nome), '') AS categorias
        FROM jogo j
        LEFT JOIN jogo_categoria jc ON jc.jogo_id = j.id
        LEFT JOIN categoria c ON c.id = jc.categoria_id
        WHERE j.ativo = TRUE
        """;

    /**
     * Converte os resultados das consultas SQL
     * em objetos da classe Jogo.
     *
     * O mapeamento inclui identificador, titulo,
     * descricao, preco, imagem e categorias.
     */
    private static final RowMapper<Jogo> MAPPER =
            (rs, rowNum) -> new Jogo(
                    rs.getLong("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBigDecimal("preco"),
                    rs.getString("imagem_url"),
                    rs.getString("categorias")
            );

    /**
     * Inicializa o repositorio de jogos.
     *
     * O JdbcTemplate e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param jdbc ferramenta utilizada para
     *             consultar o banco PostgreSQL
     */
    public JogoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Lista todos os jogos ativos cadastrados
     * no catalogo da plataforma KODA.
     *
     * Os resultados incluem as categorias
     * associadas a cada jogo e sao apresentados
     * em ordem alfabetica pelo titulo.
     *
     * Jogos inativos nao sao retornados.
     *
     * @return lista de jogos ativos do catalogo,
     *         ou lista vazia quando nao houver jogos
     */
    public List<Jogo> listarAtivos() {

        return jdbc.query(
                BASE_SELECT + " GROUP BY j.id ORDER BY j.titulo",
                MAPPER
        );
    }


    /** Categoria existente para uso no cadastro administrativo.
     * @param id identificador da categoria
     * @param nome nome exibido no formulario
     */
    public record CategoriaDisponivel(Long id, String nome) {}

    /** Lista as categorias ja cadastradas no PostgreSQL.
     * @return categorias existentes
     */
    public List<CategoriaDisponivel> listarCategorias() {
        return jdbc.query("SELECT id, nome FROM categoria ORDER BY nome",
                (rs, linha) -> new CategoriaDisponivel(
                        rs.getLong("id"), rs.getString("nome")));
    }

    /** Verifica a existencia da categoria antes da insercao do jogo.
     * @param categoriaId identificador da categoria
     * @return true se a categoria existe
     */
    public boolean categoriaExiste(Long categoriaId) {
        Integer total = jdbc.queryForObject(
                "SELECT COUNT(*) FROM categoria WHERE id = ?",
                Integer.class, categoriaId);
        return total != null && total > 0;
    }

    /**
     * Insere um jogo ativo e associa uma categoria existente.
     * O servico invocador abre a transacao atomica.
     * @param titulo nome do jogo
     * @param slug identificador textual unico
     * @param descricao texto descritivo
     * @param preco preco do jogo
     * @param imagemUrl imagem opcional
     * @param categoriaId categoria vinculada
     * @return jogo criado
     */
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
     * Exclusao logica: mantem os itens de pedidos e a biblioteca historica.
     * @param id identificador do jogo
     * @return true quando o jogo ativo foi desativado.
     */
    public boolean desativarJogo(Long id) {
        return jdbc.update("UPDATE jogo SET ativo = FALSE WHERE id = ? AND ativo = TRUE", id) == 1;
    }

    /**
     * Busca um jogo ativo pelo identificador.
     *
     * A consulta utiliza um parametro SQL
     * para localizar o jogo informado.
     *
     * Caso o jogo nao exista ou esteja inativo,
     * nenhum resultado sera retornado.
     *
     * @param id identificador do jogo
     * @return Optional contendo o jogo ativo
     *         encontrado ou Optional vazio
     */
    public Optional<Jogo> buscarAtivoPorId(long id) {

        List<Jogo> jogos = jdbc.query(
                BASE_SELECT + " AND j.id = ? GROUP BY j.id",
                MAPPER,
                id
        );

        return jogos.stream().findFirst();
    }
}
