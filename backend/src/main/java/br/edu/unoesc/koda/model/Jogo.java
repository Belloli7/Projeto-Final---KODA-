
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;

/**
 * Representa um jogo digital da plataforma KODA.
 *
 * Armazena as informacoes utilizadas
 * na exibicao do catalogo e da biblioteca.
 *
 * Demonstra encapsulamento por meio
 * de atributos privados e metodos de consulta.
 */
public class Jogo {

    private final Long id;
    private final String titulo;
    private final String descricao;
    private final BigDecimal preco;
    private final String imagemUrl;
    private final String categorias;

    /**
     * Inicializa um jogo digital.
     *
     * @param id identificador do jogo
     * @param titulo titulo do jogo
     * @param descricao descricao do jogo
     * @param preco preco atual do jogo
     * @param imagemUrl endereco da imagem do jogo
     * @param categorias categorias associadas ao jogo
     */
    public Jogo(
            Long id,
            String titulo,
            String descricao,
            BigDecimal preco,
            String imagemUrl,
            String categorias) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.preco = preco;
        this.imagemUrl = imagemUrl;
        this.categorias = categorias;
    }

    /**
     * Retorna o identificador do jogo.
     *
     * @return identificador do jogo
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o titulo do jogo.
     *
     * @return titulo do jogo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Retorna a descricao do jogo.
     *
     * @return descricao do jogo
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna o preco atual do jogo.
     *
     * @return preco atual do jogo
     */
    public BigDecimal getPreco() {
        return preco;
    }

    /**
     * Retorna o endereco da imagem associada ao jogo.
     *
     * @return endereco da imagem do jogo
     */
    public String getImagemUrl() {
        return imagemUrl;
    }

    /**
     * Retorna as categorias associadas ao jogo.
     *
     * @return categorias associadas ao jogo
     */
    public String getCategorias() {
        return categorias;
    }
}
