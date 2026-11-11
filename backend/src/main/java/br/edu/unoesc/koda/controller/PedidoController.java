
package br.edu.unoesc.koda.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.service.PedidoService;

/** Expõe criação, consulta e cancelamento dos pedidos do cliente. */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody CriarPedidoRequest request) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        Pedido pedido = service.criarPedido(
                usuarioId,
                request.jogoIds()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pedido);
    }

    /** Somente o titular pode cancelar um pedido ainda ABERTO. */
    @PostMapping("/{pedidoId}/cancelar")
    public ResponseEntity<Pedido> cancelarPedido(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long pedidoId) {
        Long usuarioId = Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(service.cancelarPedido(usuarioId, pedidoId));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(
            IllegalArgumentException erro) {

        return ResponseEntity
                .badRequest()
                .body(Map.of("erro", erro.getMessage()));
    }

    public record CriarPedidoRequest(
            List<Long> jogoIds
    ) {
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos(
            @AuthenticationPrincipal Jwt jwt) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        List<Pedido> pedidos =
                service.listarPedidos(usuarioId);

        return ResponseEntity.ok(pedidos);
    }
}
