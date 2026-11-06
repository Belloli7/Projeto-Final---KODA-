# Diagrama de atividades — KODA

**Cenário modelado:** UC04 — Comprar jogo, associado aos requisitos RF05 (pedido e carrinho), RF06 (pagamento simulado) e RF07 (biblioteca). O backend Java já possui endpoints e testes para essas operações, mas o diagrama representa o **fluxo planejado de compra pela interface**; não afirma que a compra foi demonstrada de ponta a ponta no React.

![KODA — Diagrama de Atividades: Compra Simulada de Jogo](imagens/koda-diagrama-de-atividades.svg)

**Arquivos:** [SVG exportado pela equipe](imagens/koda-diagrama-de-atividades.svg) · [fonte PlantUML editável](uml/atividades.puml) · [diagrama de sequência](diagrama-sequencia.md) · [casos de uso](casos-de-uso.md) · [requisitos](requisitos.md).

## Responsabilidades (raias)

- **Cliente:** escolhe jogos, adiciona ao carrinho, solicita a finalização e recebe o resultado.
- **Sistema KODA:** verifica a autenticação, valida carrinho e jogos ativos, calcula o total, solicita a confirmação e apresenta mensagens de sucesso ou erro.
- **PostgreSQL:** registra pedido e itens, cria pagamento pendente, executa `sp_confirmar_pagamento` e aciona as triggers de auditoria e liberação da biblioteca.

## Fluxo e decisões

1. O cliente seleciona jogos e solicita a compra.
2. O sistema verifica autenticação, carrinho e jogos ativos.
3. **Dados da compra inválidos:** o sistema informa o erro, e o cliente visualiza a mensagem.
4. **Dados válidos:** o sistema calcula o total e o PostgreSQL cria pedido **ABERTO**, itens e pagamento **PENDENTE**, registrando o INSERT na auditoria.
5. O sistema solicita a confirmação de pagamento; a procedure valida os estados e a coerência dos itens/valores.
6. **Confirmação aprovada:** o pagamento passa a **APROVADO** e o pedido a **PAGO**, com triggers de auditoria e liberação dos jogos na biblioteca. A interface apresenta a compra concluída.
7. **Confirmação rejeitada:** o sistema informa a falha e o cliente visualiza a mensagem.

O diagrama usa **raias de responsabilidade, início/fim de fluxo e decisões condicionais**, mantendo os caminhos válidos e inválidos separados. Foi revisada a posição da atividade **“Informar dados inválidos”** para a raia *Sistema KODA*, conforme a versão final conferida.

## Estado do artefato

**Critério 3 de Engenharia de Software I — diagrama de atividades:** elaborado, revisado visualmente e publicado em SVG e PlantUML editável. O modelo descreve a compra planejada pela interface; em 03/11/2026 a equipe comprovou apenas a integração do **catálogo React → API Java → PostgreSQL** ([evidência](evidencias/KODA-integracao-react-postgresql.webp)). Os endpoints Java de compra já existem; uma compra pelo React não foi demonstrada. A validação acadêmica final é responsabilidade do professor.

**Nota de aderência (05/11/2026):** o desenho é um **modelo conceitual do processo**, não uma captura de uma tela de compra em funcionamento. No código real, `POST /api/pedidos` registra pedido e itens; `POST /api/pedidos/{pedidoId}/pagamento` cria o pagamento pendente e chama a procedure de confirmação. Portanto, o pagamento não é criado automaticamente no mesmo endpoint de criação do pedido. A professora, segundo a equipe, admite interface simples e foco no backend. A fonte PlantUML e o SVG foram preservados como artefatos originais de modelagem; consulte [requisitos revisados](requisitos.md).
