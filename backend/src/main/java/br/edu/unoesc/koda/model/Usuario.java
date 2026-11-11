
package br.edu.unoesc.koda.model;

import java.util.Objects;

/** Classe abstrata que reúne dados comuns de Cliente e Administrador. */
public abstract class Usuario {

    private final Long id;
    private String nome;
    private String email;

    protected Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.email = Objects.requireNonNull(email);
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = Objects.requireNonNull(nome);
    }

    /** Cada subclasse define seu perfil, demonstrando herança e polimorfismo. */
    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email);
    }

    public abstract String getPerfil();
}
