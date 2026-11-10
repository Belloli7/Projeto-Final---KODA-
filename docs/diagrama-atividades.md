# Diagrama de atividades — KODA

**Cenário:** criação de pedido (UC05/RF05) e pagamento simulado (UC06/RF06), com auditoria e liberação dos jogos na biblioteca.

![KODA — Diagrama de atividades: pedido e pagamento simulado](imagens/koda-diagrama-de-atividades.svg)

**Arquivos:** [SVG](imagens/koda-diagrama-de-atividades.svg) · [PlantUML](uml/atividades.puml) · [diagrama de sequência](diagrama-sequencia.md) · [casos de uso](casos-de-uso.md) · [requisitos](requisitos.md).

## Raias de responsabilidade

- **Cliente (consumidor da API):** usa o carrinho, pedidos, boleto ou PIX demonstrativo na interface React, que envia requisições autenticadas de criação e pagamento. A raia resume essa interação como mensagens HTTP, sem representar cada tela.
- **Backend Java:** identifica o cliente pelo token, verifica dados e permissões, executa serviços e devolve respostas HTTP.
- **PostgreSQL:** armazena pedido e itens, calcula total, registra pagamento, executa procedure e aciona triggers.

## Atividades e decisões

1. O cliente envia `POST /api/pedidos` com os IDs dos jogos selecionados.
2. O backend verifica a autenticação e valida os jogos, incluindo duplicidades e disponibilidade.
3. Para dados válidos, o PostgreSQL cria pedido `ABERTO`, registra os itens e atualiza o total; o backend retorna HTTP 201. Dados inválidos produzem resposta HTTP 400.
4. Posteriormente, no React, o cliente pode visualizar/imprimir um **boleto fictício** e clicar no botão manual de confirmação; ou **QR PIX demonstrativo escaneável** e abrir o link com a câmera de um celular na mesma rede Wi-Fi. O boleto envia `POST /api/pedidos/{pedidoId}/pagamento`; o QR usa `/api/pix-demo/{token}/confirmar`, que aciona o mesmo serviço de pagamento fictício.
5. O backend confere o titular do pedido e seu estado `ABERTO`.
6. O banco cria o pagamento `PENDENTE`, registra o evento de auditoria e executa `sp_confirmar_pagamento`.
7. Se estados, itens e valores estiverem válidos, o pagamento se torna `APROVADO`, o pedido se torna `PAGO` e as triggers registram auditoria e liberam os jogos na biblioteca. O backend responde HTTP 200.
8. Em caso de falha de validação, a API devolve erro; caso a procedure falhe, a transação do pagamento é revertida.

O diagrama apresenta decisões **Sim/Não**, início/fim e raias, com as duas requisições representadas separadamente. O React atual oferece catálogo, conta, carrinho, pedidos, boleto e PIX demonstrativos, cancelamento de pedido aberto, gestão ADMIN e biblioteca; a API Java valida e executa cada operação, e o PostgreSQL persiste os estados e registros. A figura modela o **núcleo de criação/confirmação de compra**. A leitura externa do QR e seu acompanhamento por polling foram adicionados posteriormente e não estão desenhados como raias separadas; o cadastro e a edição de nome/nickname, o cancelamento e o cadastro de jogos ADMIN são fluxos independentes e não são etapas obrigatórias dentro desse desenho.

**Evidências:** [plano de testes](plano-testes.md) e [capturas da API e do PostgreSQL](evidencias/evidencias%20-%20funcionalidades%20extras/README.md). Os SVGs recebidos da equipe foram conferidos quanto à estrutura e aos fluxos representados, sem nova execução do sistema.
