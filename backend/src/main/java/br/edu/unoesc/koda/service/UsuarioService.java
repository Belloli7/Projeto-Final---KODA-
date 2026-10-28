
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.repository.UsuarioRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Servico responsavel pelas regras de negocio
 * de cadastro e autenticacao dos usuarios do KODA.
 *
 * Realiza a validacao dos dados informados
 * pelos clientes durante o cadastro.
 *
 * Utiliza BCrypt para proteger as senhas
 * antes de armazenar seus hashes no PostgreSQL.
 *
 * Tambem verifica as credenciais utilizadas
 * no login e retorna os dados do usuario
 * autenticado, sem expor sua senha.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final BCryptPasswordEncoder encoder;

    /**
     * Inicializa o servico de usuarios.
     *
     * Recebe o repositorio responsavel
     * pelo acesso aos usuarios no PostgreSQL
     * e inicializa o codificador BCrypt.
     *
     * @param repository repositorio de usuarios
     */
    public UsuarioService(UsuarioRepository repository) {

        this.repository = repository;
        this.encoder = new BCryptPasswordEncoder();
    }

    /**
     * Valida os dados e cadastra um novo cliente.
     *
     * Verifica se o nome possui pelo menos
     * dois caracteres, se o email apresenta
     * formato valido e se a senha possui
     * pelo menos oito caracteres.
     *
     * Remove espacos das extremidades do nome
     * e do email e converte o email para letras
     * minusculas.
     *
     * Verifica se o email ja esta cadastrado.
     *
     * Antes de salvar os dados, protege a senha
     * utilizando o algoritmo BCrypt.
     *
     * O usuario e registrado com perfil CLIENTE.
     *
     * @param nome nome informado pelo cliente
     * @param email endereco de email do cliente
     * @param senha senha original informada no cadastro
     * @return identificador do cliente cadastrado
     * @throws IllegalArgumentException quando os dados
     *         forem invalidos ou o email ja existir
     */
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

    /**
     * Representa os dados de um usuario autenticado.
     *
     * Contem apenas as informacoes necessarias
     * para identificar o usuario no sistema.
     *
     * Nao inclui a senha original nem seu hash.
     *
     * @param id identificador do usuario
     * @param nome nome do usuario
     * @param email endereco de email
     * @param perfil perfil CLIENTE ou ADMIN
     */
    public record UsuarioAutenticado(
            Long id,
            String nome,
            String email,
            String perfil
    ) {}

    /**
     * Autentica um usuario cadastrado no KODA.
     *
     * Consulta os dados do usuario pelo email
     * informado e verifica a senha utilizando
     * o codificador BCrypt.
     *
     * Quando as credenciais estao corretas,
     * retorna os dados do usuario autenticado.
     *
     * A geracao do token JWT e realizada
     * por outro componente do sistema.
     *
     * @param email endereco informado no login
     * @param senha senha informada no login
     * @return dados do usuario autenticado,
     *         sem incluir informacoes da senha
     * @throws IllegalArgumentException quando
     *         o email ou a senha forem invalidos
     */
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
            dados.perfil()
        );
    }
}
