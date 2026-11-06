# Diagrama de sequência — KODA

**Cenário modelado:** UC04 — Comprar jogo / RF05 (pedido e itens), RF06 (pagamento simulado) e RF07 (biblioteca do cliente). O backend Java já oferece endpoints para esses fluxos e há testes de API/banco, mas o diagrama representa a **compra planejada do ponto de vista da interface**, não uma compra demonstrada de ponta a ponta no React.

![KODA — Diagrama de Sequência: Compra Simulada de Jogo](imagens/koda-diagrama-de-sequencia.svg)

**Artefatos:** [SVG exportado pela equipe](imagens/koda-diagrama-de-sequencia.svg) · [PlantUML editável](uml/sequencia.puml) · [casos de uso](casos-de-uso.md) · [requisitos](requisitos.md).

## Participantes

- **Cliente:** solicita a compra e recebe o resultado.
- **Interface Web:** encaminha a solicitação e exibe mensagens.
- **API Java:** recebe a solicitação e devolve uma resposta para a interface (integração planejada).
- **Serviço de Pedidos:** valida cliente e carrinho, cria pedido e pagamento e solicita confirmação (integração planejada).
- **PostgreSQL:** armazena pedido/pagamento e executa regras de confirmação, auditoria e liberação da biblioteca.

## Fluxo representado

1. Cliente escolhe jogo; a interface envia a compra à API e ao serviço.
2. Se cliente ou carrinho forem inválidos, a aplicação retorna uma mensagem de erro.
3. Caso sejam válidos, o serviço cria o pedido **ABERTO** com seus itens e o pagamento **PENDENTE**.
4. O INSERT de pagamento dispara a trigger de auditoria.
5. O serviço chama `sp_confirmar_pagamento(id)`, cuja implementação SQL valida os estados e os valores dos itens.
6. Na confirmação, o pagamento muda para **APROVADO** (trigger de auditoria), o pedido para **PAGO** (trigger de liberação dos jogos na biblioteca) e a interface exibe sucesso.
7. Se uma validação da confirmação falhar, o serviço retorna erro, sem representar uma compra paga.

O diagrama inclui blocos **alt** para os cenários de sucesso e falha e mensagens numeradas automaticamente.

**Atualização contextual (03/11/2026):** além das triggers e procedures testadas no PostgreSQL, o backend Java possui controllers de pedido, pagamento e biblioteca, com evidências de funcionalidades extras. A integração **efetivamente demonstrada no React foi somente a do catálogo** ([print](evidencias/KODA-integracao-react-postgresql.webp)); a compra pela interface ainda não foi demonstrada. O desenho continua sendo um artefato de Engenharia de Software I e não comprova, isoladamente, uma compra ponta a ponta.

**Situação documental (revisão 05/11/2026):** o SVG e o PlantUML permanecem como representação do **fluxo conceitual da compra**, e não como registro exato de uma interface React que compra. Na implementação, **criação do pedido** e **pagamento** são operações HTTP separadas: `POST /api/pedidos` cria pedido/itens; posteriormente, `POST /api/pedidos/{pedidoId}/pagamento` cria o pagamento pendente e chama a procedure. Assim, trechos do diagrama que agrupem tudo em uma chamada correspondem à **abstração original do processo**. A biblioteca pode ser consultada em `GET /api/biblioteca`. SVG e PlantUML foram preservados; a avaliação definitiva cabe ao professor.
