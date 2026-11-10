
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

/**
 * Controlador REST responsavel pelos pedidos
 * de compra de jogos digitais da plataforma KODA.
 *
 * Disponibiliza funcionalidades para criar pedidos
 * e consultar o historico de compras dos clientes.
 *
 * Utiliza o PedidoService para executar as regras
 * de negocio e acessar os dados do PostgreSQL.
 *
 * O cliente e identificado por meio do token JWT
 * validado pelo Spring Security.
 *
 * As permissoes de acesso sao definidas
 * na configuracao de seguranca da aplicacao.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    /**
     * Inicializa o controlador de pedidos.
     *
     * O servico e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param service servico responsavel
     *                pelas regras de negocio dos pedidos
     */
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    /**
     * Cria um pedido para o cliente autenticado.
     *
     * Endpoint: POST /api/pedidos.
     *
     * O identificador do comprador e obtido
     * diretamente do token JWT validado
     * pelo Spring Security.
     *
     * Recebe os identificadores dos jogos
     * selecionados e encaminha as informacoes
     * ao PedidoService.
     *
     * O servico valida os jogos, registra
     * o pedido e calcula seu valor total.
     *
     * Quando a operacao e concluida,
     * retorna HTTP 201 com os dados do pedido.
     *
     * @param jwt token do cliente autenticado
     * @param request jogos selecionados para compra
     * @return HTTP 201 com os dados do pedido criado
     * @throws IllegalArgumentException quando
     *         os dados do pedido forem invalidos
     */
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

    /**
     * Cancela o proprio pedido ainda ABERTO, sem estorno de compras pagas.
     * @param jwt identificacao do cliente autenticado
     * @param pedidoId ID do pedido a cancelar
     * @return pedido com status CANCELADO
     */
    @PostMapping("/{pedidoId}/cancelar")
    public ResponseEntity<Pedido> cancelarPedido(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable Long pedidoId) {
        Long usuarioId = Long.valueOf(jwt.getSubject());
        return ResponseEntity.ok(service.cancelarPedido(usuarioId, pedidoId));
    }

    /**
     * Trata erros de validacao relacionados
     * a criacao e consulta de pedidos.
     *
     * Quando ocorre uma IllegalArgumentException,
     * retorna HTTP 400 com a mensagem do erro.
     *
     * @param erro excecao contendo a mensagem
     *             de validacao
     * @return HTTP 400 com a descricao do erro
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarErro(
            IllegalArgumentException erro) {

        return ResponseEntity
                .badRequest()
                .body(Map.of("erro", erro.getMessage()));
    }

    /**
     * Representa os dados recebidos pela API
     * para a criacao de um novo pedido.
     *
     * Contem a lista de identificadores
     * dos jogos selecionados pelo cliente.
     *
     * @param jogoIds lista de identificadores
     *                dos jogos selecionados
     */
    public record CriarPedidoRequest(
            List<Long> jogoIds
    ) {
    }

    /**
     * Retorna o historico de pedidos
     * do cliente autenticado.
     *
     * Endpoint: GET /api/pedidos.
     *
     * O identificador do cliente e obtido
     * diretamente do token JWT.
     *
     * O PedidoService consulta os pedidos
     * pertencentes ao usuario identificado.
     *
     * Os resultados sao apresentados
     * do pedido mais recente para o mais antigo.
     *
     * A resposta inclui o identificador,
     * o cliente, o status e o valor total
     * de cada pedido.
     *
     * @param jwt token do cliente autenticado
     * @return HTTP 200 com a lista de pedidos
     *         do cliente ou uma lista vazia
     */
    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos(
            @AuthenticationPrincipal Jwt jwt) {

        Long usuarioId = Long.valueOf(jwt.getSubject());

        List<Pedido> pedidos =
                service.listarPedidos(usuarioId);

        return ResponseEntity.ok(pedidos);
    }
}
