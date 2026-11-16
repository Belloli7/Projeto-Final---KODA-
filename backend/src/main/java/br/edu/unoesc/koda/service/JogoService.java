
package br.edu.unoesc.koda.service;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;

/** Valida e gerencia jogos ativos do catálogo. */
@Service
public class JogoService {

    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public List<Jogo> listar() {
        return repository.listarAtivos();
    }

    public List<JogoRepository.CategoriaDisponivel> listarCategorias() {
        return repository.listarCategorias();
    }

    private record DadosValidados(String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {}

    /** Valida os mesmos campos para cadastro e edição; nunca altera compras antigas. */
    private DadosValidados validarDados(String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {
        if (titulo == null || titulo.trim().length() < 3 || titulo.trim().length() > 140) {
            throw new IllegalArgumentException("Titulo deve ter de 3 a 140 caracteres.");
        }
        if (descricao == null || descricao.trim().length() < 10 || descricao.trim().length() > 5000) {
            throw new IllegalArgumentException("Descricao deve ter de 10 a 5000 caracteres.");
        }
        if (preco == null || preco.compareTo(new BigDecimal("0.01")) < 0
                || preco.scale() > 2 || preco.compareTo(new BigDecimal("99999999.99")) > 0) {
            throw new IllegalArgumentException("Informe um preco entre R$ 0,01 e R$ 99.999.999,99, com ate duas casas decimais.");
        }
        if (categoriaId == null || categoriaId <= 0 || !repository.categoriaExiste(categoriaId)) {
            throw new IllegalArgumentException("Selecione uma categoria existente.");
        }
        String imagem = imagemUrl == null ? "" : imagemUrl.trim();
        if (imagem.length() > 1000 || (!imagem.isEmpty() &&
                !(imagem.matches("^/capas/[a-zA-Z0-9_.-]+\\.(jpeg|jpg|png|webp)$")
                || imagem.matches("^https://[^\\s]+$")))) {
            throw new IllegalArgumentException("Imagem deve ser HTTPS ou arquivo local /capas/nome.jpeg.");
        }
        return new DadosValidados(titulo.trim(), descricao.trim(), preco,
                imagem.isEmpty() ? null : imagem, categoriaId);
    }

    /** Exige categoria existente e preço mínimo de R$ 0,01 antes do cadastro. */
    @Transactional
    public Jogo cadastrarJogo(String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {
        DadosValidados dados = validarDados(titulo, descricao, preco, imagemUrl, categoriaId);
        String slug = Normalizer.normalize(dados.titulo(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        if (slug.isEmpty()) slug = "jogo";
        slug = slug.substring(0, Math.min(slug.length(), 120)) + "-" + UUID.randomUUID().toString().substring(0, 8);
        return repository.cadastrarJogo(dados.titulo(), slug, dados.descricao(),
                dados.preco(), dados.imagemUrl(), dados.categoriaId());
    }

    /**
     * Atualiza os campos do jogo ativo e substitui seus vínculos por uma categoria
     * existente. O preço já comprado permanece em item_pedido.preco_unitario.
     */
    @Transactional
    public Jogo editarJogo(Long id, String titulo, String descricao, BigDecimal preco,
            String imagemUrl, Long categoriaId) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Informe um jogo existente.");
        }
        DadosValidados dados = validarDados(titulo, descricao, preco, imagemUrl, categoriaId);
        return repository.editarJogo(id, dados.titulo(), dados.descricao(), dados.preco(),
                dados.imagemUrl(), dados.categoriaId())
                .orElseThrow(() -> new IllegalArgumentException("Jogo nao encontrado ou ja desativado."));
    }

    @Transactional
    public void desativarJogo(Long id) {
        if (id == null || id <= 0 || !repository.desativarJogo(id)) {
            throw new IllegalArgumentException("Jogo nao encontrado ou ja desativado.");
        }
    }

    public Optional<Jogo> buscarPorId(long id) {
        return repository.buscarAtivoPorId(id);
    }
}
