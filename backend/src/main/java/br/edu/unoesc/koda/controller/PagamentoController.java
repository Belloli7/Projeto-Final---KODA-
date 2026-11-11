
package br.edu.unoesc.koda.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unoesc.koda.service.PagamentoService;

/** Expõe o pagamento exclusivamente simulado dos pedidos. */
@RestController
@RequestMapping("/api/pedidos")
public class PagamentoController {

    private final PagamentoService service;

    public PagamentoController(PagamentoService service) {
        this.service = service;
    }

    /** A confirmação fictícia passa pelas regras do backend e banco. */
    @PostMapping("/{pedidoId}/pagamento")
    public ResponseEntity<Map<String, Object>> pagar(
            @PathVariable Long pedidoId,
            @AuthenticationPrincipal Jwt jwt) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        Long pagamentoId = service.realizarPagamento(
                pedidoId,
                usuarioId
        );

        return ResponseEntity.ok(Map.of(
                "pedidoId", pedidoId,
                "pagamentoId", pagamentoId,
                "status", "APROVADO",
                "mensagem", "Pagamento simulado aprovado."
        ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(
            IllegalArgumentException erro) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "erro", erro.getMessage()
                ));
    }
}
