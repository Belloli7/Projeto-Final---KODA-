# Diagrama de sequência — KODA

**Cenário modelado:** UC04 — Comprar jogo / RF05 (pedido e itens), RF06 (pagamento simulado) e RF07 (biblioteca do cliente). O diagrama apresenta um **fluxo planejado de integração Java**, não uma funcionalidade já concluída no backend.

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

**Estado da implementação em 20/10/2026:** as duas triggers e a procedure de confirmação foram testadas diretamente no PostgreSQL pela equipe no contexto de BDII. A orquestração da compra pelo frontend/API/serviço ainda é planejada. O desenho é um artefato de Engenharia de Software I e não comprova a integração em execução.

**Situação documental:** SVG conferido visualmente pela equipe e versão editável PlantUML publicada no GitHub. Avaliação definitiva do critério cabe ao professor.
