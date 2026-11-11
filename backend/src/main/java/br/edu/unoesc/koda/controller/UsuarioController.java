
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

/** Implementa cadastro, login JWT e edição do próprio perfil. */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;
    private final JwtService jwtService;

    public UsuarioController(
            UsuarioService service,
            JwtService jwtService) {

        this.service = service;
        this.jwtService = jwtService;
    }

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

    /** O login verifica as credenciais e devolve token JWT. */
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

    public record CadastroRequest(
            String nome,
            String email,
            String senha
    ) {
    }

    public record LoginRequest(
            String email,
            String senha
    ) {
    }

    @GetMapping("/me")
    public ResponseEntity<UsuarioRepository.DadosPerfil> meuPerfil(
            @AuthenticationPrincipal Jwt jwt) {

        Long id = Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(service.consultarPerfil(id));
    }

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
