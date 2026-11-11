
package br.edu.unoesc.koda.model;

/** Especialização de Usuario com perfil ADMIN. */
public class Administrador extends Usuario {

    public Administrador(
            Long id,
            String nome,
            String email) {

        super(id, nome, email);
    }

    /** Demonstra polimorfismo: retorna o perfil ADMIN. */
    @Override
    public String getPerfil() {
        return "ADMIN";
    }
}
