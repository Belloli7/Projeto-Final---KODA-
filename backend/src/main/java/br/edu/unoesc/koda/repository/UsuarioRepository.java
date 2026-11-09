
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * Repositorio responsavel pela persistencia
 * e consulta dos usuarios da plataforma KODA.
 *
 * Utiliza Spring JDBC para realizar operacoes
 * no banco de dados PostgreSQL.
 *
 * Disponibiliza funcionalidades para verificar
 * emails cadastrados, registrar novos clientes
 * e consultar dados utilizados na autenticacao.
 *
 * As senhas sao armazenadas na forma de hash,
 * e nao em texto puro.
 */
@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbc;

    /**
     * Inicializa o repositorio de usuarios.
     *
     * O JdbcTemplate e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param jdbc ferramenta utilizada para
     *             acessar o banco PostgreSQL
     */
    public UsuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Verifica se um endereco de email
     * ja esta cadastrado na plataforma.
     *
     * A comparacao ignora diferencas entre
     * letras maiusculas e minusculas.
     *
     * O metodo auxilia na validacao do cadastro
     * para evitar emails duplicados.
     *
     * @param email endereco de email consultado
     * @return true quando o email estiver
     *         cadastrado ou false caso contrario
     */
    public boolean emailJaCadastrado(String email) {

        Integer quantidade = jdbc.queryForObject(
            "SELECT COUNT(*) FROM usuario WHERE LOWER(email) = LOWER(?)",
            Integer.class,
            email
        );

        return quantidade != null && quantidade > 0;
    }

    /**
     * Registra um novo cliente na plataforma KODA.
     *
     * O usuario e cadastrado automaticamente
     * com o perfil CLIENTE.
     *
     * A senha recebida deve estar previamente
     * protegida por hash na camada de servico.
     *
     * O identificador gerado pelo PostgreSQL
     * e retornado apos a insercao.
     *
     * @param nome nome do cliente
     * @param email endereco de email do cliente
     * @param senhaHash hash da senha do cliente
     * @return identificador do cliente cadastrado
     */
    public Long salvarCliente(
            String nome,
            String email,
            String senhaHash) {

        String sql = """
            INSERT INTO usuario
                (nome, email, senha_hash, perfil)
            VALUES (?, ?, ?, 'CLIENTE')
            RETURNING id
            """;

        return jdbc.queryForObject(
            sql,
            Long.class,
            nome,
            email,
            senhaHash
        );
    }

    /**
     * Representa os dados internos utilizados
     * no processo de autenticacao dos usuarios.
     *
     * Armazena o identificador, nome, email,
     * hash da senha e perfil de acesso.
     *
     * Esses dados sao utilizados internamente
     * para validar as credenciais do usuario.
     *
     * @param id identificador do usuario
     * @param nome nome do usuario
     * @param email endereco de email
     * @param senhaHash hash da senha armazenada
     * @param perfil perfil CLIENTE ou ADMIN
     */
    public record DadosLogin(
            Long id,
            String nome,
            String email,
            String senhaHash,
            String perfil,
            String apelido
    ) {}

    /**
     * Busca um usuario cadastrado pelo email.
     *
     * A consulta ignora diferencas entre letras
     * maiusculas e minusculas no endereco.
     *
     * Quando o usuario e encontrado, retorna
     * os dados necessarios para a autenticacao.
     *
     * O hash da senha sera utilizado pela camada
     * de servico para verificar a senha informada.
     *
     * @param email endereco informado no login
     * @return Optional contendo os dados do usuario
     *         encontrado ou Optional vazio
     */
    public Optional<DadosLogin> buscarPorEmail(String email) {

        String sql = """
            SELECT id, nome, email, senha_hash, perfil, apelido
            FROM usuario
            WHERE LOWER(email) = LOWER(?)
            """;

        List<DadosLogin> usuarios = jdbc.query(
            sql,
            (rs, linha) -> new DadosLogin(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("senha_hash"),
                rs.getString("perfil"),
                rs.getString("apelido")
            ),
            email
        );

        return usuarios.stream().findFirst();
    }

    /**
     * Dados publicos do perfil, sem informacoes de senha.
     * O ID e sempre fornecido pelo JWT validado na API.
     */
    public record DadosPerfil(Long id, String nome, String email, String perfil, String apelido) {}

    public Optional<DadosPerfil> buscarPerfilPorId(Long id) {
        String sql = """
            SELECT id, nome, email, perfil, apelido
            FROM usuario
            WHERE id = ?
            """;
        return jdbc.query(sql, (rs, linha) -> new DadosPerfil(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("perfil"),
                rs.getString("apelido")
        ), id).stream().findFirst();
    }

    /**
     * Atualiza os dois campos de apresentacao apenas para o ID do JWT.
     * Email, senha e perfil nao sao alterados.
     */
    public boolean atualizarNomeEApelido(Long usuarioId, String nome, String apelido) {
        return jdbc.update(
            "UPDATE usuario SET nome = ?, apelido = ? WHERE id = ?",
            nome,
            apelido,
            usuarioId
        ) == 1;
    }

    public boolean atualizarApelido(Long usuarioId, String apelido) {
        return jdbc.update(
            "UPDATE usuario SET apelido = ? WHERE id = ?",
            apelido,
            usuarioId
        ) == 1;
    }
}
