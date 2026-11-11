
package br.edu.unoesc.koda.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.service.BibliotecaService;

/** Exibe apenas os jogos adquiridos pelo cliente autenticado. */
@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {

    private final BibliotecaService service;

    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }

    /** A identidade do comprador vem do token JWT, não do navegador. */
    @GetMapping
    public ResponseEntity<List<Jogo>> minhaBiblioteca(
            @AuthenticationPrincipal Jwt jwt) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        List<Jogo> jogos = service.listarJogos(usuarioId);

        return ResponseEntity.ok(jogos);
    }
}
