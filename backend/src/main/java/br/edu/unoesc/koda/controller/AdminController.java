
package br.edu.unoesc.koda.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Disponibiliza a verificação de acesso exclusivo do ADMIN. */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    public AdminController() {
    }

    /** Esta rota só responde para usuários ADMIN autenticados. */
    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> verificarAcesso() {

        return ResponseEntity.ok(
            Map.of(
                "sistema", "KODA",
                "perfil", "ADMIN",
                "mensagem", "Acesso administrativo autorizado."
            )
        );
    }
}
