
package br.edu.unoesc.koda.model;

import java.util.Objects;

/**
 * Classe-base para os usuarios da plataforma KODA.
 *
 * Demonstra encapsulamento por meio de atributos
 * privados, heranca por meio das subclasses Cliente
 * e Administrador e polimorfismo pelo metodo getPerfil().
 */
public abstract class Usuario {

    private final Long id;
    private String nome;
    private String email;

    /**
     * Inicializa os dados de um usuario.
     *
     * @param id identificador do usuario
     * @param nome nome do usuario
     * @param email endereco de email do usuario
     */
    protected Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.email = Objects.requireNonNull(email);
    }

    /**
     * Retorna o identificador do usuario.
     *
     * @return identificador do usuario
     */
    public Long getId() {
        return id;
    }

    /**
     * Retorna o nome do usuario.
     *
     * @return nome do usuario
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o email do usuario.
     *
     * @return email do usuario
     */
    public String getEmail() {
        return email;
    }

    /**
     * Atualiza o nome do usuario.
     *
     * @param nome novo nome do usuario
     * @throws NullPointerException se o nome for nulo
     */
    public void setNome(String nome) {
        this.nome = Objects.requireNonNull(nome);
    }

    /**
     * Atualiza o email do usuario.
     *
     * @param email novo email do usuario
     * @throws NullPointerException se o email for nulo
     */
    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email);
    }

    /**
     * Identifica o perfil do usuario.
     *
     * Cada subclasse implementa este metodo
     * conforme seu perfil de acesso.
     *
     * @return CLIENTE ou ADMIN
     */
    public abstract String getPerfil();
}
