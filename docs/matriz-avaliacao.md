# 🎯 Matriz de Avaliação — Trabalho Final Integrado KODA

**Fonte:** Enunciado UNOESC, semestre **2026/02**, disciplinas **Programação II, Engenharia de Software I e Banco de Dados II**.  
**Propósito:** acompanhar os **24 critérios sem apresentação oral** das três disciplinas (Programação II: 9; Engenharia de Software I: 7; Banco de Dados II: 8), com seus pesos originais, evidências e situações. **Este recorte não substitui o enunciado oficial da UNOESC**.

**Legenda:** 🧱 = arquivos/bases já criados, mas sem validação integral; ⏳ = tarefa a concluir. **Nenhuma nota está sendo afirmada.**

## Programação II — 9 critérios acompanhados

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Implementação do projeto proposto | [Frontend](../frontend/) + [backend](../backend/): integrar cadastro, carrinho, biblioteca | 🧱 |
| 2 | 1,0 | Encapsulamento, herança e polimorfismo | [Modelos Java](../backend/src/main/java/br/edu/unoesc/koda/model/) e teste POO | 🧱 |
| 3 | 1,0 | Documentação do código com **JavaDoc** | [Backend](../backend/): gerar e revisar documentação | 🧱 |
| 4 | 1,0 | Clareza, legibilidade, organização e convenções Java | [Revisão estática do backend e oportunidades de melhoria](programacao-ii-criterios-4-e-6.md) | ✅ Organização revisada; validação Maven limpa pendente |
| 5 | 1,0 | Persistência dos dados | [JDBC](../backend/src/main/java/br/edu/unoesc/koda/repository/JogoRepository.java) + [SQL](../sql/), teste real | 🧱 |
| 6 | 1,0 | Outros recursos/funcionalidades ao sistema | [JWT, perfis, BCrypt, pagamento simulado e biblioteca](programacao-ii-criterios-4-e-6.md) · [10 capturas publicadas](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) | ✅ **Concluído**: implementação e evidências verificadas no GitHub |
| 7 | 1,0 | Versionamento de código usando GitHub | [Histórico da branch main](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) | ✅ Concluído no acompanhamento da equipe: repositório e histórico de commits disponíveis |
| 9 | 1,0 | Autoavaliação (**individual**) | Cada integrante realiza avaliação solicitada | ⏳ |
| 10 | 1,0 | Média da avaliação dos colegas de equipe (**individual**) | Avaliação dos pares conforme docente | ⏳ |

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

## Checklist final de validação

- [ ] JavaDoc gerado, classes POO e testes executados.
- [ ] Cadastro, autenticação, venda simulada, biblioteca e administração funcionando.
- [x] SQLs executados e resultados dos relatórios registrados (capturas a reunir).
- [x] Duas triggers e duas procedures demonstradas com testes locais.
- [x] Usuários, grupos, GRANTs e tentativas de acesso indevido testados via psql.
- [x] Backup e restore demonstrados em banco isolado (revisar log integral).
- [ ] Cinco tipos de diagramas consistentes com código e requisitos.
- [ ] Quadro de planejamento em uso e commits de todos os integrantes.
- [ ] Artigo no modelo UNOESC/ABNT, com telas e conclusões.
- [ ] Autoavaliação e avaliações de colegas da equipe preparadas.
