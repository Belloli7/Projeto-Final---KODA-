
package br.edu.unoesc.koda.model;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Modifier;
import java.util.List;

import org.junit.jupiter.api.Test;

/** Testa encapsulamento, herança e polimorfismo no KODA. */
public class UsuarioPooTest {

    public UsuarioPooTest() {
    }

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

    /** Confirma o polimorfismo de getPerfil() nas subclasses de Usuario. */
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
