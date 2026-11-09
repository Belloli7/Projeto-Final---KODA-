package br.edu.unoesc.koda.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.edu.unoesc.koda.repository.UsuarioRepository;

/** Testa as regras de apelido sem banco de dados real. */
@ExtendWith(MockitoExtension.class)
class UsuarioServiceApelidoTest {

    @Mock
    private UsuarioRepository repository;

    @Test
    void usuarioAlteraApelidoSemModificarNomeDeCadastro() {
        var service = new UsuarioService(repository);
        var perfil = new UsuarioRepository.DadosPerfil(
                1L, "Joao", "joao@exemplo.test", "CLIENTE", "PedrinhoMatadordePorco");
        when(repository.atualizarApelido(1L, "PedrinhoMatadordePorco")).thenReturn(true);
        when(repository.buscarPerfilPorId(1L)).thenReturn(Optional.of(perfil));

        var resultado = service.alterarApelido(1L, "  PedrinhoMatadordePorco  ");

        assertEquals("Joao", resultado.nome());
        assertEquals("PedrinhoMatadordePorco", resultado.apelido());
        verify(repository).atualizarApelido(1L, "PedrinhoMatadordePorco");
    }

    @Test
    void campoVazioRemoveApelido() {
        var service = new UsuarioService(repository);
        var perfil = new UsuarioRepository.DadosPerfil(
                1L, "Joao", "joao@exemplo.test", "CLIENTE", null);
        when(repository.atualizarApelido(1L, null)).thenReturn(true);
        when(repository.buscarPerfilPorId(1L)).thenReturn(Optional.of(perfil));

        var resultado = service.alterarApelido(1L, "   ");

        assertNull(resultado.apelido());
        verify(repository).atualizarApelido(1L, null);
    }

    @Test
    void rejeitaApelidoComEspacosInternos() {
        var service = new UsuarioService(repository);
        assertThrows(IllegalArgumentException.class,
                () -> service.alterarApelido(1L, "nome com espacos"));
        verify(repository, never()).atualizarApelido(1L, "nome com espacos");
    }

    @Test
    void rejeitaApelidoMuitoLongo() {
        var service = new UsuarioService(repository);
        assertThrows(IllegalArgumentException.class,
                () -> service.alterarApelido(1L, "X".repeat(33)));
    }
}
