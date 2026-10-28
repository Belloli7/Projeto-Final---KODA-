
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

/**
 * Controlador REST responsavel pelos pagamentos
 * simulados da plataforma de jogos digitais KODA.
 *
 * Disponibiliza uma rota para que clientes
 * autenticados realizem o pagamento de pedidos.
 *
 * Utiliza o PagamentoService para verificar
 * as regras de negocio e confirmar a compra
 * no banco de dados PostgreSQL.
 *
 * A identificacao do comprador e realizada
 * por meio do token JWT validado pelo
 * Spring Security.
 *
 * Os pagamentos sao exclusivamente simulados
 * e nao envolvem cobrancas financeiras reais.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PagamentoController {

    private final PagamentoService service;

    /**
     * Inicializa o controlador de pagamentos.
     *
     * O servico e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param service servico responsavel
     *                pelas regras de pagamento
     */
    public PagamentoController(PagamentoService service) {
        this.service = service;
    }

    /**
     * Realiza o pagamento simulado de um pedido.
     *
     * Endpoint: POST /api/pedidos/{pedidoId}/pagamento.
     *
     * Recebe o identificador do pedido pela URL
     * e identifica o cliente autenticado
     * utilizando o token JWT.
     *
     * O identificador do usuario e obtido
     * do campo subject do token validado
     * pelo Spring Security.
     *
     * Em seguida, encaminha as informacoes
     * ao PagamentoService, responsavel por:
     *
     * <ul>
     *   <li>Validar os identificadores;</li>
     *   <li>Verificar o proprietario do pedido;</li>
     *   <li>Confirmar que o pedido esta aberto;</li>
     *   <li>Registrar o pagamento pendente;</li>
     *   <li>Executar a procedure de confirmacao.</li>
     * </ul>
     *
     * Quando a operacao e concluida,
     * retorna HTTP 200 com o identificador
     * do pedido, o identificador do pagamento,
     * o status APROVADO e uma mensagem.
     *
     * A confirmacao no PostgreSQL tambem
     * permite acionar as triggers de auditoria
     * e liberacao dos jogos na biblioteca.
     *
     * @param pedidoId identificador do pedido
     *                 que sera pago
     * @param jwt token do cliente autenticado
     *            e validado pelo Spring Security
     * @return HTTP 200 com os dados do pagamento
     *         simulado aprovado
     * @throws IllegalArgumentException quando
     *         o pedido nao existir, nao pertencer
     *         ao cliente ou nao puder ser pago
     */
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

    /**
     * Trata erros de validacao relacionados
     * ao processamento de pagamentos simulados.
     *
     * Quando ocorre uma IllegalArgumentException
     * neste controlador, retorna HTTP 400
     * com a descricao do problema identificado.
     *
     * Esse tratamento permite informar erros
     * como pedido inexistente, pedido de outro
     * usuario ou pedido ja finalizado.
     *
     * @param erro excecao contendo a mensagem
     *             de validacao do pagamento
     * @return HTTP 400 com a descricao do erro
     */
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
