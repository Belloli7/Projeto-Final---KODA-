package br.edu.unoesc.koda.model;

/** Representa o usuario responsavel pela gestao do catalogo. */
public class Administrador extends Usuario {
    public Administrador(Long id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getPerfil() {
        return "ADMIN";
    }
}
