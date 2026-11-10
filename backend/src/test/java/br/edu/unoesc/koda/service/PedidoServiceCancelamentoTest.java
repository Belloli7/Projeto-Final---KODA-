package br.edu.unoesc.koda.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PedidoRepository;

/** Testes unitarios dos limites de cancelamento, sem acessar o PostgreSQL. */
class PedidoServiceCancelamentoTest {

    @Test
    void cancelaPedidoAbertoDoProprioUsuario() {
        PedidoRepository repository = mock(PedidoRepository.class);
        PedidoService service = new PedidoService(repository);
        Pedido aberto = new Pedido(10L, 2L, "ABERTO", new BigDecimal("49.90"));
        Pedido cancelado = new Pedido(10L, 2L, "CANCELADO", new BigDecimal("49.90"));
        when(repository.buscarPorIdEUsuario(10L, 2L))
                .thenReturn(Optional.of(aberto), Optional.of(cancelado));

        Pedido resultado = service.cancelarPedido(2L, 10L);

        assertEquals("CANCELADO", resultado.getStatus());
        verify(repository).cancelarPedido(10L);
    }

    @Test
    void naoCancelaPedidoJaPago() {
        PedidoRepository repository = mock(PedidoRepository.class);
        PedidoService service = new PedidoService(repository);
        when(repository.buscarPorIdEUsuario(10L, 2L))
                .thenReturn(Optional.of(new Pedido(10L, 2L, "PAGO", new BigDecimal("49.90"))));

        assertThrows(IllegalArgumentException.class, () -> service.cancelarPedido(2L, 10L));
        verify(repository, never()).cancelarPedido(anyLong());
    }

    @Test
    void naoCancelaPedidoDeOutroCliente() {
        PedidoRepository repository = mock(PedidoRepository.class);
        PedidoService service = new PedidoService(repository);
        when(repository.buscarPorIdEUsuario(10L, 2L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.cancelarPedido(2L, 10L));
        verify(repository, never()).cancelarPedido(anyLong());
    }
}
