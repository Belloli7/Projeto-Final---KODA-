# Matriz de Avaliação — Trabalho Final Integrado KODA

**Fonte:** Enunciado UNOESC, semestre **2026/02**, disciplinas **Programação II, Engenharia de Software I e Banco de Dados II**.  
**Painel único de acompanhamento do projeto:** esta matriz é o único lugar para consultar o **progresso dos critérios das três disciplinas**. Contém os **24 critérios não orais** (Programação II: 9; Engenharia de Software I: 7; Banco de Dados II: 8), os links das implementações, testes e documentações existentes e o checklist final. O [README principal](../README.md) serve como entrada e documentação do projeto; [docs/planejamento.md](planejamento.md) detalha o método e o plano de atividades, e [docs/evidencias/](evidencias/) guarda os prints. **Não criar pastas por critério nem manter outras tabelas de progresso por disciplina.**

**Evidências visuais:** [oito capturas da interface](evidencias/koda-interface-2026-11-11/README.md) mostram catálogo, carrinho, pedidos, pagamentos demonstrativos, biblioteca e painel ADMIN. Elas não substituem testes de API, Java ou PostgreSQL.

**Critérios e evidências:** a matriz relaciona requisitos, frontend, backend, banco e UML. A suíte Maven documentada tem **24 testes aprovados, sem falhas nem erros**. Os critérios marcados como concluídos representam acompanhamento interno, não notas docentes.

## Gestão ADMIN de jogos (RF14)

O endpoint `PUT /api/admin/jogos/{id}`, o editor React, os quatro testes JUnit e a [migração SQL 16](../sql/16_edicao_jogos.sql) oferecem edição de título, descrição, preço, imagem e categoria. A operação preserva as 48 colunas e os preços históricos de `item_pedido`.

**Verificações documentadas:** a migração 16 retornou **seis privilégios `true`**. O salvamento de uma edição de preço foi informado como bem-sucedido, sem comprovar todos os demais campos ou persistência após recarregamento. Os quatro testes JUnit adicionados passaram na suíte Maven de **24 testes, 0 falhas, 0 erros, 0 ignorados, `BUILD SUCCESS`**. O JavaDoc foi gerado com sucesso e publicado no commit `f851e97`. Consulte o [plano de testes](plano-testes.md) para limitações.

## Validação integrada da implementação

Os requisitos **RF01–RF14, RNF01–RNF11 e RN01–RN13** estão mapeados para React, Spring Boot, PostgreSQL e cinco diagramas UML. Sequência e atividades representam especificamente compra e pagamento. O [plano de testes](plano-testes.md) documenta login ADMIN/CLIENTE, pagamento simulado, auditoria, biblioteca e permissões SQL.

**Situação da entrega:** o modelo atual contém **48 colunas**, incluindo `usuario.apelido`, conferidas no banco local. Os nove testes físicos detalhados são do esquema anterior de 47 colunas e não equivalem à sua reexecução. A entrega do artigo exige confirmação UNOESC/ABNT e publicação no README segundo os professores; permanecem apresentações e avaliação docente.

## Programação II — 9 critérios acompanhados (sem apresentação oral)

**Programação II:** os sete critérios técnicos acompanhados estão registrados como concluídos internamente, sujeitos à avaliação docente. RF09 corresponde à verificação ADMIN, RF10 a relatórios SQL e RF14 à gestão de jogos. As evidências e limitações estão nos documentos vinculados.

| Nº | Peso | Critério oficial | Implementação e evidência no GitHub | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Implementação do projeto proposto | [Backend Java](../backend/), [frontend React](../frontend%20koda/), catálogo, conta, carrinho, pedidos, boleto/PIX demonstrativos, pagamento fictício, histórico e biblioteca; [requisitos](requisitos.md) e [galeria](evidencias/koda-interface-2026-11-11/README.md). Os resultados de execução ficam no [plano de testes](plano-testes.md). | ✅ Implementação documentada; avaliação docente pendente |
| 2 | 1,0 | Encapsulamento, herança e polimorfismo | [Usuario, Cliente e Administrador](../backend/src/main/java/br/edu/unoesc/koda/model/) + [UsuarioPooTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioPooTest.java) e [UsuarioTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioTest.java); execução local registrada com 5 testes JUnit aprovados, 0 falhas e 0 erros | ✅ Concluído |
| 3 | 1,0 | Documentação do código com **JavaDoc** | [JavaDoc gerado e versionado](../backend/docs/javadoc/index.html); geração registrada no Eclipse | ✅ Concluído |
| 4 | 1,0 | Clareza, legibilidade, organização e convenções Java | [Revisão estática](programacao-ii-criterios-4-e-6.md): pacotes model, repository, service, controller e config; uso de construtores, nomenclatura e SQL parametrizado | ✅ Revisão concluída |
| 5 | 1,0 | Persistência dos dados | [Spring JDBC e repositórios](../backend/src/main/java/br/edu/unoesc/koda/repository/), [SQL](../sql/), [testes BDII](evidencias/BDII/README.md) e [capturas de pedido/biblioteca](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) demonstram leitura e escrita no PostgreSQL | ✅ Concluído no acompanhamento |
| 6 | 1,0 | Acréscimo de outros recursos/funcionalidades | [JWT, CLIENTE/ADMIN, BCrypt, pagamento simulado e biblioteca](programacao-ii-criterios-4-e-6.md) · [10 capturas PNG publicadas](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) | ✅ Concluído e evidenciado |
| 7 | 1,0 | Versionamento do código utilizando GitHub | [Histórico de commits da main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) | ✅ Concluído no acompanhamento da equipe |
| 9 | 1,0 | Autoavaliação (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão do grupo | — Temporariamente desconsiderado |
| 10 | 1,0 | Média da avaliação dos colegas (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão do grupo | — Temporariamente desconsiderado |

**Critério 8 — apresentação oral (1,0; individual):** exigência oficial ainda pendente, acompanhada separadamente dos nove itens acima. Os critérios 9 e 10 permanecem no enunciado original; apenas foram retirados do checklist operacional temporariamente. A conclusão técnica dos critérios 2–7 não elimina a necessidade de apresentação e integração do projeto.

**Integração documentada:** cancelamento de pedidos abertos, gestão ADMIN, PIX demonstrativo, JavaDoc e procedimentos SQL fazem parte do projeto. Os cinco diagramas UML representam seus fluxos; logs adicionais podem complementar cenários negativos.

## Engenharia de Software I — 7 de 7 critérios concluídos no acompanhamento

**Engenharia de Software I:** cinco diagramas UML, [planejamento](planejamento.md), [Kanban](kanban.md) e [GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1) estão disponíveis. Os sete critérios acompanhados constam como concluídos internamente, sujeitos à apresentação e à avaliação docente.

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Modelos de casos de uso conforme requisitos | [UC01–UC14](casos-de-uso.md), [PlantUML](uml/casos-de-uso.puml), [SVG](imagens/casos-de-uso-koda.svg) e rastreabilidade dos requisitos | ✅ Diagrama documentado; avaliação docente pendente |
| 2 | 1,0 | Diagramas de sequência | [SVG](imagens/koda-diagrama-de-sequencia.svg), [PlantUML](uml/sequencia.puml) e [documentação](diagrama-sequencia.md) do fluxo real de criação de pedido e posterior pagamento via API, com alternativas de sucesso/falha | ✅ SVG e PlantUML atualizados conforme controllers e serviços |
| 3 | 1,0 | Diagramas de atividades | [SVG](imagens/koda-diagrama-de-atividades.svg), [PlantUML](uml/atividades.puml) e [descrição](diagrama-atividades.md): fluxo da API em duas requisições, com raias e caminhos de sucesso/erro | ✅ SVG e PlantUML atualizados conforme backend |
| 4 | 1,0 | Diagramas de estado | [SVG atualizado](imagens/koda-diagrama-de-estados.svg), [PlantUML atualizado](uml/estados.puml), [documentação](diagrama-estados.md) e vínculo com procedures e regras RN03–RN07; `ABERTO` já contém itens registrados | ✅ Diagrama revisto conforme código; avaliação docente pendente |
| 5 | 1,0 | Diagrama de classes | [SVG atualizado](imagens/koda-diagrama-de-classes.svg), [PlantUML atualizado](uml/classes.puml) e [documentação revisada](diagrama-classes.md): modelo Java real, operações ADMIN de jogos, cancelamento de pedidos, pagamento fictício e Biblioteca por serviço/repositório | ✅ Diagrama atualizado conforme o código |
| 6 | 1,5 | **Metodologia de planejamento de atividades** | [Kanban visual no GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1), [Kanban documentado](kanban.md), [divisão de responsabilidades](planejamento.md) e [commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/). Organização das atividades por WhatsApp; 5 cartões concluídos e 3 tarefas futuras a acompanhar | ✅ Kanban visual e metodologia documentados; avaliação docente pendente |
| 7 | 1,0 | Versionamento Git e GitHub | [Histórico de commits da branch main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/), com arquivos de código e documentação versionados | ✅ Versionamento comprovado no repositório; sem atribuir participação individual |

**Apresentação oral:** o enunciado também prevê 1,0 ponto individual para Engenharia de Software I. Preparação e roteiro constam em [planejamento](planejamento.md); a apresentação ainda deve ser realizada. Os oito itens de ESI listados no enunciado somam 8,5 pontos; confirmar com a professora como se compõe a nota total. Este item permanece fora dos 24 critérios técnicos/documentais contados nesta matriz.
## Banco de Dados II — 8 critérios acompanhados

**Estrutura do banco:** `usuario.apelido` é opcional, incluído pela [migração SQL 11](../sql/11_apelido_usuario.sql), elevando o esquema de **47 para 48 colunas**. A contagem atual foi conferida; os nove testes detalhados permanecem referentes à estrutura anterior.

**Banco de Dados II:** os oito critérios técnicos constam como concluídos internamente, com evidências no [plano de testes](plano-testes.md), scripts e [dez capturas](evidencias/BDII/README.md). O log integral do restore e a avaliação docente permanecem pendentes.

| Nº | Peso | Critério oficial | Evidências já disponíveis | Status |
|:--:|:--:|---|---|---|
| 1 | 1,0 | Modelo lógico relacional desenhado e **normalizado** | [Modelo de 9 tabelas](modelo-relacional.md), [dicionário](dicionario-de-dados.md), justificativa 1FN/2FN/3FN e [9 testes detalhados](../sql/10_validar_modelo.sql) concluídos no DBeaver sem divergências; 9 tabelas, **48 colunas atuais conferidas localmente** (os nove testes detalhados publicados são históricos, de quando havia 47), 9 PK, 9 FK, 7 UNIQUE e 10 CHECK | ✅ Validado no cenário local |
| 2 | 1,0 | SQLs de relatórios usando **junções e views** | [JOINs/relatórios](../sql/08_relatorios.sql) e [3 views](../sql/04_views.sql); vendas/faturamento conferidos após compra paga e cancelada | ✅ Implementado e testado |
| 3 | 1,0 | Scripts de banco/tabelas, **índices, views, constraints** | [Criação do banco](../sql/00_criar_banco.sql), [9 tabelas](../sql/01_tabelas.sql), [índices](../sql/02_indices.sql), [3 views](../sql/04_views.sql); FK/UNIQUE/CHECK testadas com erros esperados | ✅ Implementado e testado no cenário local |
| 4 | 1,0 | Políticas de acesso: **usuários, grupos e privilégios** | [3 grupos e 3 usuários](../sql/07_permissoes.sql), [políticas](politicas-de-acesso.md); logins reais no `psql` com operações de leitura permitidas/negadas; compra simulada posterior pela API conectada como `koda_api`, com INSERT de pedidos/pagamentos e UPDATE restrito a `pedido.valor_total`, sem UPDATE direto dos estados; `koda_auditor` com SELECT de auditoria e VIEW permitido, mas SELECT de pedido e UPDATE de pagamento negados. Ver [escopos dos testes](plano-testes.md#testes-autenticados-de-acesso) | ✅ Verificações de acesso e integração documentadas |
| 5 | 1,0 | **2+ triggers** para integridade ou auditoria | [Auditoria de pagamento e liberação de biblioteca](../sql/05_triggers.sql); eventos INSERT/UPDATE e biblioteca conferidos nos cenários | ✅ Implementado e testado |
| 6 | 1,0 | **2 stored procedures** para regras do sistema | [Confirmar pagamento e cancelar pedido](../sql/06_procedures.sql); sucesso e erros esperados para IDs inexistentes, confirmação repetida e cancelamento de pago | ✅ Implementado e testado |
| 7 | 1,0 | Políticas e configuração de **backup e restore** | [Política e instruções](backup-restore.md); backup Custom e restauração confirmados no banco separado `koda_restauracao` com dados, 3 views, 2 triggers e 2 procedures | ✅ Backup e restore testados; [prints BD08–BD10](evidencias/BDII/README.md) publicados; conferir log integral |
| 8 | 1,0 | Escrita, formatação e organização do **README GitHub** | [README](../README.md) atualizado com situação de BDII, links de reprodução, [modelo](modelo-relacional.md), [plano de testes](plano-testes.md) e [políticas](politicas-de-acesso.md) | ✅ Documentação de BDII atualizada; [dez capturas](evidencias/BDII/README.md) anexadas; log integral pendente |
**Conferências para entrega:** preservar as [dez capturas de BDII](evidencias/BDII/README.md), complementar evidências se solicitado, consultar o log integral da restauração quando disponível e conferir a adequação do [artigo já redigido](artigo/ARTIGO-KODA.md) ao modelo UNOESC/ABNT e às exigências de publicação. Os resultados apresentados correspondem a testes locais documentados, não a nova execução nesta revisão.

## Artigo e entrega no README — exigências transversais

O enunciado também determina artigo no **modelo UNOESC**, conforme **padrões metodológicos ABNT**, disponibilizando a entrega no README e incluindo:

| Item obrigatório | Arquivo associado | O que falta |
|---|---|---|
| Telas do sistema | [Frontend KODA](../frontend%20koda/), [requisitos](requisitos.md) e [galeria de interface](evidencias/koda-interface-2026-11-11/README.md) | Catálogo, contas, carrinho, pagamentos fictícios, pedidos, biblioteca e ADMIN; resultados de API e banco no [plano de testes](plano-testes.md) |
| Scripts de criação do banco | [SQL](../sql/) | Testes locais realizados; consolidar registros/prints para a entrega |
| Diagrama do modelo relacional | [Modelo](modelo-relacional.md) | Conferência estática e 9 testes físicos detalhados concluídos; apreciação docente pendente |
| Diagramas UML | [UML](uml/) | Revisar equivalência com requisitos e código |
| Scripts SELECT dos relatórios | [Consultas](../sql/08_relatorios.sql) | Valores testados no cenário simulado; anexar evidências |
| Dicionário de dados | [Dicionário](dicionario-de-dados.md) | 48 colunas documentadas e conferidas no banco local após a extensão de apelido; os nove testes detalhados de 47 colunas permanecem como histórico |
| Descrição do modelo de negócio | [Requisitos](requisitos.md) | Revisar com equipe |
| Conclusões do projeto | [Artigo KODA — conclusão](artigo/ARTIGO-KODA.md#10-conclusão) | Conclusão já redigida; conferir adequação ao modelo UNOESC/ABNT e orientações de entrega |

**Pendente:** aplicar o modelo de artigo oficial da trilha UNOESC e confirmar sua conformidade ABNT.  
**Observação:** pesos originais dos critérios acompanhados, sem redistribuição. O critério de apresentação oral foi omitido deste acompanhamento por decisão do grupo; as exigências oficiais permanecem conforme o enunciado e devem ser confirmadas com os professores.

## Checklist final de validação

**Legenda:** [x] = entregue, implementado ou demonstrado conforme o escopo e as evidências registrados; [ ] = pendente de conclusão ou conferência. Não corresponde à atribuição de nota pelos docentes.

### Programação II — 7 de 7 critérios técnicos concluídos

- [x] **Critério 2 — POO:** encapsulamento, herança e polimorfismo nas classes de usuário, com testes JUnit documentados.
- [x] **Critério 3 — JavaDoc:** documentação das classes Java gerada, revisada e publicada em [backend/docs/javadoc](../backend/docs/javadoc/index.html).
- [x] **Critério 4 — Legibilidade:** organização em camadas e convenções revisadas; melhorias futuras não bloqueantes registradas.
- [x] **Critério 5 — Persistência:** repositórios Spring JDBC e PostgreSQL; escrita e leitura demonstradas nos testes e prints publicados.
- [x] **Critério 6 — Funcionalidades extras:** JWT, CLIENTE/ADMIN, BCrypt, pagamento e biblioteca documentados com [10 evidências PNG](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) publicadas.
- [x] **Critério 7 — Versionamento:** código e documentação versionados no GitHub; histórico de commits acessível.
- [x] **Integração do catálogo:** jogos do PostgreSQL exibidos no React pela API Java; [captura do catálogo](evidencias/KODA-integracao-react-postgresql.webp) e [galeria](evidencias/koda-interface-2026-11-11/README.md).
- [x] **Critério 1 — Implementação do projeto proposto:** projeto que desenvolvemos e entregamos, com backend Java, PostgreSQL e catálogo React integrado. A avaliação da professora determinará a nota, não a conclusão da implementação. [Requisitos entregues](requisitos.md).
- [ ] **Critério 8 — Apresentação oral individual:** preparar e realizar quando solicitado pela professora.

**Critérios 9 e 10 de Programação II:** obrigações individuais continuam sujeitas ao enunciado oficial. O [plano de testes](plano-testes.md) registra os resultados Maven e suas limitações.

### Banco de Dados II — oito critérios técnicos concluídos

- [x] Modelo lógico normalizado, dicionário de dados e nove verificações físicas documentadas.
- [x] Scripts de criação, índices, restrições, consultas com JOINs e três VIEWs conferidos.
- [x] Duas triggers, duas stored procedures e verificações das regras do banco demonstradas.
- [x] Usuários, grupos, GRANTs e testes reais de acesso permitido/negado via psql.
- [x] Backup e restore testados em base separada, com conferência dos objetos restaurados.
- [x] README de BDII organizado e [dez prints publicados](evidencias/BDII/README.md).

**BDII:** 8/8 critérios técnicos concluídos no acompanhamento interno; a apresentação oral individual e a avaliação do professor são etapas distintas. O log integral da restauração pode ser conferido como documentação complementar, sem reabrir os oito critérios.

### Engenharia de Software I e entrega integrada

- [x] Cinco tipos de diagramas UML produzidos e publicados com documentação: casos de uso, sequência, atividades, estados e classes.
- [x] Atualizar o diagrama de classes em SVG e PlantUML para representar as classes Java de compra existentes e o acesso à biblioteca.
- [x] Atualizar os diagramas de casos de uso, sequência e atividades (SVG e PlantUML) para representar as funcionalidades reais e as duas requisições separadas de criação do pedido e pagamento na API. A aceitação dos diagramas continua sujeita à avaliação.
- [x] Registrar no planejamento a evolução do projeto por entregas verificáveis no histórico de commits.
- [x] Documentar a divisão nominal das responsabilidades e próximas tarefas de Gabriel, Alex, Guilherme e Pedro.
- [x] Documentar a organização por WhatsApp, [Kanban](kanban.md), [GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1) e evidências de entregas, sem apresentar conversas privadas ou movimentações não registradas como provas.
- [x] Documentar a interface React e sua integração com o backend: catálogo, cadastro/login, perfil, carrinho, pedidos, boleto demonstrativo, pagamento fictício e biblioteca. A [galeria atual](evidencias/koda-interface-2026-11-11/README.md) reúne imagens das funcionalidades; a captura inicial do catálogo, isoladamente, não comprova os demais fluxos.
- [ ] Preparar o artigo no modelo UNOESC/ABNT, com telas, scripts, diagramas, dicionário de dados, modelo de negócio e conclusões.
- [ ] Realizar as apresentações orais exigidas no enunciado, conforme orientação dos professores.

**Limites do checklist:** as marcações se apoiam em documentos e evidências publicados, não em testes executados nesta conferência. O acompanhamento interno registra os critérios técnicos, enquanto as notas, apresentações e obrigações individuais dependem de avaliação. O artigo está redigido, mas o formato UNOESC/ABNT e a publicação integral no README aguardam confirmação dos professores.
