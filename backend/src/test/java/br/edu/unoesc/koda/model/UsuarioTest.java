package br.edu.unoesc.koda.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Teste unitario inicial de heranca e polimorfismo. */
class UsuarioTest {
    @Test
    void cadaPerfilDeveRetornarSuaEspecializacao() {
        Usuario cliente = new Cliente(1L, "Pessoa Cliente", "cliente@exemplo.test");
        Usuario administrador = new Administrador(2L, "Pessoa Admin", "admin@exemplo.test");

        assertEquals("CLIENTE", cliente.getPerfil());
        assertEquals("ADMIN", administrador.getPerfil());
    }

    @Test
    void nomeNaoPodeSerNulo() {
        Usuario cliente = new Cliente(1L, "Pessoa Cliente", "cliente@exemplo.test");
        assertThrows(NullPointerException.class, () -> cliente.setNome(null));
    }
}
