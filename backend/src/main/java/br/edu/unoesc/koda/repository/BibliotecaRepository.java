
package br.edu.unoesc.koda.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.unoesc.koda.model.Jogo;

/**
 * Repositorio responsavel pela consulta da biblioteca
 * de jogos adquiridos pelos clientes da plataforma KODA.
 *
 * Utiliza Spring JDBC para acessar o PostgreSQL
 * e recuperar os jogos pertencentes a cada usuario.
 *
 * Os dados sao obtidos das tabelas biblioteca,
 * jogo, jogo_categoria e categoria.
 *
 * Os resultados sao convertidos em objetos Jogo,
 * utilizados pela API da plataforma.
 */
@Repository
public class BibliotecaRepository {

    private final JdbcTemplate jdbc;

    /**
     * Inicializa o repositorio da biblioteca.
     *
     * O JdbcTemplate e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param jdbc ferramenta utilizada para
     *             consultar o banco PostgreSQL
     */
    public BibliotecaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Converte os resultados das consultas SQL
     * em objetos da classe Jogo.
     *
     * Cada objeto contem o identificador, titulo,
     * descricao, preco, imagem e categorias do jogo.
     */
    private static final RowMapper<Jogo> MAPPER =
            (rs, linha) -> new Jogo(
                    rs.getLong("id"),
                    rs.getString("titulo"),
                    rs.getString("descricao"),
                    rs.getBigDecimal("preco"),
                    rs.getString("imagem_url"),
                    rs.getString("categorias")
            );

    /**
     * Lista os jogos adquiridos por um usuario.
     *
     * A consulta relaciona a biblioteca do cliente
     * com os jogos e suas respectivas categorias.
     *
     * Os jogos sao ordenados pela data de aquisicao,
     * do mais recente para o mais antigo.
     *
     * As categorias de cada jogo sao agrupadas
     * em uma unica informacao textual.
     *
     * A consulta utiliza um parametro SQL para
     * filtrar os resultados pelo identificador
     * do usuario.
     *
     * O identificador do usuario deve ser obtido
     * do JWT validado pelo Spring Security,
     * na camada Controller.
     *
     * @param usuarioId identificador do cliente
     *                  proprietario da biblioteca
     * @return lista dos jogos adquiridos pelo cliente,
     *         ou lista vazia quando nao houver jogos
     */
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
