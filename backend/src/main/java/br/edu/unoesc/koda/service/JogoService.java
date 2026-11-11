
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

/**
 * Servico responsavel pelas consultas e gestao do catalogo
 * de jogos digitais da plataforma KODA.
 *
 * Integra a camada de controle da aplicacao
 * com o repositorio de jogos.
 *
 * Permite listar os jogos ativos cadastrados
 * no PostgreSQL e consultar um jogo especifico
 * por meio de seu identificador.
 *
 * A classe utiliza a anotacao Service do Spring
 * para disponibilizar suas funcionalidades
 * por meio da injecao de dependencias.
 */
@Service
public class JogoService {

    private final JogoRepository repository;

    /**
     * Inicializa o servico de jogos.
     *
     * O repositorio e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param repository repositorio responsavel
     *                   pelas consultas ao catalogo
     */
    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    /**
     * Lista os jogos ativos disponiveis no catalogo.
     *
     * Solicita ao repositorio os jogos cadastrados
     * no PostgreSQL que possuem status ativo.
     *
     * Os resultados sao organizados em ordem
     * alfabetica pelo titulo do jogo.
     *
     * @return lista de jogos ativos do catalogo
     *         ou lista vazia caso nao existam jogos
     */
    public List<Jogo> listar() {
        return repository.listarAtivos();
    }


    /** @return categorias disponiveis para vincular aos novos jogos. */
    public List<JogoRepository.CategoriaDisponivel> listarCategorias() {
        return repository.listarCategorias();
    }

    /**
     * Cadastra um novo jogo e sua categoria em uma unica transacao.
     * O slug recebe sufixo aleatorio para preservar a unicidade do banco.
     * @param titulo titulo valido do jogo
     * @param descricao descricao do novo jogo
     * @param preco preco minimo de R$ 0,01 com duas casas decimais no maximo
     * @param imagemUrl URL HTTPS ou caminho local /capas/, opcional
     * @param categoriaId identificador de categoria ja existente
     * @return jogo ativo cadastrado
     * @throws IllegalArgumentException caso os dados sejam invalidos
     */
    @Transactional
    public Jogo cadastrarJogo(String titulo, String descricao, BigDecimal preco,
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
        String tituloLimpo = titulo.trim();
        String slug = Normalizer.normalize(tituloLimpo, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
        if (slug.isEmpty()) slug = "jogo";
        slug = slug.substring(0, Math.min(slug.length(), 120)) + "-" + UUID.randomUUID().toString().substring(0, 8);
        return repository.cadastrarJogo(tituloLimpo, slug, descricao.trim(), preco,
                imagem.isEmpty() ? null : imagem, categoriaId);
    }

    /**
     * Remove o jogo apenas do catalogo ativo, mantendo jogos ja comprados.
     * @param id identificador do jogo ativo
     * @throws IllegalArgumentException se nao encontrado ou ja desativado
     */
    @Transactional
    public void desativarJogo(Long id) {
        if (id == null || id <= 0 || !repository.desativarJogo(id)) {
            throw new IllegalArgumentException("Jogo nao encontrado ou ja desativado.");
        }
    }

    /**
     * Busca um jogo ativo pelo identificador.
     *
     * Solicita ao repositorio a consulta do jogo
     * correspondente ao identificador informado.
     *
     * Caso o jogo nao exista ou esteja inativo,
     * o repositorio retorna um Optional vazio.
     *
     * @param id identificador do jogo consultado
     * @return Optional contendo o jogo encontrado
     *         ou Optional vazio quando nao existir
     */
    public Optional<Jogo> buscarPorId(long id) {
        return repository.buscarAtivoPorId(id);
    }
}
