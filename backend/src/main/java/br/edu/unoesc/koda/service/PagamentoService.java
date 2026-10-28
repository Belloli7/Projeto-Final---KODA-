
package br.edu.unoesc.koda.service;

import br.edu.unoesc.koda.model.Pedido;
import br.edu.unoesc.koda.repository.PagamentoRepository;
import br.edu.unoesc.koda.repository.PedidoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico responsavel pelas regras de negocio
 * dos pagamentos simulados da plataforma KODA.
 *
 * Coordena a validacao dos pedidos e a confirmacao
 * dos pagamentos realizados pelos clientes.
 *
 * Integra o Java com o PostgreSQL, utilizando
 * os repositorios de pedidos e pagamentos.
 *
 * A confirmacao utiliza a stored procedure
 * sp_confirmar_pagamento, que atualiza
 * os status do pagamento e do pedido.
 *
 * A alteracao do status do pedido aciona
 * uma trigger que libera os jogos adquiridos
 * na biblioteca do comprador.
 *
 * Os pagamentos sao ficticios e nao envolvem
 * transacoes financeiras reais.
 */
@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoRepository pedidoRepository;

    /**
     * Inicializa o servico de pagamentos.
     *
     * Os repositorios sao fornecidos pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param pagamentoRepository repositorio responsavel
     *                            pelos registros de pagamento
     * @param pedidoRepository repositorio responsavel
     *                         pelas consultas aos pedidos
     */
    public PagamentoService(
            PagamentoRepository pagamentoRepository,
            PedidoRepository pedidoRepository) {

        this.pagamentoRepository = pagamentoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    /**
     * Realiza o pagamento simulado de um pedido.
     *
     * Inicialmente, verifica se os identificadores
     * do pedido e do usuario sao validos.
     *
     * Em seguida, consulta o pedido no PostgreSQL
     * e verifica se ele pertence ao comprador
     * informado e se possui status ABERTO.
     *
     * Caso as validacoes sejam aprovadas,
     * registra um pagamento com status PENDENTE.
     *
     * Posteriormente, executa a stored procedure
     * sp_confirmar_pagamento, responsavel por
     * validar os valores e confirmar a operacao.
     *
     * Quando o pagamento e aprovado:
     *
     * <ul>
     *   <li>O pagamento passa para APROVADO;</li>
     *   <li>O pedido passa para PAGO;</li>
     *   <li>Os jogos sao liberados na biblioteca;</li>
     *   <li>A auditoria registra as alteracoes.</li>
     * </ul>
     *
     * A operacao utiliza uma transacao para
     * manter a consistencia dos dados.
     *
     * Se ocorrer uma excecao durante a operacao,
     * a transacao sera revertida.
     *
     * @param pedidoId identificador do pedido
     *                 que sera pago
     * @param usuarioId identificador do cliente
     *                  proprietario do pedido
     * @return identificador do pagamento confirmado
     * @throws IllegalArgumentException quando
     *         os identificadores forem invalidos,
     *         o pedido nao pertencer ao cliente,
     *         nao estiver aberto ou o pagamento
     *         nao puder ser criado
     */
    @Transactional
    public Long realizarPagamento(
            Long pedidoId,
            Long usuarioId) {

        if (pedidoId == null || pedidoId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do pedido invalido."
            );
        }

        if (usuarioId == null || usuarioId <= 0) {
            throw new IllegalArgumentException(
                "Identificador do usuario invalido."
            );
        }

        Pedido pedido = pedidoRepository
                .buscarPorIdEUsuario(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                    "Pedido nao encontrado para este usuario."
                ));

        if (!"ABERTO".equals(pedido.getStatus())) {
            throw new IllegalArgumentException(
                "O pedido nao esta aberto para pagamento."
            );
        }

        Long pagamentoId = pagamentoRepository
                .criarPagamentoPendente(pedidoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                    "Nao foi possivel criar o pagamento."
                ));

        pagamentoRepository.confirmarPagamento(
                pagamentoId
        );

        return pagamentoId;
    }
}
