package br.edu.unoesc.koda.model;

import java.util.Objects;

/**
 * Classe-base para os perfis de usuario da plataforma.
 * Demonstra encapsulamento e serve de ponto de extensao para polimorfismo.
 */
public abstract class Usuario {
    private final Long id;
    private String nome;
    private String email;

    protected Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.email = Objects.requireNonNull(email);
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public void setNome(String nome) {
        this.nome = Objects.requireNonNull(nome);
    }

    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email);
    }

    /** @return identificador do perfil utilizado em regras de autorizacao. */
    public abstract String getPerfil();
}
