
package br.edu.unoesc.koda.model;

/**
 * Representa um administrador da plataforma KODA.
 *
 * Esta classe herda os atributos e metodos
 * da classe Usuario.
 *
 * Demonstra heranca e polimorfismo por meio
 * da sobrescrita do metodo getPerfil().
 *
 * O administrador possui perfil ADMIN,
 * utilizado nas regras de autorizacao do sistema.
 */
public class Administrador extends Usuario {

    /**
     * Inicializa um administrador da plataforma.
     *
     * @param id identificador do administrador
     * @param nome nome do administrador
     * @param email endereco de email do administrador
     */
    public Administrador(
            Long id,
            String nome,
            String email) {

        super(id, nome, email);
    }

    /**
     * Retorna o perfil de acesso do administrador.
     *
     * Sobrescreve o metodo abstrato
     * definido na classe Usuario.
     *
     * @return perfil ADMIN
     */
    @Override
    public String getPerfil() {
        return "ADMIN";
    }
}
