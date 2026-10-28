
package br.edu.unoesc.koda.model;

/**
 * Representa um cliente da plataforma KODA.
 *
 * A classe herda os atributos e metodos de Usuario
 * e permite identificar o perfil CLIENTE.
 *
 * Demonstra heranca e polimorfismo por meio
 * da sobrescrita do metodo getPerfil().
 */
public class Cliente extends Usuario {

    /**
     * Inicializa um cliente da plataforma.
     *
     * @param id identificador do cliente
     * @param nome nome do cliente
     * @param email endereco de email do cliente
     */
    public Cliente(Long id, String nome, String email) {
        super(id, nome, email);
    }

    /**
     * Retorna o perfil de acesso do cliente.
     *
     * Sobrescreve o metodo abstrato da classe Usuario.
     *
     * @return perfil CLIENTE
     */
    @Override
    public String getPerfil() {
        return "CLIENTE";
    }
}
