# Casos de uso — KODA

O diagrama de casos de uso representa o sistema KODA (frontend React, API Java e PostgreSQL), com cinco atores e quatorze casos de uso: RF01–RF12 originais mais RF13 e RF14 (novas extensões). Na versão atual, **RF01–RF09 têm interação no React e/ou em seus endpoints**; RF10–RF12 são operações técnicas do PostgreSQL, sem telas públicas. A fonte PlantUML incorpora também cancelamento e gestão administrativa; RF10–RF12 seguem tarefas técnicas do banco.

![KODA — Diagrama de casos de uso do sistema implementado](imagens/casos-de-uso-koda.svg)

**Arquivos:** [diagrama SVG](imagens/casos-de-uso-koda.svg) · [fonte PlantUML](uml/casos-de-uso.puml) · [requisitos](requisitos.md).

## Casos de uso

| Caso | Requisito | Ator | Operação do sistema |
|---|---|---|---|
| UC01 — Cadastrar cliente | RF01 | Visitante | `POST /api/usuarios`: valida os dados e registra senha com hash BCrypt. |
| UC02 — Autenticar usuário | RF02 | Cliente / Administrador | `POST /api/usuarios/login`: valida as credenciais e retorna JWT com perfil. |
| UC03 — Consultar catálogo e filtrar jogos | RF03 | Visitante / Cliente | React consulta `GET /api/jogos`, pesquisa jogos por texto e aplica filtros de categorias. |
| UC04 — Consultar detalhes de jogo | RF04 | Visitante / Cliente | `GET /api/jogos/{id}`: retorna dados do jogo ativo. |
| UC05 — Criar pedido | RF05 | Cliente | React: carrinho e botão de criar pedido; `POST /api/pedidos` valida `jogoIds`, registra pedido/itens e total. |
| UC06 — Realizar pagamento simulado | RF06 | Cliente | React: escolhe boleto ou PIX visual **meramente demonstrativo**; a confirmação simulada chama `POST /api/pedidos/{pedidoId}/pagamento`, que confirma pagamento fictício pela procedure e aciona triggers. |
| UC07 — Consultar biblioteca | RF07 | Cliente | Tela **Biblioteca** no React consulta `GET /api/biblioteca`, com JWT, para exibir jogos adquiridos. |
| UC08 — Consultar pedidos | RF08 | Cliente | Tela **Meus pedidos** consulta `GET /api/pedidos` e exibe valor, número e status dos próprios pedidos. |
| UC09 — Verificar acesso ADMIN | RF09 | Administrador | `GET /api/admin/status`: confirma autorização do perfil ADMIN. Na demonstração local, a interface exibiu a resposta de autorização após login com conta de teste ADMIN. |
| UC10 — Consultar relatórios SQL | RF10 | Auditor técnico | Consultas e VIEWs de vendas, faturamento e jogos em `sql/08_relatorios.sql`. |
| UC11 — Consultar auditoria de pagamentos | RF11 | Auditor técnico | Consulta os registros produzidos pela trigger na tabela `auditoria_pagamento`. |
| UC12 — Realizar backup e restauração | RF12 | Operador técnico | Executa os procedimentos documentados para PostgreSQL em ambiente de teste. |
| UC13 — Cancelar pedido ABERTO | RF13 | Cliente | `POST /api/pedidos/{pedidoId}/cancelar` com JWT; procedure cancela pedido próprio aberto sem estorno financeiro. |
| UC14 — Cadastrar, editar e desativar jogos | RF14 | Administrador | `GET /api/admin/categorias`, `POST /api/admin/jogos`, `PUT /api/admin/jogos/{id}` e `DELETE /api/admin/jogos/{id}` com JWT ADMIN; edição preserva preços históricos e desativação lógica preserva compras. |

## Fluxos relacionados

A criação do pedido (UC05) e a confirmação do pagamento simulado (UC06) são **duas requisições HTTP separadas**, acionadas pelas telas React. O cliente seleciona jogos no carrinho, cria o pedido e pode abrir boleto ou PIX demonstrativos **não pagáveis**; somente o botão de simulação escolhido chama a API para confirmar a compra fictícia. Na confirmação válida, o PostgreSQL registra a auditoria e libera os jogos na biblioteca, que o React consulta. O backend continua responsável pelas regras de negócio e pela autorização.

Os casos UC10 a UC12 representam atividades técnicas realizadas por consultas, scripts e ferramentas PostgreSQL, não por telas do site. **Complemento ao RF02, fora dos quatorze casos de uso desenhados:** a tela **Meu perfil** permite a usuários autenticados alterar somente o próprio nome de cadastro e apelido (nickname), via `PATCH /api/usuarios/me`, identificando a conta pelo JWT. O nome e o apelido persistem no banco (`usuario.nome` e `usuario.apelido`), sem alterar as credenciais ou o perfil. Essa funcionalidade adicional não foi transformada em outro caso de uso, pois os RF13 e RF14 representam cancelamento e administração.

**Limites:** o cadastro público cria somente CLIENTE. A promoção de uma conta própria de teste para ADMIN depende de operação autorizada no PostgreSQL e novo login; o diagrama assume o administrador já autenticado, sem modelar a atribuição de perfis. Cancelamento exige pedido `ABERTO` pertencente ao cliente; já pago não pode ser estornado. O PIX exibe QR Code decorativo não escaneável, sem uso de celular, e é confirmado somente por botão no KODA. O ADMIN escolhe categoria existente, cadastra, edita e desativa jogos; não exclui itens nem altera a biblioteca de compras anteriores. A edição substitui os vínculos atuais por uma categoria e requer `sql/16_edicao_jogos.sql` nos bancos existentes. A migração 16 foi aplicada no banco local e as seis verificações de privilégios ADMIN registradas retornaram `true`. Em 20/11/2026, a edição de preço de Noite no Farol (ID 4) foi comprovada por `PUT /api/admin/jogos/4`, com resposta HTTP 200 e retorno de R$ 40,90; a consulta SQL confirmou a persistência em `jogo.preco` e a preservação dos preços históricos dos itens 8, 26 e 62 em R$ 39,90. O preço do catálogo foi restaurado a R$ 39,90 e a consulta final confirmou os valores históricos intactos. O cenário comprova um caso positivo de edição de preço, mas não todos os campos nem os cenários negativos. As seis capturas HTTP e SQL estão anexadas em [evidencias/edicao-admin-preco/](evidencias/edicao-admin-preco/) e relacionadas no [registro detalhado](evidencias/edicao-admin-preco.md). Os resultados locais de cancelamento e gerenciamento administrativo estão registrados no [plano de testes](plano-testes.md) e nas evidências correspondentes.

**Referências:** [diagrama de sequência](diagrama-sequencia.md) · [diagrama de atividades](diagrama-atividades.md) · [modelo relacional](modelo-relacional.md) · [requisitos do sistema](requisitos.md).
