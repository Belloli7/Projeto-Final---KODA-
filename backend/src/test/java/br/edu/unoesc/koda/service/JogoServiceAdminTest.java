package br.edu.unoesc.koda.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import br.edu.unoesc.koda.model.Jogo;
import br.edu.unoesc.koda.repository.JogoRepository;

/** Testes de cadastro, edicao e desativacao logica, sem alterar o banco. */
class JogoServiceAdminTest {

    @Test
    void cadastraJogoComCategoriaExistente() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        BigDecimal preco = new BigDecimal("29.90");
        when(repository.categoriaExiste(1L)).thenReturn(true);
        when(repository.cadastrarJogo(eq("Jogo Novo"), anyString(),
                eq("Descricao completa do jogo"), eq(preco), isNull(), eq(1L)))
                .thenReturn(new Jogo(77L, "Jogo Novo", "Descricao completa do jogo",
                        preco, null, "Aventura"));

        Jogo novo = service.cadastrarJogo("Jogo Novo", "Descricao completa do jogo",
                preco, null, 1L);

        assertEquals(77L, novo.getId());
        assertEquals("Jogo Novo", novo.getTitulo());
    }

    @Test
    void aceitaPrecoMinimoDeUmCentavo() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        BigDecimal precoMinimo = new BigDecimal("0.01");
        when(repository.categoriaExiste(1L)).thenReturn(true);
        when(repository.cadastrarJogo(eq("Jogo Minimo"), anyString(),
                eq("Descricao completa do jogo"), eq(precoMinimo), isNull(), eq(1L)))
                .thenReturn(new Jogo(78L, "Jogo Minimo", "Descricao completa do jogo",
                        precoMinimo, null, "Acao"));

        Jogo jogo = service.cadastrarJogo("Jogo Minimo", "Descricao completa do jogo",
                precoMinimo, null, 1L);

        assertEquals(0, precoMinimo.compareTo(jogo.getPreco()));
        verify(repository).cadastrarJogo(eq("Jogo Minimo"), anyString(),
                eq("Descricao completa do jogo"), eq(precoMinimo), isNull(), eq(1L));
    }

    @Test
    void rejeitaPrecoZeroOuNegativo() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);

        for (String valor : new String[] {"0.00", "-0.01", "0.001"}) {
            assertThrows(IllegalArgumentException.class, () -> service.cadastrarJogo(
                    "Jogo Novo", "Descricao completa do jogo", new BigDecimal(valor),
                    null, 1L));
        }
        verify(repository, never()).cadastrarJogo(anyString(), anyString(),
                anyString(), any(), any(), anyLong());
    }

    @Test
    void rejeitaCategoriaInexistente() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        when(repository.categoriaExiste(999L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> service.cadastrarJogo(
                "Jogo Novo", "Descricao completa do jogo", new BigDecimal("29.90"),
                null, 999L));
        verify(repository, never()).cadastrarJogo(anyString(), anyString(),
                anyString(), any(), any(), anyLong());
    }

    @Test
    void editaTituloDescricaoPrecoCategoriaEImagem() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        BigDecimal novoPreco = new BigDecimal("39.90");
        Jogo atualizado = new Jogo(7L, "Titulo Atualizado",
                "Descricao de jogo atualizada", novoPreco, "/capas/atualizada.jpeg", "RPG");
        when(repository.categoriaExiste(2L)).thenReturn(true);
        when(repository.editarJogo(eq(7L), eq("Titulo Atualizado"),
                eq("Descricao de jogo atualizada"), eq(novoPreco),
                eq("/capas/atualizada.jpeg"), eq(2L)))
                .thenReturn(Optional.of(atualizado));

        Jogo jogo = service.editarJogo(7L, "  Titulo Atualizado  ",
                "  Descricao de jogo atualizada  ", novoPreco, "/capas/atualizada.jpeg", 2L);

        assertEquals("Titulo Atualizado", jogo.getTitulo());
        assertEquals("RPG", jogo.getCategorias());
        assertEquals(0, novoPreco.compareTo(jogo.getPreco()));
        verify(repository).editarJogo(7L, "Titulo Atualizado",
                "Descricao de jogo atualizada", novoPreco, "/capas/atualizada.jpeg", 2L);
    }

    @Test
    void rejeitaEdicaoComPrecoInvalidoSemPersistir() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        for (String valor : new String[] {"0.00", "-0.01", "0.001", "100000000.00"}) {
            assertThrows(IllegalArgumentException.class, () -> service.editarJogo(
                    7L, "Jogo Editado", "Descricao completa editada",
                    new BigDecimal(valor), null, 1L));
        }
        verify(repository, never()).editarJogo(anyLong(), anyString(), anyString(),
                any(), any(), anyLong());
    }

    @Test
    void rejeitaEdicaoComCategoriaInexistente() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        when(repository.categoriaExiste(999L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> service.editarJogo(
                7L, "Jogo Editado", "Descricao completa editada",
                new BigDecimal("12.90"), null, 999L));
        verify(repository, never()).editarJogo(anyLong(), anyString(), anyString(),
                any(), any(), anyLong());
    }

    @Test
    void rejeitaEdicaoDeJogoDesativadoOuInexistente() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        when(repository.categoriaExiste(1L)).thenReturn(true);
        when(repository.editarJogo(eq(7L), anyString(), anyString(), any(),
                any(), eq(1L))).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.editarJogo(
                7L, "Jogo Editado", "Descricao completa editada",
                new BigDecimal("12.90"), null, 1L));
        assertThrows(IllegalArgumentException.class, () -> service.editarJogo(
                -1L, "Jogo Editado", "Descricao completa editada",
                new BigDecimal("12.90"), null, 1L));
        verify(repository, times(1)).editarJogo(eq(7L), anyString(),
                anyString(), any(), any(), eq(1L));
    }

    @Test
    void desativaJogoSemExclusaoFisica() {
        JogoRepository repository = mock(JogoRepository.class);
        JogoService service = new JogoService(repository);
        when(repository.desativarJogo(7L)).thenReturn(true);

        assertDoesNotThrow(() -> service.desativarJogo(7L));
        verify(repository).desativarJogo(7L);
    }
}
