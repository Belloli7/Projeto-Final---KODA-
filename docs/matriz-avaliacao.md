# Matriz de Avaliação — Trabalho Final Integrado KODA

**Fonte:** Enunciado UNOESC, semestre **2026/02**, disciplinas **Programação II, Engenharia de Software I e Banco de Dados II**.  
**Painel único de acompanhamento do projeto:** esta matriz é o único lugar para consultar o **progresso dos critérios das três disciplinas**. Contém os **24 critérios não orais** (Programação II: 9; Engenharia de Software I: 7; Banco de Dados II: 8), os links das implementações, testes e documentações existentes e o checklist final. O [README principal](../README.md) serve como entrada e documentação do projeto; [docs/planejamento.md](planejamento.md) detalha o método e o plano de atividades, e [docs/evidencias/](evidencias/) guarda os prints. **Não criar pastas por critério nem manter outras tabelas de progresso por disciplina.**

**Evidências visuais adicionadas em 11/11/2026:** [oito capturas atuais do catálogo, carrinho, histórico, simulação de pagamentos, biblioteca e painel ADMIN](evidencias/koda-interface-2026-11-11/README.md). As capturas documentam os estados visuais e não substituem os testes Java, API e PostgreSQL.

**Última revisão documental: 16/11/2026.** A revisão confrontou os requisitos com o frontend, backend, banco e diagramas e incorporou a execução Maven de **24 testes aprovados** (12h22, conforme saída apresentada pela equipe). Os critérios assinalados como concluídos representam o acompanhamento interno, não notas docentes.

## Ampliação do RF14 — 16/11/2026

Publicamos o endpoint `PUT /api/admin/jogos/{id}`, o editor React, quatro novos testes unitários, a [migração SQL 16](../sql/16_edicao_jogos.sql) e as atualizações do RF14, UC14, diagramas de classes e casos de uso. A edição altera título, descrição, preço, imagem e categoria sem criar tabelas nem mudar as 48 colunas. O preço histórico de `item_pedido.preco_unitario` não é atualizado.

**Verificação registrada em 16/11/2026:** a equipe aplicou o script 16 no banco local e confirmou **seis privilégios `true`** no DBeaver. Após a correção, confirmou **salvamento bem-sucedido de uma edição de preço pelo painel ADMIN**. Esse resultado valida o fluxo positivo básico de edição de preço, mas não comprova os demais campos, cenários negativos, persistência após novo carregamento ou preservação de compras anteriores. **Os quatro novos testes JUnit foram executados e aprovados em 16/11/2026:** a execução pelo Eclipse retornou **24 testes, 0 falhas, 0 erros, 0 ignorados, `BUILD SUCCESS`**. O JavaDoc foi **gerado com `BUILD SUCCESS` às 12h26 em 16/11/2026**, e seus HTML foram **publicados no GitHub no commit `f851e97`**; os 20 testes aprovados anteriormente permanecem válidos como histórico de 11/11. Ver o [roteiro da edição](plano-testes.md#edição-de-jogos-admin--implementação-e-testes-de-16112026).

## Validação integrada da implementação — 11/11/2026

Foram confrontados **RF01–RF14, RNF01–RNF11 e RN01–RN13** com React, Spring Boot, PostgreSQL e cinco diagramas UML (casos de uso, sequência, atividades, estados e classes). Os diagramas de sequência e atividades cobrem deliberadamente o fluxo de compra/pagamento, não todas as funcionalidades. Registramos **20 testes Maven aprovados (0 falhas e 0 erros)** e JavaDoc publicado. No PostgreSQL local, confirmou permissões da migração 15 (`true, true, true, false, true, true`) e pagamento **15** auditado por `koda_api` nos eventos INSERT/UPDATE, além de login ADMIN/CLIENTE, histórico e biblioteca.

**Situação da entrega:** conferimos localmente as **48 colunas** do banco após `usuario.apelido`, e preservamos os resultados históricos dos nove testes detalhados executados quando o modelo tinha 47 colunas. Os testes principais estão registrados; alguns cenários negativos integrados podem receber evidências específicas adicionais. Permanecem o artigo final UNOESC/ABNT, as apresentações e a avaliação docente. A conferência documental foi estática e se baseou nas saídas que registramos em nossos testes locais. A matriz reproduz os critérios documentados no projeto; a aderência final ao enunciado e modelo oficial precisa ser conferida pela equipe com os professores.

## Programação II — 9 critérios acompanhados (sem apresentação oral)

**Atualização de 08/11/2026:** os 7 dos 7 critérios técnicos (1–7) estão registrados como concluídos e entregues por nós; a aprovação e a nota pertencem à avaliação da professora. Recebemos a orientação de que a **professora considera aceitável uma interface simples, priorizando o backend**. O catálogo React já apresenta seis jogos reais do PostgreSQL, com [captura e capas](evidencias/koda_1200_20.webp), e também foi aberto pela porta 8080 após o preparo para Eclipse. No entanto, **RF09 continua a verificação de acesso ADMIN e RF10 continua a representar relatórios SQL**; foi adicionada uma extensão RF14 de cadastro/desativação lógica de jogos no painel ADMIN, com funcionamento básico de adicionar/remover posteriormente confirmado em nossos testes locais, ainda sem capturas ou logs anexados. A classificação acadêmica cabe à professora.

| Nº | Peso | Critério oficial | Implementação e evidência no GitHub | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Implementação do projeto proposto | [Backend Java](../backend/); [frontend KODA](../frontend%20koda/) com catálogo, conta, carrinho, pedidos, boleto demonstrativo, pagamento simulado, histórico e biblioteca integrados à API; [requisitos](requisitos.md). A [captura de 03/11/2026](evidencias/KODA-integracao-react-postgresql.webp) documenta a versão anterior, somente com catálogo; testamos posteriormente as telas e o fluxo de compra atualizados e publicamos [oito capturas atuais da interface](evidencias/koda-interface-2026-11-11/README.md). Segundo orientação docente relatada, a interface simples seria aceitável, com foco no backend. | ✅ Implementação concluída no acompanhamento; aguarda avaliação e nota da professora |
| 2 | 1,0 | Encapsulamento, herança e polimorfismo | [Usuario, Cliente e Administrador](../backend/src/main/java/br/edu/unoesc/koda/model/) + [UsuarioPooTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioPooTest.java) e [UsuarioTest](../backend/src/test/java/br/edu/unoesc/koda/model/UsuarioTest.java); execução local registrada com 5 testes JUnit aprovados, 0 falhas e 0 erros | ✅ Concluído |
| 3 | 1,0 | Documentação do código com **JavaDoc** | [JavaDoc gerado e versionado](../backend/docs/javadoc/index.html); geração registrada no Eclipse | ✅ Concluído |
| 4 | 1,0 | Clareza, legibilidade, organização e convenções Java | [Revisão estática](programacao-ii-criterios-4-e-6.md): pacotes model, repository, service, controller e config; uso de construtores, nomenclatura e SQL parametrizado | ✅ Revisão concluída |
| 5 | 1,0 | Persistência dos dados | [Spring JDBC e repositórios](../backend/src/main/java/br/edu/unoesc/koda/repository/), [SQL](../sql/), [testes BDII](evidencias/BDII/README.md) e [capturas de pedido/biblioteca](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) demonstram leitura e escrita no PostgreSQL | ✅ Concluído no acompanhamento |
| 6 | 1,0 | Acréscimo de outros recursos/funcionalidades | [JWT, CLIENTE/ADMIN, BCrypt, pagamento simulado e biblioteca](programacao-ii-criterios-4-e-6.md) · [10 capturas PNG publicadas](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) | ✅ Concluído e evidenciado |
| 7 | 1,0 | Versionamento do código utilizando GitHub | [Histórico de commits da main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) | ✅ Concluído no acompanhamento da equipe |
| 9 | 1,0 | Autoavaliação (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão do grupo | — Temporariamente desconsiderado |
| 10 | 1,0 | Média da avaliação dos colegas (**individual**) | Obrigação individual do enunciado; **não acompanhada nesta etapa**, por decisão do grupo | — Temporariamente desconsiderado |

**Critério 8 — apresentação oral (1,0; individual):** exigência oficial ainda pendente, acompanhada separadamente dos nove itens acima. Os critérios 9 e 10 permanecem no enunciado original; apenas foram retirados do checklist operacional temporariamente. A conclusão técnica dos critérios 2–7 não elimina a necessidade de apresentação e integração do projeto.

**Registro histórico de 10/11/2026 (com atualização em 11/11):** React, backend e scripts abrangem RF01–RF14, incluindo cancelamento de pedido ABERTO, CRUD parcial do catálogo ADMIN, PIX visual não escaneável e procedimentos SQL. Os cinco diagramas foram revisados para refletir os fluxos implementados. O JavaDoc atualizado está publicado e registramos testes integrados com `koda_api`; já publicamos capturas recentes da interface; logs específicos de cenários negativos integrados podem complementar as evidências existentes.

## Engenharia de Software I — 7 de 7 critérios concluídos no acompanhamento

**Conferência documental em 08/11/2026:** os cinco tipos de diagramas UML estão publicados e coerentes com as operações implementadas. O [planejamento](planejamento.md) registra a divisão de responsabilidades e as entregas, e o [Kanban do KODA](kanban.md) organiza as tarefas por status, responsável e evidência. O [quadro visual no GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1) contém 8 cartões: 5 entregas concluídas e 3 atividades finais ainda a realizar. **Os 7 critérios acompanhados de Engenharia de Software I estão concluídos documentalmente**, restando a apresentação oral e a avaliação docente. Organizamos as atividades pelo WhatsApp, mas não anexamos capturas das conversas. Criamos o quadro em 08/11/2026 para retratar o estado das atividades naquele momento, sem inventar movimentações anteriores.

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Modelos de casos de uso conforme requisitos | [Casos de uso UC01–UC14](casos-de-uso.md), [fonte PlantUML](uml/casos-de-uso.puml), [diagrama SVG](imagens/casos-de-uso-koda.svg), rastreabilidade RF01–RF14 e cinco atores (12 originais + 2 extensões); artefato que produzimos e conferimos | ✅ Diagrama e documentação concluídos; avaliação docente pendente |
| 2 | 1,0 | Diagramas de sequência | [SVG](imagens/koda-diagrama-de-sequencia.svg), [PlantUML](uml/sequencia.puml) e [documentação](diagrama-sequencia.md) do fluxo real de criação de pedido e posterior pagamento via API, com alternativas de sucesso/falha | ✅ SVG e PlantUML atualizados conforme controllers e serviços |
| 3 | 1,0 | Diagramas de atividades | [SVG](imagens/koda-diagrama-de-atividades.svg), [PlantUML](uml/atividades.puml) e [descrição](diagrama-atividades.md): fluxo da API em duas requisições, com raias e caminhos de sucesso/erro | ✅ SVG e PlantUML atualizados conforme backend |
| 4 | 1,0 | Diagramas de estado | [SVG atualizado](imagens/koda-diagrama-de-estados.svg), [PlantUML atualizado](uml/estados.puml), [documentação](diagrama-estados.md) e vínculo com procedures e regras RN03–RN07; `ABERTO` já contém itens registrados | ✅ Diagrama revisto conforme código; avaliação docente pendente |
| 5 | 1,0 | Diagrama de classes | [SVG atualizado](imagens/koda-diagrama-de-classes.svg), [PlantUML atualizado](uml/classes.puml) e [documentação revisada](diagrama-classes.md): modelo Java real, operações ADMIN de jogos, cancelamento de pedidos, pagamento fictício e Biblioteca por serviço/repositório | ✅ Diagrama atualizado conforme o código |
| 6 | 1,5 | **Metodologia de planejamento de atividades** | [Kanban visual no GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1), [Kanban documentado](kanban.md), [divisão de responsabilidades](planejamento.md) e [commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/). Nossa organização via WhatsApp; 5 cartões concluídos e 3 tarefas futuras a acompanhar | ✅ Kanban visual e metodologia documentados; avaliação docente pendente |
| 7 | 1,0 | Versionamento Git e GitHub | [Histórico de commits da branch main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/), com arquivos de código e documentação versionados | ✅ Versionamento comprovado no repositório; sem atribuir participação individual |

**Apresentação oral:** o enunciado também prevê 1,0 ponto individual para Engenharia de Software I. Preparação e roteiro constam em [planejamento](planejamento.md); a apresentação ainda deve ser realizada. Os oito itens de ESI listados no enunciado somam 8,5 pontos; confirmar com a professora como se compõe a nota total. Este item permanece fora dos 24 critérios técnicos/documentais contados nesta matriz.
## Banco de Dados II — 8 critérios acompanhados

**Evolução após a conferência:** em 09/11/2026 foi acrescentada a coluna opcional `usuario.apelido`, com script de migração [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql), elevando o modelo de 47 para **48 colunas**. A conferência local posterior confirmou **48 colunas**. Os nove testes detalhados de [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql) apresentados abaixo foram executados na versão anterior de 47 colunas; não há nesta documentação um novo registro completo de execução dos nove testes após a migração, o que é diferente de considerar a contagem atual pendente. Os demais critérios não foram reclassificados nem testes locais inventados.

**Conferência documental em 28/10/2026:** **8/8 critérios técnicos de BDII concluídos no acompanhamento interno**, com os resultados locais registrados no [plano de testes](plano-testes.md), scripts e [10 capturas publicadas](evidencias/BDII/README.md). O log integral da restauração e a avaliação docente permanecem fora dessa conclusão técnica. Isto **não garante nota**.

| Nº | Peso | Critério oficial | Evidências já disponíveis | Status |
|:--:|:--:|---|---|---|
| 1 | 1,0 | Modelo lógico relacional desenhado e **normalizado** | [Modelo de 9 tabelas](modelo-relacional.md), [dicionário](dicionario-de-dados.md), justificativa 1FN/2FN/3FN e [9 testes detalhados](../sql/10_validar_modelo.sql) concluídos no DBeaver sem divergências; 9 tabelas, **48 colunas atuais conferidas localmente** (os nove testes detalhados publicados são históricos, de quando havia 47), 9 PK, 9 FK, 7 UNIQUE e 10 CHECK | ✅ Validado no cenário local |
| 2 | 1,0 | SQLs de relatórios usando **junções e views** | [JOINs/relatórios](../sql/08_relatorios.sql) e [3 views](../sql/04_views.sql); vendas/faturamento conferidos após compra paga e cancelada | ✅ Implementado e testado |
| 3 | 1,0 | Scripts de banco/tabelas, **índices, views, constraints** | [Criação do banco](../sql/00_criar_banco.sql), [9 tabelas](../sql/01_tabelas.sql), [índices](../sql/02_indices.sql), [3 views](../sql/04_views.sql); FK/UNIQUE/CHECK testadas com erros esperados | ✅ Implementado e testado no cenário local |
| 4 | 1,0 | Políticas de acesso: **usuários, grupos e privilégios** | [3 grupos e 3 usuários](../sql/07_permissoes.sql), [políticas](politicas-de-acesso.md); logins reais via psql; `koda_leitor` SELECT jogo permitido/pedido negado; `koda_api` INSERT em pedidos/pagamentos e UPDATE restrito a `pedido.valor_total` validado em 11/11 (sem UPDATE direto de status); `koda_auditor` SELECT auditoria e VIEW permitido/SELECT pedido e UPDATE pagamento negados | ✅ Testes autenticados concluídos |
| 5 | 1,0 | **2+ triggers** para integridade ou auditoria | [Auditoria de pagamento e liberação de biblioteca](../sql/05_triggers.sql); eventos INSERT/UPDATE e biblioteca conferidos nos cenários | ✅ Implementado e testado |
| 6 | 1,0 | **2 stored procedures** para regras do sistema | [Confirmar pagamento e cancelar pedido](../sql/06_procedures.sql); sucesso e erros esperados para IDs inexistentes, confirmação repetida e cancelamento de pago | ✅ Implementado e testado |
| 7 | 1,0 | Políticas e configuração de **backup e restore** | [Política e instruções](backup-restore.md); backup Custom e restauração confirmados no banco separado `koda_restauracao` com dados, 3 views, 2 triggers e 2 procedures | ✅ Backup e restore testados; [prints BD08–BD10](evidencias/BDII/README.md) publicados; conferir log integral |
| 8 | 1,0 | Escrita, formatação e organização do **README GitHub** | [README](../README.md) atualizado com situação de BDII, links de reprodução, [modelo](modelo-relacional.md), [plano de testes](plano-testes.md) e [políticas](politicas-de-acesso.md) | ✅ Documentação de BDII atualizada; [dez capturas](evidencias/BDII/README.md) anexadas; log integral pendente |
**Próximos passos para entrega:** (1) manter [os dez prints já publicados](evidencias/BDII/README.md) e acrescentar outras evidências solicitadas, sem credenciais; (2) conferir o log completo da restauração, caso recuperável; (3) preparar artigo no modelo UNOESC/ABNT e integrar demais artefatos; (4) verificar os demais requisitos formais da entrega conforme o enunciado. **Os resultados foram obtidos em nossos testes locais; esta conferência documental não corresponde a uma nova execução.**

## Artigo e entrega no README — exigências transversais

O enunciado também determina artigo no **modelo UNOESC**, conforme **padrões metodológicos ABNT**, disponibilizando a entrega no README e incluindo:

| Item obrigatório | Arquivo associado | O que falta |
|---|---|---|
| Telas do sistema | [Frontend KODA](../frontend%20koda/), [requisitos e mapeamento de telas](requisitos.md), [captura histórica do catálogo](evidencias/KODA-integracao-react-postgresql.webp) | React atual tem conta, carrinho, boleto simulado, pedidos e biblioteca; registramos testes locais e [oito capturas da interface em 11/11](evidencias/koda-interface-2026-11-11/README.md). A captura de 03/11 é histórica; outras evidências específicas podem ser acrescentadas se exigidas |
| Scripts de criação do banco | [SQL](../sql/) | Testes locais realizados; consolidar registros/prints para a entrega |
| Diagrama do modelo relacional | [Modelo](modelo-relacional.md) | Conferência estática e 9 testes físicos detalhados concluídos; apreciação docente pendente |
| Diagramas UML | [UML](uml/) | Revisar equivalência com requisitos e código |
| Scripts SELECT dos relatórios | [Consultas](../sql/08_relatorios.sql) | Valores testados no cenário simulado; anexar evidências |
| Dicionário de dados | [Dicionário](dicionario-de-dados.md) | 48 colunas documentadas e conferidas no banco local após a extensão de apelido; os nove testes detalhados de 47 colunas permanecem como histórico |
| Descrição do modelo de negócio | [Requisitos](requisitos.md) | Revisar com equipe |
| Conclusões do projeto | [Roteiro de artigo](artigo/roteiro-artigo.md) | Redigir após implementação e resultados |

**Pendente:** aplicar o modelo de artigo oficial da trilha UNOESC e confirmar sua conformidade ABNT.  
**Observação:** pesos originais dos critérios acompanhados, sem redistribuição. O critério de apresentação oral foi omitido deste acompanhamento por decisão do grupo; as exigências oficiais permanecem conforme o enunciado e devem ser confirmadas com os professores.

## Checklist final de validação — revisado em 11/11/2026

**Legenda:** [x] = entregue, implementado ou demonstrado conforme o escopo e as evidências registrados; [ ] = pendente de conclusão ou conferência. Não corresponde à atribuição de nota pelos docentes.

### Programação II — 7 de 7 critérios técnicos concluídos

- [x] **Critério 2 — POO:** encapsulamento, herança e polimorfismo nas classes de usuário, com 5 testes JUnit aprovados no registro local de 27/10/2026.
- [x] **Critério 3 — JavaDoc:** documentação das classes Java gerada, revisada e publicada em [backend/docs/javadoc](../backend/docs/javadoc/index.html).
- [x] **Critério 4 — Legibilidade:** organização em camadas e convenções revisadas; melhorias futuras não bloqueantes registradas.
- [x] **Critério 5 — Persistência:** repositórios Spring JDBC e PostgreSQL; escrita e leitura demonstradas nos testes e prints publicados.
- [x] **Critério 6 — Funcionalidades extras:** JWT, CLIENTE/ADMIN, BCrypt, pagamento e biblioteca documentados com [10 evidências PNG](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) publicadas.
- [x] **Critério 7 — Versionamento:** código e documentação versionados no GitHub; histórico de commits acessível.
- [x] **Integração do catálogo demonstrada:** catálogo React exibiu seis jogos reais do PostgreSQL via Spring Boot na porta 8080; [captura publicada](evidencias/KODA-integracao-react-postgresql.webp) em 03/11/2026.
- [x] **Critério 1 — Implementação do projeto proposto:** projeto que desenvolvemos e entregamos, com backend Java, PostgreSQL e catálogo React integrado. A avaliação da professora determinará a nota, não a conclusão da implementação. [Requisitos entregues](requisitos.md).
- [ ] **Critério 8 — Apresentação oral individual:** preparar e realizar quando solicitado pela professora.

**Critérios 9 e 10 de Programação II:** temporariamente desconsiderados neste checklist, por decisão do grupo; seguem como obrigações individuais do enunciado oficial. Registramos uma nova execução local Maven com 20 testes aprovados em 11/11/2026. Os resultados se baseiam nos arquivos publicados e nas saídas obtidas durante nossos testes locais.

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
- [x] Registrar nossa organização pelo grupo de WhatsApp e publicar [Kanban de tarefas](kanban.md) e [quadro visual GitHub Projects](https://github.com/users/Belloli7/projects/1/views/1) com responsáveis, status atual e evidências de entregas no GitHub. Não há capturas das conversas nem registro histórico de movimentação de cartões; a suficiência dessa documentação será avaliada pela professora.
- [x] Registrar a orientação docente que recebemos: **interface React simples aceita**, com foco na implementação de backend. Posteriormente, **ampliamos a interface** com cadastro/login, perfil, carrinho, pedidos, boleto demonstrativo, pagamento simulado e biblioteca. A mudança foi implementada após a orientação inicial; não se deve confundir a captura antiga do catálogo com evidência das novas telas.
- [ ] Preparar o artigo no modelo UNOESC/ABNT, com telas, scripts, diagramas, dicionário de dados, modelo de negócio e conclusões.
- [ ] Realizar as apresentações orais exigidas no enunciado, conforme orientação dos professores.

**Limites do checklist:** este checklist faz parte exclusivamente da matriz central de progresso. Os itens assinalados como concluídos se baseiam em artefatos e registros dos nossos testes, não em uma nova execução independente. A integração **do catálogo** foi demonstrada localmente e registrada em captura. Os 7 critérios técnicos de Programação II, os 7 critérios acompanhados de Engenharia de Software I e os 8 de Banco de Dados II estão concluídos no acompanhamento da equipe; a atribuição de notas, as apresentações e as avaliações individuais permanecem sob responsabilidade dos professores e estudantes. Para a entrega integrada, o artigo acadêmico permanece pendente; o Kanban e a metodologia foram documentados, sujeitos à avaliação docente.
