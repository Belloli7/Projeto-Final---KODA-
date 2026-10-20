package br.edu.unoesc.koda.model;

/** Representa o usuario que consulta e compra jogos digitais. */
public class Cliente extends Usuario {
    public Cliente(Long id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getPerfil() {
        return "CLIENTE";
    }
}
