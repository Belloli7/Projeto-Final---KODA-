
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.repository.UsuarioRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/** Valida cadastro, login e edição do perfil do usuário. */
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository) {

        this.repository = repository;
        this.encoder = new BCryptPasswordEncoder();
    }

    public Long cadastrarCliente(
            String nome,
            String email,
            String senha) {

        if (nome == null || nome.trim().length() < 2) {
            throw new IllegalArgumentException(
                "O nome deve ter pelo menos 2 caracteres."
            );
        }

        if (email == null ||
                !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException(
                "Informe um email valido."
            );
        }

        if (senha == null || senha.length() < 8) {
            throw new IllegalArgumentException(
                "A senha deve ter pelo menos 8 caracteres."
            );
        }

        String nomeLimpo = nome.trim();
        String emailLimpo = email.trim().toLowerCase();

        if (repository.emailJaCadastrado(emailLimpo)) {
            throw new IllegalArgumentException(
                "Este email ja esta cadastrado."
            );
        }

        String senhaHash = encoder.encode(senha);

        return repository.salvarCliente(
            nomeLimpo,
            emailLimpo,
            senhaHash
        );
    }

    public record UsuarioAutenticado(
            Long id,
            String nome,
            String email,
            String perfil,
            String apelido
    ) {}

    /** As senhas são verificadas com BCrypt, sem expor o hash. */
    public UsuarioAutenticado autenticar(
            String email,
            String senha) {

        if (email == null || senha == null) {
            throw new IllegalArgumentException(
                "Email ou senha invalidos."
            );
        }

        var usuario = repository.buscarPorEmail(
            email.trim()
        );

        if (usuario.isEmpty() ||
                !encoder.matches(
                    senha,
                    usuario.get().senhaHash()
                )) {
            throw new IllegalArgumentException(
                "Email ou senha invalidos."
            );
        }

        var dados = usuario.get();

        return new UsuarioAutenticado(
            dados.id(),
            dados.nome(),
            dados.email(),
            dados.perfil(),
            dados.apelido()
        );
    }

    public UsuarioRepository.DadosPerfil consultarPerfil(Long usuarioId) {
        return repository.buscarPerfilPorId(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado."));
    }

    public UsuarioRepository.DadosPerfil atualizarPerfil(Long usuarioId, String nome, String apelido) {
        if (nome == null || nome.trim().length() < 2 || nome.trim().length() > 120) {
            throw new IllegalArgumentException("O nome deve ter entre 2 e 120 caracteres.");
        }
        if (apelido == null) {
            throw new IllegalArgumentException("Informe o campo apelido (pode ser vazio).");
        }

        String nomeLimpo = nome.trim();
        String novoApelido = apelido.trim();

        if (!novoApelido.isEmpty() && !novoApelido.matches("[\\p{L}\\p{N}_.-]{3,32}")) {
            throw new IllegalArgumentException(
                "O apelido deve ter de 3 a 32 caracteres: letras, numeros, _, - ou ponto."
            );
        }

        String apelidoParaSalvar = novoApelido.isEmpty() ? null : novoApelido;
        if (!repository.atualizarNomeEApelido(usuarioId, nomeLimpo, apelidoParaSalvar)) {
            throw new IllegalArgumentException("Usuario nao encontrado.");
        }
        return consultarPerfil(usuarioId);
    }

    public UsuarioRepository.DadosPerfil alterarApelido(Long usuarioId, String apelido) {
        if (apelido == null) {
            throw new IllegalArgumentException("Informe o campo apelido.");
        }

        String novoApelido = apelido.trim();
        if (!novoApelido.isEmpty() &&
                !novoApelido.matches("[\\p{L}\\p{N}_.-]{3,32}")) {
            throw new IllegalArgumentException(
                "O apelido deve ter de 3 a 32 caracteres: letras, numeros, _, - ou ponto."
            );
        }
        String valorSalvo = novoApelido.isEmpty() ? null : novoApelido;
        if (!repository.atualizarApelido(usuarioId, valorSalvo)) {
            throw new IllegalArgumentException("Usuario nao encontrado.");
        }
        return consultarPerfil(usuarioId);
    }
}
