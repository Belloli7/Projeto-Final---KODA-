# Diagrama de sequência — KODA

**Cenário:** criação de pedido (UC05/RF05) seguida de pagamento simulado (UC06/RF06), com registro de auditoria e disponibilização dos jogos na biblioteca (RF07).

![KODA — Diagrama de sequência: pedido e pagamento simulado](imagens/koda-diagrama-de-sequencia.svg)

**Arquivos:** [SVG](imagens/koda-diagrama-de-sequencia.svg) · [PlantUML](uml/sequencia.puml) · [casos de uso](casos-de-uso.md) · [requisitos](requisitos.md).

## Participantes

- Cliente autenticado por JWT, interagindo com o frontend React (carrinho, pedidos e botão de pagamento simulado). O diagrama o representa como **ator externo consumidor da API**, sem desenhar cada componente visual React.
- `PedidoController`, `PedidoService` e `PedidoRepository`.
- `PagamentoController`, `PagamentoService` e `PagamentoRepository`.
- PostgreSQL, responsável pelos registros, procedures e triggers.

## Fluxo representado

1. O cliente envia `POST /api/pedidos` com JWT e `jogoIds`.
2. `PedidoService` verifica a lista de jogos, IDs e duplicidades. Os casos inválidos são tratados com HTTP 400.
3. `PedidoRepository` grava pedido `ABERTO`, adiciona jogos ativos, calcula o total e consulta o pedido criado. A API retorna HTTP 201.
4. Em **outra requisição**, depois de criar o pedido, o cliente pode visualizar um **boleto ou PIX com QR Code apenas ilustrativo não escaneável** no React (sem cobrança bancária) e acionar o botão de **simulação correspondente**; então o frontend envia `POST /api/pedidos/{pedidoId}/pagamento` com JWT.
5. `PagamentoService` verifica se o pedido pertence ao cliente e está `ABERTO`; em seguida, `PagamentoRepository` registra um pagamento `PENDENTE`.
6. A trigger `tg_auditar_pagamento` registra o INSERT. O repositório chama `sp_confirmar_pagamento(pagamentoId)`, que valida estados, itens e valores.
7. Na confirmação válida, o pagamento se torna `APROVADO` e o pedido se torna `PAGO`. As triggers registram a alteração e liberam os jogos na biblioteca. A API retorna HTTP 200.
8. Os caminhos alternativos mostram requisições inválidas, tentativas sem pagamento elegível e erros de confirmação. A transação de pagamento é revertida em caso de exceção.

O diagrama inclui blocos UML **alt**, um bloco **loop** para os jogos do pedido e mensagens numeradas. Representa o fluxo efetivo dos controllers, services e repositories Java, combinado às regras SQL.

**Integração com a interface:** o React oferece cadastro, login, catálogo, carrinho, pedidos, boleto ou PIX fictícios, pagamento simulado, histórico, biblioteca e perfil. Este diagrama representa apenas o fluxo de pedido e pagamento pelos controllers, services, repositories e PostgreSQL; boleto e PIX são alternativas visuais que utilizam o mesmo endpoint de pagamento, sem operação bancária. A edição do perfil, o cancelamento de pedidos e a administração de jogos são fluxos independentes. Consulte os resultados em [plano de testes](plano-testes.md) e [evidências](evidencias/evidencias%20-%20funcionalidades%20extras/README.md). A avaliação acadêmica cabe à professora.
