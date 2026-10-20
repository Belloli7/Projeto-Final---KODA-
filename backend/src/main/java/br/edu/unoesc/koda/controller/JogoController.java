package br.edu.unoesc.koda.controller;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.service.JogoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * API inicial do catalogo. A autenticacao e as rotas de compra ainda nao
 * foram implementadas. CORS liberado apenas para os servidores locais de teste.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
public class JogoController {
    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "sistema", "KODA");
    }

    @GetMapping("/jogos")
    public List<Jogo> listarJogos() {
        return service.listar();
    }

    @GetMapping("/jogos/{id}")
    public ResponseEntity<Jogo> buscarJogo(@PathVariable long id) {
        return ResponseEntity.of(service.buscarPorId(id));
    }
}
