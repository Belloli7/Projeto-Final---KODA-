
package br.edu.unoesc.koda.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.service.JogoService;

/** Disponibiliza as consultas públicas ao catálogo de jogos. */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
})
public class JogoController {

    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public Map<String, String> health() {

        return Map.of(
                "status", "ok",
                "sistema", "KODA"
        );
    }

    /** O catálogo apresenta somente jogos ativos. */
    @GetMapping("/jogos")
    public List<Jogo> listarJogos() {

        return service.listar();
    }

    @GetMapping("/jogos/{id}")
    public ResponseEntity<Jogo> buscarJogo(
            @PathVariable long id) {

        return ResponseEntity.of(
                service.buscarPorId(id)
        );
    }
}
