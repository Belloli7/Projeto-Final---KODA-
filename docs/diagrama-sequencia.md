# Diagrama de sequência — KODA

**Cenário:** criação de pedido (UC05/RF05) seguida de pagamento simulado (UC06/RF06), com registro de auditoria e disponibilização dos jogos na biblioteca (RF07).

![KODA — Diagrama de sequência: pedido e pagamento simulado](imagens/koda-diagrama-de-sequencia.svg)

**Arquivos:** [SVG](imagens/koda-diagrama-de-sequencia.svg) · [PlantUML](uml/sequencia.puml) · [casos de uso](casos-de-uso.md) · [requisitos](requisitos.md).

## Participantes

- Cliente consumidor da API, autenticado por token JWT.
- `PedidoController`, `PedidoService` e `PedidoRepository`.
- `PagamentoController`, `PagamentoService` e `PagamentoRepository`.
- PostgreSQL, responsável pelos registros, procedures e triggers.

## Fluxo representado

1. O cliente envia `POST /api/pedidos` com JWT e `jogoIds`.
2. `PedidoService` verifica a lista de jogos, IDs e duplicidades. Os casos inválidos são tratados com HTTP 400.
3. `PedidoRepository` grava pedido `ABERTO`, adiciona jogos ativos, calcula o total e consulta o pedido criado. A API retorna HTTP 201.
4. Em **outra requisição**, o cliente envia `POST /api/pedidos/{pedidoId}/pagamento` com JWT.
5. `PagamentoService` verifica se o pedido pertence ao cliente e está `ABERTO`; em seguida, `PagamentoRepository` registra um pagamento `PENDENTE`.
6. A trigger `tg_auditar_pagamento` registra o INSERT. O repositório chama `sp_confirmar_pagamento(pagamentoId)`, que valida estados, itens e valores.
7. Na confirmação válida, o pagamento se torna `APROVADO` e o pedido se torna `PAGO`. As triggers registram a alteração e liberam os jogos na biblioteca. A API retorna HTTP 200.
8. Os caminhos alternativos mostram requisições inválidas, tentativas sem pagamento elegível e erros de confirmação. A transação de pagamento é revertida em caso de exceção.

O diagrama inclui blocos UML **alt**, um bloco **loop** para os jogos do pedido e mensagens numeradas. Representa o fluxo efetivo dos controllers, services e repositories Java, combinado às regras SQL.

**Integração:** a interface React exibe o catálogo; a criação de pedidos e o pagamento simulado são operações da API. Os testes de API e PostgreSQL informados pela equipe estão em [plano de testes](plano-testes.md) e [evidências](evidencias/evidencias%20-%20funcionalidades%20extras/README.md). A validação acadêmica do diagrama cabe à professora.
