
package br.edu.unoesc.koda.repository;

import br.edu.unoesc.koda.model.Pedido;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Repositorio responsavel pela persistencia
 * e consulta dos pedidos da plataforma KODA.
 *
 * Realiza operacoes SQL no PostgreSQL utilizando
 * JdbcTemplate, disponibilizado pelo Spring JDBC.
 *
 * Permite criar pedidos, adicionar jogos,
 * calcular valores e consultar o historico
 * de compras dos clientes.
 */
@Repository
public class PedidoRepository {

    private final JdbcTemplate jdbc;

    /**
     * Inicializa o repositorio de pedidos.
     *
     * @param jdbc ferramenta utilizada para
     *             executar comandos no banco de dados
     */
    public PedidoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Converte os resultados das consultas SQL
     * em objetos da classe Pedido.
     */
    private static final RowMapper<Pedido> MAPPER =
            (rs, linha) -> new Pedido(
                    rs.getLong("id"),
                    rs.getLong("usuario_id"),
                    rs.getString("status"),
                    rs.getBigDecimal("valor_total")
            );

    /**
     * Lista os pedidos pertencentes a um usuario.
     *
     * Os pedidos sao apresentados do mais recente
     * para o mais antigo, considerando o identificador.
     *
     * @param usuarioId identificador do usuario
     * @return lista de pedidos do usuario
     */
    public List<Pedido> listarPorUsuario(Long usuarioId) {

        String sql = """
            SELECT id, usuario_id, status, valor_total
            FROM pedido
            WHERE usuario_id = ?
            ORDER BY id DESC
            """;

        return jdbc.query(sql, MAPPER, usuarioId);
    }

    /**
     * Busca um pedido pelo identificador,
     * verificando se pertence ao usuario informado.
     *
     * Essa consulta auxilia na protecao contra
     * acesso a pedidos de outros clientes.
     *
     * @param pedidoId identificador do pedido
     * @param usuarioId identificador do usuario
     * @return pedido encontrado ou Optional vazio
     */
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

    /**
     * Cria um novo pedido para um usuario cadastrado.
     *
     * O PostgreSQL define automaticamente
     * o status inicial ABERTO e o valor total zero.
     *
     * O identificador gerado pelo banco e retornado
     * para permitir a inclusao dos itens da compra.
     *
     * @param usuarioId identificador do comprador
     * @return identificador do pedido criado
     */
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

    /**
     * Cancela um pedido aberto pela procedure existente do PostgreSQL.
     * A verificacao de titularidade acontece previamente no servico.
     * @param pedidoId identificador do pedido a cancelar
     */
    public void cancelarPedido(Long pedidoId) {
        jdbc.update("CALL sp_cancelar_pedido(?)", pedidoId);
    }

    /**
     * Adiciona um jogo ativo a um pedido aberto.
     *
     * O preco e consultado diretamente na tabela
     * jogo e registrado na tabela item_pedido.
     *
     * Isso permite preservar o preco utilizado
     * no momento da compra, mesmo que o valor
     * do catalogo seja alterado posteriormente.
     *
     * @param pedidoId identificador do pedido
     * @param jogoId identificador do jogo
     * @return quantidade de itens inseridos
     */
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

    /**
     * Recalcula o valor total de um pedido aberto.
     *
     * Soma os precos unitarios registrados
     * na tabela item_pedido e atualiza
     * o valor total na tabela pedido.
     *
     * Caso nao existam itens, a soma sera zero.
     *
     * Somente pedidos com status ABERTO
     * podem ter o total atualizado.
     *
     * @param pedidoId identificador do pedido
     * @return quantidade de pedidos atualizados
     */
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
