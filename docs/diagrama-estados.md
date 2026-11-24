# Diagrama de estados — KODA

**Objeto modelado:** ciclo de vida do pedido de compra simulada, de acordo com os estados da tabela `pedido`, as regras de negócio RN03–RN07 e as procedures PostgreSQL `sp_confirmar_pagamento` e `sp_cancelar_pedido`.

![KODA — Diagrama de Estados: Ciclo de Vida do Pedido](imagens/koda-diagrama-de-estados.svg)

**Arquivos:** [SVG que exportamos](imagens/koda-diagrama-de-estados.svg) · [PlantUML editável](uml/estados.puml) · [requisitos](requisitos.md) · [procedures](../sql/06_procedures.sql) · [triggers](../sql/05_triggers.sql).

## Estados e transições

| Estado | Significado | Transições previstas |
|---|---|---|
| `ABERTO` | Pedido criado com itens registrados e valor total calculado; ainda não pago nem cancelado | Para `PAGO` após confirmação válida; para `CANCELADO` pelo titular usando a API e a procedure |
| `PAGO` | Pagamento aprovado e pedido confirmado; a trigger libera os jogos na biblioteca | Nenhuma transição adicional no fluxo modelado |
| `CANCELADO` | Pedido cancelado; eventual pagamento pendente também é cancelado | Nenhuma transição adicional no fluxo modelado |

O nó inicial UML indica a criação do pedido com estado `ABERTO`. As transições para `PAGO` e `CANCELADO` partem de `ABERTO`, e os dois estados seguem para o nó final do fluxo do diagrama. **O nó final não apaga registros** e não representa um status adicional armazenado no banco.

**Regras:** `sp_confirmar_pagamento` exige pedido `ABERTO`, pagamento `PENDENTE`, pelo menos um item e coerência entre valores. `sp_cancelar_pedido` exige pedido `ABERTO` e cancela também eventual pagamento pendente. Tentativas inválidas geram erro e não causam uma transição válida. A trigger de biblioteca executa quando o pedido passa a `PAGO`.

**Limite do desenho:** trata-se do fluxo controlado pelas procedures autorizadas na configuração acadêmica. A coluna `pedido.status` tem CHECK para `ABERTO`, `PAGO` e `CANCELADO`; o CHECK sozinho não impõe todas as transições — também dependem das procedures, permissões e da aplicação.

## Situação documental

**Critério 4 de Engenharia de Software I — diagrama de estados:** o SVG e a fonte PlantUML representam `ABERTO` com itens já registrados, as transições para `PAGO` e `CANCELADO`, e os estados finais. O cancelamento exige titularidade e a confirmação de pagamento é exclusivamente simulada. Os resultados dos testes de procedures estão no [plano de testes](plano-testes.md). A avaliação acadêmica cabe ao professor.

**Integração com o frontend:** a interface permite criar pedidos e simular o pagamento de pedidos `ABERTO`, inclusive após visualizar boleto ou PIX demonstrativos. Apenas a confirmação pela API, sujeita às validações do Java e do PostgreSQL, pode produzir `ABERTO → PAGO`; visualizar ou imprimir o boleto não altera o pedido. O cliente também pode cancelar seu pedido aberto por `POST /api/pedidos/{pedidoId}/cancelar`, que utiliza a procedure SQL. Não há estorno de pedidos `PAGO`, nem estado bancário `BOLETO`. Consulte os [requisitos](requisitos.md).

## Exemplos de transições

A tabela abaixo apresenta cenários esperados de acordo com as regras de negócio e o ciclo de vida dos pedidos.

| Estado atual | Operação solicitada | Resultado esperado |
|---|---|---|
| ABERTO | Confirmar pagamento válido | Transição para PAGO |
| ABERTO | Cancelar pelo titular | Transição para CANCELADO |
| ABERTO | Visualizar boleto demonstrativo | Permanece ABERTO |
| ABERTO | Visualizar PIX demonstrativo | Permanece ABERTO |
| PAGO | Solicitar cancelamento | Operação não permitida |
| PAGO | Confirmar novamente o pagamento | Operação não permitida |
| CANCELADO | Solicitar pagamento | Operação não permitida |
| CANCELADO | Solicitar novo cancelamento | Operação não permitida |

Esses cenários representam os comportamentos esperados do sistema e auxiliam na compreensão das transições permitidas e das restrições de negócio. Não constituem, por si só, evidências de testes executados.
