
package br.edu.unoesc.koda.model;

/** Especialização de Usuario com perfil CLIENTE. */
public class Cliente extends Usuario {

    /** Demonstra polimorfismo: retorna o perfil CLIENTE. */
    public Cliente(Long id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getPerfil() {
        return "CLIENTE";
    }
}
