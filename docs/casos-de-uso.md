# Casos de uso — KODA

**Artefato de Engenharia de Software I criado na fase de modelagem.** O diagrama SVG e sua fonte PlantUML preservam a proposta original (UC01–UC10); **não devem ser interpretados como prova de implementação de todas as telas e funcionalidades**. Esta revisão de 05/11/2026 explica a correspondência com o backend e com os scripts efetivamente existentes.

![Diagrama de casos de uso do KODA — modelo conceitual original](imagens/casos-de-uso-koda.svg)

**Fontes:** [SVG](imagens/casos-de-uso-koda.svg) · [PlantUML](uml/casos-de-uso.puml) · [requisitos revisados](requisitos.md) · [código Java](../backend/src/main/java/br/edu/unoesc/koda/controller/).

| Caso do desenho | Origem | Parte realmente implementada | Limite do modelo original |
|---|---|---|---|
| UC01 — Criar conta | RF01 | `POST /api/usuarios` cadastra cliente, valida e grava hash BCrypt | Não há formulário React de cadastro |
| UC02 — Login/logout | RF02 | `POST /api/usuarios/login` gera JWT; `GET /api/usuarios/me` identifica cliente/ADMIN | **“Encerrar sessão” no desenho é conceitual**; não existe logout/revogação de sessão no servidor |
| UC03 — Navegar catálogo | RF03/RF04 | React lista, busca e filtra jogos; API `GET /api/jogos` e `GET /api/jogos/{id}` | Não há página React separada de detalhes |
| UC04 — Comprar jogo | RF05/RF06 | API cria pedido e processa pagamento simulado; PostgreSQL valida e atualiza os estados | O fluxo visual de carrinho/compra do desenho é **planejado**, não implementado em React |
| UC05 — Biblioteca | RF07 | API `GET /api/biblioteca` e trigger de liberação dos jogos | Sem tela React; persistência comprovada em SQL |
| UC06 — Histórico | RF08 | API `GET /api/pedidos` lista pedidos do cliente | Não há página React de histórico |
| UC07 — Gerenciar catálogo | RF09 | `GET /api/admin/status` testa apenas a autorização do perfil ADMIN | **Cadastro, edição e desativação de jogos não implementados** |
| UC08 — Emitir relatórios | RF10 | `sql/08_relatorios.sql` e 3 VIEWs do PostgreSQL | **Não há rota REST nem painel administrativo** para execução dos relatórios |
| UC09 — Auditoria | RF11 | Trigger e tabela `auditoria_pagamento`; consultas e permissões SQL | É trabalho técnico do banco, não tela web |
| UC10 — Backup/restore | RF12 | Scripts/política de recuperação e restauração de teste documentada | É trabalho técnico do banco, não tela web |

O caso **“Simular pagamento”** está incorporado ao UC04 no desenho; no backend é realizado por `POST /api/pedidos/{pedidoId}/pagamento`. Os cinco tipos de atores continuam úteis para descrever o domínio, mas suas interações reais se dividem entre **React, API Java e ferramentas PostgreSQL**.

**Sobre o desenho original:** o SVG e o PlantUML foram preservados como evidência histórica da etapa de modelagem, sem apagar UC07, UC08 ou logout. A distinção entre requisitos previstos e funções existentes está nesta tabela e em [requisitos.md](requisitos.md). A avaliação final do diagrama cabe ao professor; nada aqui afirma que o sistema contém as funcionalidades ausentes.
