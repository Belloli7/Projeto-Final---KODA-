# 🎯 Matriz de Avaliação — Trabalho Final Integrado KODA

**Fonte:** Enunciado UNOESC, semestre **2026/02**, disciplinas **Programação II, Engenharia de Software I e Banco de Dados II**.  
**Propósito:** acompanhar os **24 critérios sem apresentação oral** das três disciplinas (Programação II: 9; Engenharia de Software I: 7; Banco de Dados II: 8), com seus pesos originais, evidências e situações. **Este recorte não substitui o enunciado oficial da UNOESC**.

**Legenda:** 🧱 = arquivos/bases já criados, mas sem validação integral; ⏳ = tarefa a concluir. **Nenhuma nota está sendo afirmada.**

## Programação II — 9 critérios acompanhados (sem apresentação oral)

**Conferência de 28/10/2026:** 6 dos 7 critérios técnicos (1–7) estão concluídos no acompanhamento interno da equipe. O critério 1 segue parcialmente atendido, pois a integração do frontend não foi finalizada e está fora desta revisão. A classificação não representa nota da professora.

| Nº | Peso | Critério oficial | Implementação e evidência no GitHub | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Implementação do projeto proposto | [Backend Java](../backend/) desenvolvido; [frontend](../frontend/) ainda precisa ser integrado aos fluxos do sistema | 🟡 Parcial: integração do frontend pendente |
| 2 | 1,0 | Encapsulamento, herança e polimorfismo | [Usuario, Cliente e Administrador](../backend/src/main/java/br/edu/unoesc/koda/model/) + [UsuarioPooTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioPooTest.java) e [UsuarioTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioTest.java); execução local registrada com 5 testes JUnit aprovados, 0 falhas e 0 erros | ✅ Concluído |
| 3 | 1,0 | Documentação do código com **JavaDoc** | [JavaDoc gerado e versionado](../backend/docs/javadoc/index.html); geração registrada no Eclipse | ✅ Concluído |
| 4 | 1,0 | Clareza, legibilidade, organização e convenções Java | [Revisão estática](programacao-ii-criterios-4-e-6.md): pacotes model, repository, service, controller e config; uso de construtores, nomenclatura e SQL parametrizado | ✅ Revisão concluída |
| 5 | 1,0 | Persistência dos dados | [Spring JDBC e repositórios](../backend/src/main/java/br/edu/unoesc/koda/repository/), [SQL](../sql/), [testes BDII](evidencias/BDII/README.md) e [capturas de pedido/biblioteca](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) demonstram leitura e escrita no PostgreSQL | ✅ Concluído no acompanhamento |
| 6 | 1,0 | Acréscimo de outros recursos/funcionalidades | [JWT, CLIENTE/ADMIN, BCrypt, pagamento simulado e biblioteca](programacao-ii-criterios-4-e-6.md) · [10 capturas PNG publicadas](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) | ✅ Concluído e evidenciado |
| 7 | 1,0 | Versionamento do código utilizando GitHub | [Histórico de commits da main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) | ✅ Concluído no acompanhamento da equipe |
| 9 | 1,0 | Autoavaliação (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão da equipe | — Temporariamente desconsiderado |
| 10 | 1,0 | Média da avaliação dos colegas (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão da equipe | — Temporariamente desconsiderado |

**Critério 8 — apresentação oral (1,0; individual):** exigência oficial ainda pendente, acompanhada separadamente dos nove itens acima. Os critérios 9 e 10 permanecem no enunciado original; apenas foram retirados do checklist operacional temporariamente. A conclusão técnica dos critérios 2–7 não elimina a necessidade de apresentação e integração do projeto.

## Engenharia de Software I — 7 critérios acompanhados

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Modelos de casos de uso conforme requisitos | [Casos de uso UC01–UC10](casos-de-uso.md), [fonte PlantUML](uml/casos-de-uso.puml), [diagrama SVG](imagens/casos-de-uso-koda.svg), rastreabilidade RF01–RF12 e cinco atores; artefato produzido e conferido pela equipe | ✅ Diagrama e documentação concluídos; avaliação docente pendente |
| 2 | 1,0 | Diagramas de sequência | [SVG](imagens/koda-diagrama-de-sequencia.svg), [PlantUML](uml/sequencia.puml) e [documentação](diagrama-sequencia.md) do fluxo planejado de compra simulada, com blocos alt para sucesso e falha | ✅ Diagrama produzido e conferido; integração Java pendente |
| 3 | 1,0 | Diagramas de atividades | [SVG exportado](imagens/koda-diagrama-de-atividades.svg), [código PlantUML](uml/atividades.puml) e [descrição](diagrama-atividades.md): fluxo de compra com raias Cliente/Sistema KODA/PostgreSQL e caminhos de sucesso/erro | ✅ Modelo concluído e conferido; integração Java planejada |
| 4 | 1,0 | Diagramas de estado | [SVG do ciclo de vida do pedido](imagens/koda-diagrama-de-estados.svg), [PlantUML](uml/estados.puml), [documentação](diagrama-estados.md) e vínculo com procedures e regras RN03–RN07 | ✅ Diagrama produzido e conferido; avaliação docente pendente |
| 5 | 1,0 | Diagrama de classes | [SVG](imagens/koda-diagrama-de-classes.svg), [PlantUML](uml/classes.puml) e [documentação](diagrama-classes.md); classes reais conferidas no Java e classes de compra explicitamente marcadas como planejadas | ✅ Artefato produzido e revisado; avaliação docente pendente |
| 6 | 1,5 | **Metodologia de planejamento de atividades** | [Planejamento](planejamento.md) e quadro de tarefas com responsáveis | 🧱 |
| 7 | 1,0 | Versionamento Git e GitHub | Commits/branches/PRs da equipe | 🧱 |

**Apresentação oral:** o enunciado também prevê 1,0 ponto individual para Engenharia de Software I. Preparação e roteiro constam em [planejamento](planejamento.md); a apresentação ainda deve ser realizada. Os oito itens de ESI listados no enunciado somam 8,5 pontos; confirmar com a professora como se compõe a nota total. Este item permanece fora dos 24 critérios técnicos/documentais contados nesta matriz.
## Banco de Dados II — 8 critérios acompanhados

**Progresso atualizado em 20/10/2026:** **8/8 critérios de BDII acompanhados concluídos (100%)**, sem apresentação oral no acompanhamento. Dez capturas já foram publicadas em [evidências BDII](evidencias/BDII/README.md); o log integral da restauração e a avaliação docente permanecem pendentes. Isto **não garante nota**.

**Legenda específica de BDII:** ✅ = requisito implementado e cenário relevante testado pela equipe; 🟡 = existe implementação/documentação, mas ainda falta validação ou acabamento; ⏳ = não realizado.

| Nº | Peso | Critério oficial | Evidências já disponíveis | Status |
|:--:|:--:|---|---|---|
| 1 | 1,0 | Modelo lógico relacional desenhado e **normalizado** | [Modelo de 9 tabelas](modelo-relacional.md), [dicionário](dicionario-de-dados.md), justificativa 1FN/2FN/3FN e [9 testes detalhados](../sql/10_validar_modelo.sql) concluídos no DBeaver sem divergências; 9 tabelas, 47 colunas, 9 PK, 9 FK, 7 UNIQUE, 10 CHECK | ✅ Validado no cenário local |
| 2 | 1,0 | SQLs de relatórios usando **junções e views** | [JOINs/relatórios](../sql/08_relatorios.sql) e [3 views](../sql/04_views.sql); vendas/faturamento conferidos após compra paga e cancelada | ✅ Implementado e testado |
| 3 | 1,0 | Scripts de banco/tabelas, **índices, views, constraints** | [Criação do banco](../sql/00_criar_banco.sql), [9 tabelas](../sql/01_tabelas.sql), [índices](../sql/02_indices.sql), [3 views](../sql/04_views.sql); FK/UNIQUE/CHECK testadas com erros esperados | ✅ Implementado e testado no cenário local |
| 4 | 1,0 | Políticas de acesso: **usuários, grupos e privilégios** | [3 grupos e 3 usuários](../sql/07_permissoes.sql), [políticas](politicas-de-acesso.md); logins reais via psql; `koda_leitor` SELECT jogo permitido/pedido negado; `koda_api` SELECT pedido permitido/UPDATE negado; `koda_auditor` SELECT auditoria e VIEW permitido/SELECT pedido e UPDATE pagamento negados | ✅ Testes autenticados concluídos |
| 5 | 1,0 | **2+ triggers** para integridade ou auditoria | [Auditoria de pagamento e liberação de biblioteca](../sql/05_triggers.sql); eventos INSERT/UPDATE e biblioteca conferidos nos cenários | ✅ Implementado e testado |
| 6 | 1,0 | **2 stored procedures** para regras do sistema | [Confirmar pagamento e cancelar pedido](../sql/06_procedures.sql); sucesso e erros esperados para IDs inexistentes, confirmação repetida e cancelamento de pago | ✅ Implementado e testado |
| 7 | 1,0 | Políticas e configuração de **backup e restore** | [Política e instruções](backup-restore.md); backup Custom e restauração confirmados no banco separado `koda_restauracao` com dados, 3 views, 2 triggers e 2 procedures | ✅ Backup e restore testados; [prints BD08–BD10](evidencias/BDII/README.md) publicados; conferir log integral |
| 8 | 1,0 | Escrita, formatação e organização do **README GitHub** | [README](../README.md) atualizado com situação de BDII, links de reprodução, [modelo](modelo-relacional.md), [plano de testes](plano-testes.md) e [políticas](politicas-de-acesso.md) | ✅ Documentação de BDII atualizada; [dez capturas](evidencias/BDII/README.md) anexadas; log integral pendente |
**Próximos passos para entrega:** (1) manter [os dez prints já publicados](evidencias/BDII/README.md) e acrescentar outras evidências solicitadas, sem credenciais; (2) conferir o log completo da restauração, caso recuperável; (3) preparar artigo no modelo UNOESC/ABNT e integrar demais artefatos; (4) verificar os demais requisitos formais da entrega conforme o enunciado. **Os testes locais foram informados pela equipe, não executados pelo assistente.**

## Artigo e entrega no README — exigências transversais

O enunciado também determina artigo no **modelo UNOESC**, conforme **padrões metodológicos ABNT**, disponibilizando a entrega no README e incluindo:

| Item obrigatório | Arquivo associado | O que falta |
|---|---|---|
| Telas do sistema | [Frontend](../frontend/), [capturas](imagens/) | Capturar telas reais da versão funcionando |
| Scripts de criação do banco | [SQL](../sql/) | Testes locais realizados; consolidar registros/prints para a entrega |
| Diagrama do modelo relacional | [Modelo](modelo-relacional.md) | Conferência estática e 9 testes físicos detalhados concluídos; apreciação docente pendente |
| Diagramas UML | [UML](uml/) | Revisar equivalência com requisitos e código |
| Scripts SELECT dos relatórios | [Consultas](../sql/08_relatorios.sql) | Valores testados no cenário simulado; anexar evidências |
| Dicionário de dados | [Dicionário](dicionario-de-dados.md) | 47 colunas, tipos e nulidade documentados; revisão final com professor |
| Descrição do modelo de negócio | [Requisitos](requisitos.md) | Revisar com equipe |
| Conclusões do projeto | [Roteiro de artigo](artigo/roteiro-artigo.md) | Redigir após implementação e resultados |

**Pendente:** aplicar o modelo de artigo oficial da trilha UNOESC e confirmar sua conformidade ABNT.  
**Observação:** pesos originais dos critérios acompanhados, sem redistribuição. O critério de apresentação oral foi omitido deste acompanhamento por solicitação da equipe; as exigências oficiais permanecem conforme o enunciado e devem ser confirmadas com os professores.

## Checklist final de validação — atualizado em 28/10/2026

**Legenda:** [x] = entregue, implementado ou demonstrado conforme o escopo e as evidências registrados; [ ] = pendente de conclusão ou conferência. Não corresponde à atribuição de nota pelos docentes.

### Programação II — sem considerar o frontend na revisão técnica

- [x] **Critério 2 — POO:** encapsulamento, herança e polimorfismo nas classes de usuário, com 5 testes JUnit aprovados no registro local de 27/10/2026.
- [x] **Critério 3 — JavaDoc:** documentação das classes Java gerada, revisada e publicada em [backend/docs/javadoc](../backend/docs/javadoc/index.html).
- [x] **Critério 4 — Legibilidade:** organização em camadas e convenções revisadas; melhorias futuras não bloqueantes registradas.
- [x] **Critério 5 — Persistência:** repositórios Spring JDBC e PostgreSQL; escrita e leitura demonstradas nos testes e prints publicados.
- [x] **Critério 6 — Funcionalidades extras:** JWT, CLIENTE/ADMIN, BCrypt, pagamento e biblioteca documentados com [10 evidências PNG](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) publicadas.
- [x] **Critério 7 — Versionamento:** código e documentação versionados no GitHub; histórico de commits acessível.
- [ ] **Critério 1 — Implementação completa do projeto:** concluir a integração do frontend aos fluxos já existentes no backend.
- [ ] **Critério 8 — Apresentação oral individual:** preparar e realizar quando solicitado pela professora.

**Critérios 9 e 10 de Programação II:** temporariamente desconsiderados neste checklist, a pedido da equipe; seguem como obrigações individuais do enunciado oficial. **Não houve uma nova execução de testes nesta revisão documental**; os resultados acima se baseiam nos arquivos publicados e nas capturas de execuções locais anteriores.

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
- [ ] Conferir a consistência final entre UML, requisitos e a integração real do sistema antes da entrega.
- [ ] Concluir/verificar o registro do planejamento de atividades e o versionamento exigido especificamente para Engenharia de Software I.
- [ ] Finalizar a integração de telas e fluxos do frontend com o backend.
- [ ] Preparar o artigo no modelo UNOESC/ABNT, com telas, scripts, diagramas, dicionário de dados, modelo de negócio e conclusões.
- [ ] Realizar as apresentações orais exigidas no enunciado, conforme orientação dos professores.

**Limites do checklist:** as partes assinaladas como concluídas foram verificadas por artefatos do repositório e registros de testes da equipe, não por nova execução ponta a ponta no ambiente local nesta atualização. A integração visual, o artigo e as apresentações permanecem pendentes.
