package br.edu.unoesc.koda.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;
import br.edu.unoesc.koda.service.JogoService;

/** Gerencia cadastro, edição e desativação de jogos por ADMIN. */
@RestController
@RequestMapping("/api/admin")
public class AdminJogoController {

    private final JogoService service;

    public AdminJogoController(JogoService service) {
        this.service = service;
    }

    @GetMapping("/categorias")
    public List<JogoRepository.CategoriaDisponivel> listarCategorias() {
        return service.listarCategorias();
    }

    @PostMapping("/jogos")
    public ResponseEntity<Jogo> cadastrar(@RequestBody NovoJogoRequest request) {
        Jogo jogo = service.cadastrarJogo(
                request.titulo(), request.descricao(), request.preco(),
                request.imagemUrl(), request.categoriaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(jogo);
    }

    /** Atualiza somente um jogo ativo; a transação preserva os pedidos anteriores. */
    @PutMapping("/jogos/{id}")
    public ResponseEntity<Jogo> editar(@PathVariable Long id, @RequestBody NovoJogoRequest request) {
        return ResponseEntity.ok(service.editarJogo(
                id, request.titulo(), request.descricao(), request.preco(),
                request.imagemUrl(), request.categoriaId()));
    }

    /** A remoção é lógica: mantém compras anteriores no banco. */
    @DeleteMapping("/jogos/{id}")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        service.desativarJogo(id);
        return ResponseEntity.noContent().build();
    }

    public record NovoJogoRequest(
            String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(IllegalArgumentException erro) {
        return ResponseEntity.badRequest().body(Map.of("erro", erro.getMessage()));
    }
}
