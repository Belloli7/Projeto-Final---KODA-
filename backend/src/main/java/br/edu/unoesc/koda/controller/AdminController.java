
package br.edu.unoesc.koda.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST responsavel pelas funcionalidades
 * administrativas da plataforma KODA.
 *
 * <p>Disponibiliza endpoints destinados aos usuarios
 * que possuem o perfil de acesso ADMIN.</p>
 *
 * <p>O controle de acesso e realizado pelo
 * Spring Security, utilizando tokens JWT
 * e as regras definidas em SecurityConfig.</p>
 *
 * <p>Clientes autenticados com perfil CLIENTE
 * nao possuem permissao para acessar
 * os endpoints administrativos.</p>
 *
 * <p>Atualmente, este controlador disponibiliza
 * uma rota para verificar se o acesso
 * administrativo esta autorizado.</p>
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    /**
     * Construtor padrao do controlador administrativo.
     *
     * Permite a criacao da instancia do controlador
     * pelo Spring Boot.
     */
    public AdminController() {
    }

    /**
     * Verifica o acesso a area administrativa.
     *
     * <p>Endpoint: GET /api/admin/status.</p>
     *
     * <p>O Spring Security verifica se o usuario
     * esta autenticado e possui perfil ADMIN
     * antes de permitir a execucao do metodo.</p>
     *
     * <p>Quando o acesso e autorizado, retorna
     * HTTP 200 com as seguintes informacoes:</p>
     *
     * <ul>
     *   <li>Nome da plataforma KODA;</li>
     *   <li>Perfil administrativo ADMIN;</li>
     *   <li>Mensagem de acesso autorizado.</li>
     * </ul>
     *
     * <p>Usuarios sem autenticacao recebem HTTP 401.</p>
     *
     * <p>Usuarios autenticados sem o perfil ADMIN
     * recebem HTTP 403.</p>
     *
     * <p>Esses bloqueios sao realizados pelo
     * Spring Security antes da execucao do metodo.</p>
     *
     * @return HTTP 200 com as informacoes
     *         de confirmacao do acesso administrativo
     */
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
