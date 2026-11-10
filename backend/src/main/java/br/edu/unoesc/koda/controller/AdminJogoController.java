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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;
import br.edu.unoesc.koda.service.JogoService;

/**
 * Gerenciamento do catalogo, acessivel exclusivamente ao perfil ADMIN.
 * O Spring Security protege todas as rotas /api/admin/** por JWT.
 * Remover um jogo significa desativa-lo, preservando pedidos e bibliotecas.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminJogoController {

    private final JogoService service;

    /** @param service servico do catalogo. */
    public AdminJogoController(JogoService service) {
        this.service = service;
    }

    /** @return categorias existentes disponiveis para cadastro. */
    @GetMapping("/categorias")
    public List<JogoRepository.CategoriaDisponivel> listarCategorias() {
        return service.listarCategorias();
    }

    /**
     * Cadastra jogo ativo com uma categoria existente.
     * @param request dados do novo jogo e ID da categoria
     * @return jogo criado com HTTP 201
     */
    @PostMapping("/jogos")
    public ResponseEntity<Jogo> cadastrar(@RequestBody NovoJogoRequest request) {
        Jogo jogo = service.cadastrarJogo(
                request.titulo(), request.descricao(), request.preco(),
                request.imagemUrl(), request.categoriaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(jogo);
    }

    /**
     * Retira jogo do catalogo ativo sem excluir registros historicos.
     * @param id identificador do jogo
     * @return HTTP 204 em caso de sucesso
     */
    @DeleteMapping("/jogos/{id}")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        service.desativarJogo(id);
        return ResponseEntity.noContent().build();
    }

    /** Dados de criacao; o ID e o perfil nao sao definidos pelo navegador.
     * @param titulo titulo do novo jogo
     * @param descricao descricao completa
     * @param preco valor monetario ficticio
     * @param imagemUrl caminho da imagem opcional
     * @param categoriaId identificador da categoria cadastrada
     */
    public record NovoJogoRequest(
            String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {
    }

    /** Erros de validacao nao expõem detalhes internos do PostgreSQL.
     * @param erro excecao de validacao
     * @return HTTP 400 com mensagem de validacao
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(IllegalArgumentException erro) {
        return ResponseEntity.badRequest().body(Map.of("erro", erro.getMessage()));
    }
}
