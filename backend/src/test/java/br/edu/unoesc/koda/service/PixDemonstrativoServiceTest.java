package br.edu.unoesc.koda.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PedidoRepository;

/** Testes dos tokens e autorizacoes do PIX demonstrativo sem banco real. */
class PixDemonstrativoServiceTest {

    @Test
    void qrTemLinkEscaneavelTemporarioEConfirmaUmaUnicaVez() {
        PedidoRepository pedidos = mock(PedidoRepository.class);
        PagamentoService pagamento = mock(PagamentoService.class);
        when(pedidos.buscarPorIdEUsuario(11L, 4L)).thenReturn(
                Optional.of(new Pedido(11L, 4L, "ABERTO", new BigDecimal("59.90"))));
        PixDemonstrativoService servico = new PixDemonstrativoService(
                pedidos, pagamento, "http://192.168.0.20:8080");

        PixDemonstrativoService.NovoPix qr = servico.criar(11L, 4L);
        assertEquals(64, qr.token().length());
        assertEquals("http://192.168.0.20:8080/pix-demo/" + qr.token(), qr.url());
        assertEquals("PENDENTE", servico.status(11L, 4L, qr.token()));
        assertEquals("REALIZADO", servico.confirmar(qr.token()));
        assertEquals("REALIZADO", servico.confirmar(qr.token()));
        assertEquals("REALIZADO", servico.status(11L, 4L, qr.token()));
        verify(pagamento, times(1)).realizarPagamento(11L, 4L);
    }

    @Test
    void outroUsuarioNaoPodeConsultarStatus() {
        PedidoRepository pedidos = mock(PedidoRepository.class);
        PagamentoService pagamento = mock(PagamentoService.class);
        when(pedidos.buscarPorIdEUsuario(11L, 4L)).thenReturn(
                Optional.of(new Pedido(11L, 4L, "ABERTO", new BigDecimal("59.90"))));
        PixDemonstrativoService servico = new PixDemonstrativoService(
                pedidos, pagamento, "http://192.168.0.20:8080");
        PixDemonstrativoService.NovoPix qr = servico.criar(11L, 4L);

        assertThrows(IllegalArgumentException.class,
                () -> servico.status(11L, 999L, qr.token()));
    }

    @Test
    void pedidoPagoNaoGeraNovoCodigo() {
        PedidoRepository pedidos = mock(PedidoRepository.class);
        PagamentoService pagamento = mock(PagamentoService.class);
        when(pedidos.buscarPorIdEUsuario(11L, 4L)).thenReturn(
                Optional.of(new Pedido(11L, 4L, "PAGO", new BigDecimal("59.90"))));
        PixDemonstrativoService servico = new PixDemonstrativoService(
                pedidos, pagamento, "http://192.168.0.20:8080");

        assertThrows(IllegalArgumentException.class, () -> servico.criar(11L, 4L));
        verifyNoInteractions(pagamento);
    }
}
