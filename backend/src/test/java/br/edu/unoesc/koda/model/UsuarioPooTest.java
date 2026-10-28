
package br.edu.unoesc.koda.model;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Modifier;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Testes dos conceitos de orientacao a objetos
 * utilizados na plataforma KODA.
 *
 * <p>Demonstra encapsulamento, heranca
 * e polimorfismo em classes reais do sistema.</p>
 */
public class UsuarioPooTest {

    /**
     * Construtor padrao da classe de testes
     * de orientacao a objetos da plataforma KODA.
     */
    public UsuarioPooTest() {
    }

    /**
     * Verifica o encapsulamento dos atributos
     * e o acesso controlado por metodos.
     *
     * @throws NoSuchFieldException caso o atributo
     *         esperado nao exista
     */
    @Test
    void deveDemonstrarEncapsulamento()
            throws NoSuchFieldException {

        assertTrue(Modifier.isPrivate(
                Usuario.class
                    .getDeclaredField("nome")
                    .getModifiers()
        ));

        Cliente cliente = new Cliente(
                1L,
                "Cliente Inicial",
                "cliente@koda.com"
        );

        cliente.setNome("Cliente Atualizado");

        assertEquals(
                "Cliente Atualizado",
                cliente.getNome()
        );
    }

    /**
     * Verifica se Cliente e Administrador
     * herdam da classe Usuario.
     */
    @Test
    void deveDemonstrarHeranca() {

        Cliente cliente = new Cliente(
                1L,
                "Cliente Teste",
                "cliente@koda.com"
        );

        Administrador admin = new Administrador(
                2L,
                "Administrador Teste",
                "admin@koda.com"
        );

        assertInstanceOf(Usuario.class, cliente);
        assertInstanceOf(Usuario.class, admin);

        assertEquals("Cliente Teste", cliente.getNome());
        assertEquals("Administrador Teste", admin.getNome());
    }

    /**
     * Verifica o polimorfismo por meio
     * do metodo getPerfil().
     */
    @Test
    void deveDemonstrarPolimorfismo() {

        List<Usuario> usuarios = List.of(
                new Cliente(
                        1L,
                        "Cliente Teste",
                        "cliente@koda.com"
                ),
                new Administrador(
                        2L,
                        "Administrador Teste",
                        "admin@koda.com"
                )
        );

        assertEquals(
                "CLIENTE",
                usuarios.get(0).getPerfil()
        );

        assertEquals(
                "ADMIN",
                usuarios.get(1).getPerfil()
        );
    }
}
