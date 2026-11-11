
package br.edu.unoesc.koda.model;

import java.math.BigDecimal;

/** Representa os dados de um jogo no catálogo e na biblioteca. */
public class Jogo {

    private final Long id;
    private final String titulo;
    private final String descricao;
    private final BigDecimal preco;
    private final String imagemUrl;
    private final String categorias;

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

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public String getCategorias() {
        return categorias;
    }
}
