# Casos de uso — KODA

O diagrama de casos de uso representa as funcionalidades do KODA implementadas no React, na API Java e no PostgreSQL, com cinco atores e doze casos de uso vinculados aos requisitos funcionais RF01 a RF12.

![KODA — Diagrama de casos de uso do sistema implementado](imagens/casos-de-uso-koda.svg)

**Arquivos:** [diagrama SVG](imagens/casos-de-uso-koda.svg) · [fonte PlantUML](uml/casos-de-uso.puml) · [requisitos](requisitos.md).

## Casos de uso

| Caso | Requisito | Ator | Operação do sistema |
|---|---|---|---|
| UC01 — Cadastrar cliente | RF01 | Visitante | `POST /api/usuarios`: valida os dados e registra senha com hash BCrypt. |
| UC02 — Autenticar usuário | RF02 | Cliente / Administrador | `POST /api/usuarios/login`: valida as credenciais e retorna JWT com perfil. |
| UC03 — Consultar catálogo e filtrar jogos | RF03 | Visitante / Cliente | React consulta `GET /api/jogos`, pesquisa jogos por texto e aplica filtros de categorias. |
| UC04 — Consultar detalhes de jogo | RF04 | Visitante / Cliente | `GET /api/jogos/{id}`: retorna dados do jogo ativo. |
| UC05 — Criar pedido | RF05 | Cliente | `POST /api/pedidos`: valida os `jogoIds`, registra pedido/itens e total. |
| UC06 — Realizar pagamento simulado | RF06 | Cliente | `POST /api/pedidos/{pedidoId}/pagamento`: confirma o pagamento pela procedure e aciona as triggers. |
| UC07 — Consultar biblioteca | RF07 | Cliente | `GET /api/biblioteca`: lista os títulos adquiridos pelo cliente autenticado. |
| UC08 — Consultar pedidos | RF08 | Cliente | `GET /api/pedidos`: lista pedidos e valores pertencentes ao cliente. |
| UC09 — Verificar acesso ADMIN | RF09 | Administrador | `GET /api/admin/status`: confirma autorização do perfil ADMIN. |
| UC10 — Consultar relatórios SQL | RF10 | Auditor técnico | Consultas e VIEWs de vendas, faturamento e jogos em `sql/08_relatorios.sql`. |
| UC11 — Consultar auditoria de pagamentos | RF11 | Auditor técnico | Consulta os registros produzidos pela trigger na tabela `auditoria_pagamento`. |
| UC12 — Realizar backup e restauração | RF12 | Operador técnico | Executa os procedimentos documentados para PostgreSQL em ambiente de teste. |

## Fluxos relacionados

A criação do pedido (UC05) e o pagamento simulado (UC06) são **duas requisições HTTP separadas**. Na confirmação do pagamento, o PostgreSQL registra a auditoria e libera os jogos adquiridos na biblioteca. O React apresenta o catálogo, enquanto as operações de compra e consulta à biblioteca são disponibilizadas pela API.

Os casos UC10 a UC12 representam atividades técnicas de banco de dados, realizadas por meio de consultas e ferramentas PostgreSQL.

**Referências:** [diagrama de sequência](diagrama-sequencia.md) · [diagrama de atividades](diagrama-atividades.md) · [modelo relacional](modelo-relacional.md) · [matriz avaliativa](matriz-avaliacao.md).
