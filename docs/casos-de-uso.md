# Casos de uso — KODA

O diagrama de casos de uso representa o sistema KODA (frontend React, API Java e PostgreSQL), com cinco atores e doze casos de uso vinculados aos requisitos RF01 a RF12. Na versão atual, **RF01–RF09 têm interação no React e/ou em seus endpoints**; RF10–RF12 são operações técnicas do PostgreSQL, sem telas públicas. O desenho mantém o escopo dos doze requisitos originais.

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
| UC06 — Realizar pagamento simulado | RF06 | Cliente | React: visualiza e pode imprimir boleto **meramente demonstrativo**; o botão de simulação chama `POST /api/pedidos/{pedidoId}/pagamento`, que confirma pagamento fictício pela procedure e aciona triggers. |
| UC07 — Consultar biblioteca | RF07 | Cliente | Tela **Biblioteca** no React consulta `GET /api/biblioteca`, com JWT, para exibir jogos adquiridos. |
| UC08 — Consultar pedidos | RF08 | Cliente | Tela **Meus pedidos** consulta `GET /api/pedidos` e exibe valor, número e status dos próprios pedidos. |
| UC09 — Verificar acesso ADMIN | RF09 | Administrador | `GET /api/admin/status`: confirma autorização do perfil ADMIN. |
| UC10 — Consultar relatórios SQL | RF10 | Auditor técnico | Consultas e VIEWs de vendas, faturamento e jogos em `sql/08_relatorios.sql`. |
| UC11 — Consultar auditoria de pagamentos | RF11 | Auditor técnico | Consulta os registros produzidos pela trigger na tabela `auditoria_pagamento`. |
| UC12 — Realizar backup e restauração | RF12 | Operador técnico | Executa os procedimentos documentados para PostgreSQL em ambiente de teste. |

## Fluxos relacionados

A criação do pedido (UC05) e a confirmação do pagamento simulado (UC06) são **duas requisições HTTP separadas**, acionadas pelas telas React. O cliente seleciona jogos no carrinho, cria o pedido e pode abrir um boleto **visual e não pagável**; somente o botão **Simular pagamento do boleto** chama a API para confirmar a compra fictícia. Na confirmação válida, o PostgreSQL registra a auditoria e libera os jogos na biblioteca, que o React consulta. O backend continua responsável pelas regras de negócio e pela autorização.

Os casos UC10 a UC12 representam atividades técnicas realizadas por consultas, scripts e ferramentas PostgreSQL, não por telas do site. **Complemento ao RF02, fora dos doze casos de uso do diagrama:** a tela **Meu perfil** permite a usuários autenticados alterar somente o próprio nome de cadastro e apelido (nickname), via `PATCH /api/usuarios/me`, identificando a conta pelo JWT. O nome e o apelido persistem no banco (`usuario.nome` e `usuario.apelido`), sem alterar as credenciais ou o perfil. Essa funcionalidade adicional não é apresentada como um décimo terceiro caso desenhado.

**Referências:** [diagrama de sequência](diagrama-sequencia.md) · [diagrama de atividades](diagrama-atividades.md) · [modelo relacional](modelo-relacional.md) · [matriz avaliativa](matriz-avaliacao.md).
