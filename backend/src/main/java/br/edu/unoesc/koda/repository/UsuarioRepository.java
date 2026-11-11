
package br.edu.unoesc.koda.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/** Persiste usuários e seus dados de autenticação e perfil. */
@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbc;

    public UsuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public boolean emailJaCadastrado(String email) {

        Integer quantidade = jdbc.queryForObject(
            "SELECT COUNT(*) FROM usuario WHERE LOWER(email) = LOWER(?)",
            Integer.class,
            email
        );

        return quantidade != null && quantidade > 0;
    }

    /** O registro público cria somente contas com perfil CLIENTE. */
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

    public record DadosLogin(
            Long id,
            String nome,
            String email,
            String senhaHash,
            String perfil,
            String apelido
    ) {}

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
