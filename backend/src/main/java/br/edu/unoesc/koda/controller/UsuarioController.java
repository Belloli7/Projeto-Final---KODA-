
package br.edu.unoesc.koda.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.service.JwtService;
import br.edu.unoesc.koda.service.UsuarioService;
import br.edu.unoesc.koda.repository.UsuarioRepository;

/**
 * Controlador REST responsavel pelo cadastro,
 * autenticacao e identificacao dos usuarios do KODA.
 *
 * Disponibiliza endpoints para cadastrar clientes,
 * verificar credenciais de acesso e consultar
 * a identidade do usuario autenticado.
 *
 * Utiliza UsuarioService para executar as regras
 * de cadastro e autenticacao, incluindo a validacao
 * das senhas por meio do algoritmo BCrypt.
 *
 * Utiliza JwtService para gerar tokens JWT
 * destinados ao acesso das rotas protegidas.
 *
 * As senhas e seus hashes nao sao incluidos
 * nas respostas HTTP.
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;
    private final JwtService jwtService;

    /**
     * Inicializa o controlador de usuarios.
     *
     * Os servicos sao fornecidos pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param service servico responsavel pelo
     *                cadastro e autenticacao
     * @param jwtService servico responsavel
     *                   pela geracao de tokens JWT
     */
    public UsuarioController(
            UsuarioService service,
            JwtService jwtService) {

        this.service = service;
        this.jwtService = jwtService;
    }

    /**
     * Cadastra um novo cliente na plataforma KODA.
     *
     * Endpoint: POST /api/usuarios.
     *
     * Recebe nome, email e senha e encaminha
     * os dados para a camada de servico.
     *
     * O UsuarioService valida as informacoes,
     * protege a senha utilizando BCrypt e
     * registra o cliente no PostgreSQL.
     *
     * Quando o cadastro e realizado com sucesso,
     * retorna HTTP 201 e o identificador gerado.
     *
     * @param request dados enviados para o cadastro
     * @return resposta HTTP 201 com o identificador
     *         do cliente cadastrado
     * @throws IllegalArgumentException quando
     *         os dados forem invalidos ou o email
     *         ja estiver cadastrado
     */
    @PostMapping
    public ResponseEntity<Map<String, Long>> cadastrar(
            @RequestBody CadastroRequest request) {

        Long id = service.cadastrarCliente(
                request.nome(),
                request.email(),
                request.senha()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("id", id));
    }

    /**
     * Autentica um usuario cadastrado no KODA.
     *
     * Endpoint: POST /api/usuarios/login.
     *
     * Recebe email e senha e utiliza UsuarioService
     * para verificar as credenciais informadas.
     *
     * Quando os dados sao validos, utiliza JwtService
     * para gerar um token JWT com o identificador
     * e o perfil do usuario.
     *
     * A resposta inclui os dados de identificacao,
     * o perfil, o token e o tipo Bearer.
     *
     * A senha original e o hash BCrypt nao sao
     * retornados na resposta da API.
     *
     * Caso as credenciais sejam invalidas,
     * retorna HTTP 401.
     *
     * @param request credenciais enviadas no login
     * @return HTTP 200 com dados do usuario e token
     *         ou HTTP 401 quando o login falhar
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        try {

            var usuario = service.autenticar(
                    request.email(),
                    request.senha()
            );

            String token = jwtService.gerarToken(
                    usuario.id(),
                    usuario.perfil()
            );

            Map<String, Object> resposta = new LinkedHashMap<>();
            resposta.put("id", usuario.id());
            resposta.put("nome", usuario.nome());
            resposta.put("email", usuario.email());
            resposta.put("perfil", usuario.perfil());
            resposta.put("apelido", usuario.apelido());
            resposta.put("token", token);
            resposta.put("tipo", "Bearer");
            return ResponseEntity.ok(resposta);

        } catch (IllegalArgumentException erro) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(
                            Map.of(
                                    "erro",
                                    "Email ou senha invalidos."
                            )
                    );
        }
    }

    /**
     * Trata excecoes de validacao identificadas
     * durante as requisicoes ao controlador.
     *
     * Esse tratamento e utilizado principalmente
     * no cadastro de novos clientes.
     *
     * Quando ocorre uma IllegalArgumentException,
     * retorna HTTP 400 com a mensagem de validacao.
     *
     * @param erro excecao contendo a mensagem
     *             de validacao
     * @return HTTP 400 com a descricao do erro
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(
            IllegalArgumentException erro) {

        return ResponseEntity
                .badRequest()
                .body(
                        Map.of(
                                "erro",
                                erro.getMessage()
                        )
                );
    }

    /**
     * Representa os dados recebidos para
     * o cadastro de um novo cliente.
     *
     * @param nome nome do cliente
     * @param email endereco de email
     * @param senha senha informada no cadastro
     */
    public record CadastroRequest(
            String nome,
            String email,
            String senha
    ) {
    }

    /**
     * Representa as credenciais recebidas
     * para autenticacao de um usuario.
     *
     * @param email email cadastrado no sistema
     * @param senha senha informada no login
     */
    public record LoginRequest(
            String email,
            String senha
    ) {
    }

    /**
     * Consulta a identidade do usuario autenticado.
     *
     * Endpoint: GET /api/usuarios/me.
     *
     * O Spring Security valida o token JWT
     * antes de permitir o acesso ao endpoint.
     *
     * O identificador e obtido do campo subject
     * do token e o perfil e recuperado do claim
     * denominado perfil.
     *
     * A resposta contem o identificador
     * e o perfil do usuario autenticado.
     *
     * @param jwt token validado pelo Spring Security
     * @return HTTP 200 com o identificador
     *         e o perfil do usuario autenticado
     */
    @GetMapping("/me")
    public ResponseEntity<UsuarioRepository.DadosPerfil> meuPerfil(
            @AuthenticationPrincipal Jwt jwt) {

        Long id = Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(service.consultarPerfil(id));
    }

    /**
     * Permite a qualquer usuario autenticado editar seu proprio nome e apelido.
     * O ID vem exclusivamente do JWT, nunca do corpo da requisicao.
     * Para clientes antigos, requisições apenas com apelido seguem aceitas.
     */
    @PatchMapping("/me")
    public ResponseEntity<UsuarioRepository.DadosPerfil> atualizarPerfil(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody AtualizarPerfilRequest request) {

        Long id = Long.valueOf(jwt.getSubject());
        if (request.nome() == null) {
            return ResponseEntity.ok(service.alterarApelido(id, request.apelido()));
        }
        return ResponseEntity.ok(service.atualizarPerfil(id, request.nome(), request.apelido()));
    }

    public record AtualizarPerfilRequest(String nome, String apelido) {}
}
