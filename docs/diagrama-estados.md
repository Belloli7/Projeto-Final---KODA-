# Diagrama de estados — KODA

**Objeto modelado:** ciclo de vida do pedido de compra simulada, de acordo com os estados da tabela `pedido`, as regras de negócio RN03–RN07 e as procedures PostgreSQL `sp_confirmar_pagamento` e `sp_cancelar_pedido`.

![KODA — Diagrama de Estados: Ciclo de Vida do Pedido](imagens/koda-diagrama-de-estados.svg)

**Arquivos:** [SVG exportado pela equipe](imagens/koda-diagrama-de-estados.svg) · [PlantUML editável](uml/estados.puml) · [requisitos](requisitos.md) · [procedures](../sql/06_procedures.sql) · [triggers](../sql/05_triggers.sql).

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

**Critério 4 de Engenharia de Software I — diagrama de estados:** SVG atualizado recebido da equipe e fonte PlantUML sincronizada em 10/11/2026. A anotação de `ABERTO` foi corrigida: os itens são registrados na **criação do pedido**, não existe botão para adicionar itens depois. O diagrama explicita cancelamento pelo titular, pagamento exclusivamente simulado e estados finais. O teste das procedures foi informado pela equipe no contexto de BDII. A avaliação final compete ao professor.

**Integração com o frontend atual (10/11/2026):** o React já permite ao cliente criar pedidos e acionar o pagamento simulado de um pedido `ABERTO`, inclusive depois de visualizar o boleto ou PIX demonstrativo. A exibição/impressão desse boleto **não muda o estado do pedido**: apenas a confirmação fictícia feita pela API pode produzir a transição `ABERTO → PAGO`, após as validações do backend e do PostgreSQL. Não há status `BOLETO` nem liquidação bancária real. A transição `ABERTO → CANCELADO` continua documentada pela stored procedure SQL; **agora existe botão em Meus pedidos e endpoint autenticado `POST /api/pedidos/{pedidoId}/cancelar`**, que exige titularidade pelo JWT e chama a procedure. Pedidos `PAGO` continuam sem cancelamento ou estorno. O diagrama não modela edição de perfil, pois esta não altera o ciclo de vida do pedido. Consulte [requisitos.md](requisitos.md).
