# Requisitos e escopo efetivamente entregue — KODA

> **Revisão documental em 05/11/2026.** Esta especificação distingue o **escopo inicialmente proposto** da **implementação existente** no repositório. Os requisitos elaborados pela equipe não são uma transcrição literal da rubrica das três disciplinas. Conforme orientação da professora relatada pela equipe, a interface pode ser simples, com foco na implementação do backend. Essa orientação não equivale a uma avaliação ou nota final.

## 1. Modelo de negócio e arquitetura

O **KODA** é um protótipo acadêmico de catálogo e compra **simulada** de jogos digitais. O visitante navega pelo catálogo no React; a API Java/Spring Boot disponibiliza cadastro, autenticação JWT, consultas, pedidos, pagamento simulado e biblioteca do cliente. O PostgreSQL armazena jogos, categorias, usuários, pedidos, itens, pagamentos, biblioteca e auditoria, além de fornecer relatórios, regras de integridade e rotinas de recuperação.

- **Visitante:** consulta o catálogo React, busca e filtra jogos; pode cadastrar conta pela API.
- **Cliente:** autentica-se pela API com JWT, cria pedidos, simula pagamentos e consulta pedidos e biblioteca **pela API**, não pela tela React atual.
- **Administrador:** autentica-se e demonstra autorização por perfil no endpoint `GET /api/admin/status`. Não possui CRUD administrativo de jogos na implementação atual.
- **Operação/auditoria do banco:** executa consultas SQL, relatórios, verificações de privilégios, backup e restore por ferramentas de banco de dados. Não há painel web de relatórios.

A interface React apresenta catálogo, capas locais, preços, descrições, pesquisa textual e filtros de categorias. **Não há carrinho visual, tela de login, tela de pagamento, tela de biblioteca nem painel administrativo React.** Isso não impede o uso e os testes dos respectivos endpoints já implementados.

## 2. Rastreabilidade dos requisitos funcionais originais (RF01–RF12)

Os códigos originais foram **preservados** para manter a ligação com os casos de uso e os diagramas. A coluna de implementação retrata o código publicado; os testes realizados pela equipe estão em [plano de testes](plano-testes.md) e [evidências](evidencias/). O acompanhamento avaliativo permanece exclusivamente na [matriz](matriz-avaliacao.md).

| Código | Necessidade do modelo inicial | Implementação efetiva e limite |
|:--:|---|---|
| **RF01** | Cadastrar clientes | `POST /api/usuarios`: nome, e-mail e senha; validações, e-mail único e hash BCrypt no PostgreSQL. **Sem formulário React.** |
| **RF02** | Autenticar e controlar perfil | `POST /api/usuarios/login` gera JWT; `GET /api/usuarios/me` identifica usuário; `SecurityConfig` protege rotas por CLIENTE/ADMIN. **Não existe endpoint de logout/sessão revogável no servidor**: autenticação é stateless com token. |
| **RF03** | Consultar e pesquisar jogos ativos | `GET /api/jogos` retorna jogos ativos do PostgreSQL; o **React** pesquisa por título/descrição e filtra categorias **localmente** sobre a lista recebida. Não há endpoint específico de pesquisa. |
| **RF04** | Detalhar um jogo | `GET /api/jogos/{id}` retorna jogo ativo ou HTTP 404. A informação de descrição/preço/categorias é exibida nos cards; **não existe página React individual de detalhes**. |
| **RF05** | Selecionar jogos e registrar pedido | `POST /api/pedidos` recebe `jogoIds`, valida itens únicos/ativos, grava pedido e itens e calcula o total. **Não existe carrinho visual** na interface. |
| **RF06** | Pagamento simulado | `POST /api/pedidos/{pedidoId}/pagamento`: valida proprietário/estado, registra pagamento, chama `sp_confirmar_pagamento` e aprova compra fictícia. Pedidos inválidos ou pagamento repetido são **recusados por erro**, não há fluxo de cartão ou escolha de aprovação/recusa por tela. |
| **RF07** | Biblioteca do cliente | Trigger `tg_liberar_biblioteca` vincula os jogos após pedido pago; `GET /api/biblioteca` busca jogos do cliente autenticado. **Não existe tela React da biblioteca**; a persistência foi conferida no PostgreSQL. |
| **RF08** | Histórico do cliente | `GET /api/pedidos` lista pedidos pertencentes ao titular do JWT, com status e valor. **Sem tela React de histórico.** |
| **RF09** | Cadastrar, editar e desativar jogos pelo administrador | **Previsto no escopo inicial, mas NÃO implementado.** O `AdminController` contém apenas `GET /api/admin/status` para testar autorização. Não há endpoints administrativos de criação/edição/desativação e não se afirma que esse CRUD exista. A necessidade de ampliá-lo depende do escopo acadêmico exigido. |
| **RF10** | Relatórios de vendas/faturamento/jogos mais vendidos | **Realizado no PostgreSQL**, com JOINs, três VIEWs e consultas em [`sql/08_relatorios.sql`](../sql/08_relatorios.sql), executáveis no DBeaver/psql. **Não existe endpoint REST ou painel administrativo** para relatórios. |
| **RF11** | Auditoria de pagamentos | `fn_auditar_pagamento`/`tg_auditar_pagamento` registram INSERT e UPDATE de status na tabela `auditoria_pagamento`; consultas e privilégios SQL documentados. |
| **RF12** | Backup e restauração | Política em [backup-restore.md](backup-restore.md), scripts de apoio e teste relatado de restauração no banco separado `koda_restauracao`. É operação técnica no PostgreSQL, **não funcionalidade da interface**. |

**Delimitação do escopo final documentado:** RF01–RF08 têm implementação na API e/ou no React nos limites acima; RF09 permanece registrado como proposta **não implementada**; RF10–RF12 são recursos de Banco de Dados II e de operação, não funcionalidades administrativas web. Nenhuma funcionalidade ausente foi renomeada para parecer concluída.

## 3. Requisitos não funcionais (RNF)

| Código | Categoria | Implementação / conferência |
|:--:|---|---|
| RNF01 | Java/POO | Java 17+, encapsulamento, herança e polimorfismo em `Usuario`, `Cliente`, `Administrador`; testes JUnit documentados. |
| RNF02 | Organização e JavaDoc | Camadas controller/service/repository/model/config; JavaDoc gerado em `backend/docs/javadoc/`. |
| RNF03 | Persistência | PostgreSQL com 9 tabelas, constraints, índices e VIEWs; validações físicas registradas. |
| RNF04 | Integridade | Transações Spring, duas triggers e duas procedures SQL; cenários de teste relatados e evidenciados. |
| RNF05 | Proteção de credenciais | BCrypt, JWT, arquivos locais de configuração fora do Git. Não implica auditoria de segurança nem prontidão para produção. |
| RNF06 | Acesso por perfis | CLIENTE e ADMIN na API; usuários, grupos e GRANTs no PostgreSQL. O ADMIN **não gerencia jogos pela API**. |
| RNF07 | Interface | Catálogo React e mensagens de carregamento/erro; **não há comprovação completa de responsividade/acessibilidade** no plano de testes. |
| RNF08 | Recuperação | Política e procedimentos de backup/restore; restauração de teste registrada, log integral ainda não anexado. |
| RNF09 | Versionamento | Commits e documentação publicados no GitHub. |
| RNF10 | Testes | Testes JUnit, SQL e evidências da API; a execução de todos os fluxos pela interface React **não foi demonstrada**. |
| RNF11 | Entrega acadêmica | Diagramas UML já elaborados; artigo no modelo UNOESC/ABNT e apresentação são etapas da entrega, ainda não comprovadamente finalizadas. |

## 4. Regras de negócio verificáveis

- **RN01:** o e-mail de usuário é único e a senha é persistida como hash BCrypt.
- **RN02:** o catálogo e os pedidos consideram apenas jogos ativos.
- **RN03:** `sp_confirmar_pagamento` exige pedido com itens; a API rejeita pedido vazio.
- **RN04:** total do pagamento e do pedido deve corresponder aos valores dos itens registrados.
- **RN05:** aprovação exige pagamento `PENDENTE` e pedido `ABERTO`; repetição não é permitida.
- **RN06:** aprovação muda pedido para `PAGO`, registra auditoria e libera jogos na biblioteca sem duplicidade por `ON CONFLICT`.
- **RN07:** `sp_cancelar_pedido` permite cancelar apenas pedido `ABERTO`.
- **RN08:** pedidos e biblioteca são consultados por ID de usuário retirado do JWT validado; `/api/admin/status` é restrita ao papel ADMIN. **A antiga previsão “só ADMIN altera o catálogo” não foi implementada porque não há rota de alteração.**

Essas regras são uma descrição do código e das rotinas SQL existentes; a verificação de segurança completa e a aceitação acadêmica são temas distintos.

## 5. Referências e limites dos artefatos

- [Controllers e serviços Java](../backend/src/main/java/br/edu/unoesc/koda/) — implementação da API.
- [Interface React](../frontend%20koda/src/App.tsx) e [capas em `public/`](../frontend%20koda/public/) — catálogo demonstrado.
- [Casos de uso](casos-de-uso.md) e [diagramas UML](uml/) — modelos criados durante o projeto; **alguns representam fluxos conceituais ou inicialmente planejados**, devidamente identificados na documentação.
- [Modelo relacional](modelo-relacional.md), [dicionário](dicionario-de-dados.md), [relatórios](relatorios.md), [triggers](../sql/05_triggers.sql), [procedures](../sql/06_procedures.sql).
- [Plano de testes](plano-testes.md) e [matriz única de avaliação](matriz-avaliacao.md).

**Critérios oficiais dos professores ≠ lista de funcionalidades inicialmente proposta.** A professora de Programação II, segundo a equipe, aceitou uma interface simples e prioriza o backend. Isso **não é prova de que cada requisito RF01–RF12 originalmente proposto foi implementado**, nem substitui eventual orientação específica sobre RF09/RF10.
