# 🎯 Matriz de Avaliação — Trabalho Final Integrado KODA

**Fonte:** Enunciado UNOESC, semestre **2026/02**, disciplinas **Programação II, Engenharia de Software I e Banco de Dados II**.  
**Propósito:** mostrar todos os critérios de nota, com **peso, evidência e situação** para não esquecer nenhum na entrega.

**Legenda:** 🧱 = arquivos/bases já criados, mas sem validação integral; ⏳ = tarefa a concluir. **Nenhuma nota está sendo afirmada.**

## Programação II

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Implementação do projeto proposto | [Frontend](../frontend/) + [backend](../backend/): integrar cadastro, carrinho, biblioteca | 🧱 |
| 2 | 1,0 | Encapsulamento, herança e polimorfismo | [Modelos Java](../backend/src/main/java/br/edu/unoesc/koda/model/) e teste POO | 🧱 |
| 3 | 1,0 | Documentação do código com **JavaDoc** | [Backend](../backend/): gerar e revisar documentação | 🧱 |
| 4 | 1,0 | Clareza, legibilidade, organização e convenções Java | Revisão de classes, métodos, atributos, pacotes | 🧱 |
| 5 | 1,0 | Persistência dos dados | [JDBC](../backend/src/main/java/br/edu/unoesc/koda/repository/JogoRepository.java) + [SQL](../sql/), teste real | 🧱 |
| 6 | 1,0 | Outros recursos/funcionalidades ao sistema | Escolher recurso extra, implementar e demonstrar | ⏳ |
| 7 | 1,0 | Versionamento de código usando GitHub | Histórico de commits, participação da equipe | 🧱 |
| 8 | 1,0 | Apresentação oral (**individual**) | Cada integrante explica parte do funcionamento | ⏳ |
| 9 | 1,0 | Autoavaliação (**individual**) | Cada integrante realiza avaliação solicitada | ⏳ |
| 10 | 1,0 | Média da avaliação dos colegas de equipe (**individual**) | Avaliação dos pares conforme docente | ⏳ |

## Engenharia de Software I

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Modelos de casos de uso conforme requisitos | [Casos de uso](casos-de-uso.md), [UML](uml/casos-de-uso.puml), RF01–RF12 | 🧱 |
| 2 | 1,0 | Diagramas de sequência | [UML sequência](uml/sequencia.puml), revisar com API | 🧱 |
| 3 | 1,0 | Diagramas de atividades | [UML atividades](uml/atividades.puml) | 🧱 |
| 4 | 1,0 | Diagramas de estado | [UML estados](uml/estados.puml) | 🧱 |
| 5 | 1,0 | Diagrama de classes | [UML classes](uml/classes.puml) alinhado ao Java | 🧱 |
| 6 | 1,5 | **Metodologia de planejamento de atividades** | [Planejamento](planejamento.md) e quadro de tarefas com responsáveis | 🧱 |
| 7 | 1,0 | Versionamento Git e GitHub | Commits/branches/PRs da equipe | 🧱 |
| 8 | 1,0 | Apresentação oral (**individual**) | Preparar explicação dos diagramas | ⏳ |

## Banco de Dados II

**Progresso atualizado em 20/10/2026:** **5 critérios com implementação e testes acadêmicos confirmados**, **3 parcialmente validados** e **1 pendente** (apresentação oral). Este é um acompanhamento de trabalho, **não uma previsão de nota**. A confirmação final dos critérios depende das evidências e da avaliação do professor.

**Legenda específica de BDII:** ✅ = requisito implementado e cenário relevante testado pela equipe; 🟡 = existe implementação/documentação, mas ainda falta validação ou acabamento; ⏳ = não realizado.

| Nº | Peso | Critério oficial | Evidências já disponíveis | Status |
|:--:|:--:|---|---|---|
| 1 | 1,0 | Modelo lógico relacional desenhado e **normalizado** | [Modelo de 9 tabelas](modelo-relacional.md), [dicionário de 47 colunas](dicionario-de-dados.md), justificativa 1FN/2FN/3FN; equipe confirmou no DBeaver 9 tabelas, 47 colunas, 9 PK, 9 FK, 7 UNIQUE e 10 CHECK | 🟡 Documentação revisada; [conferência individual do modelo instalado](../sql/10_validar_modelo.sql) ainda não executada |
| 2 | 1,0 | SQLs de relatórios usando **junções e views** | [JOINs/relatórios](../sql/08_relatorios.sql) e [3 views](../sql/04_views.sql); vendas/faturamento conferidos após compra paga e cancelada | ✅ Implementado e testado |
| 3 | 1,0 | Scripts de banco/tabelas, **índices, views, constraints** | [Criação do banco](../sql/00_criar_banco.sql), [9 tabelas](../sql/01_tabelas.sql), [índices](../sql/02_indices.sql), [3 views](../sql/04_views.sql); FK/UNIQUE/CHECK testadas com erros esperados | ✅ Implementado e testado no cenário local |
| 4 | 1,0 | Políticas de acesso: **usuários, grupos e privilégios** | [3 grupos e 3 usuários](../sql/07_permissoes.sql), [políticas](politicas-de-acesso.md), verificações de privilégios; autenticação real de `koda_leitor` via psql | 🟡 Falta testar operações permitidas/negadas em sessão autenticada e demais logins |
| 5 | 1,0 | **2+ triggers** para integridade ou auditoria | [Auditoria de pagamento e liberação de biblioteca](../sql/05_triggers.sql); eventos INSERT/UPDATE e biblioteca conferidos nos cenários | ✅ Implementado e testado |
| 6 | 1,0 | **2 stored procedures** para regras do sistema | [Confirmar pagamento e cancelar pedido](../sql/06_procedures.sql); sucesso e erros esperados para IDs inexistentes, confirmação repetida e cancelamento de pago | ✅ Implementado e testado |
| 7 | 1,0 | Políticas e configuração de **backup e restore** | [Política e instruções](backup-restore.md); backup Custom e restauração confirmados no banco separado `koda_restauracao` com dados, 3 views, 2 triggers e 2 procedures | ✅ Backup e restore testados; guardar evidências e conferir log integral |
| 8 | 1,0 | Escrita, formatação e organização do **README GitHub** | [README](../README.md), links para SQL, modelo, dicionário e [plano de testes](plano-testes.md) | 🟡 README estruturado; acabamento e coerência com entrega final pendentes |
| 9 | 1,5 | Apresentação oral (**individual**) | Preparar demonstração de consultas, procedimentos, permissões e restauração | ⏳ A preparar |

**Próximos passos de BDII:** (1) executar e revisar a conferência detalhada de [`10_validar_modelo.sql`](../sql/10_validar_modelo.sql), sem modificar dados; (2) concluir os testes autenticados de perfis de acesso; (3) guardar capturas/logs e revisar o README da entrega; (4) ensaiar a apresentação. **Os testes locais informados pela equipe não são execuções feitas pelo assistente.**

## Artigo e entrega no README — exigências transversais

O enunciado também determina artigo no **modelo UNOESC**, conforme **padrões metodológicos ABNT**, disponibilizando a entrega no README e incluindo:

| Item obrigatório | Arquivo associado | O que falta |
|---|---|---|
| Telas do sistema | [Frontend](../frontend/), [capturas](imagens/) | Capturar telas reais da versão funcionando |
| Scripts de criação do banco | [SQL](../sql/) | Testes locais realizados; consolidar registros/prints para a entrega |
| Diagrama do modelo relacional | [Modelo](modelo-relacional.md) | Conferência estática concluída; validação detalhada local e apreciação docente pendentes |
| Diagramas UML | [UML](uml/) | Revisar equivalência com requisitos e código |
| Scripts SELECT dos relatórios | [Consultas](../sql/08_relatorios.sql) | Valores testados no cenário simulado; anexar evidências |
| Dicionário de dados | [Dicionário](dicionario-de-dados.md) | 47 colunas, tipos e nulidade documentados; revisão final com professor |
| Descrição do modelo de negócio | [Requisitos](requisitos.md) | Revisar com equipe |
| Conclusões do projeto | [Roteiro de artigo](artigo/roteiro-artigo.md) | Redigir após implementação e resultados |

**Pendente:** aplicar o modelo de artigo oficial da trilha UNOESC e confirmar sua conformidade ABNT.  
**Observação:** pesos transcritos do enunciado sem redistribuição; em caso de dúvida, confirmar com professores.

## Checklist final de validação

- [ ] JavaDoc gerado, classes POO e testes executados.
- [ ] Cadastro, autenticação, venda simulada, biblioteca e administração funcionando.
- [ ] SQLs executados e resultados dos relatórios registrados.
- [ ] Duas triggers e duas procedures demonstradas com testes.
- [ ] Usuários, grupos, GRANTs e tentativas de acesso indevido testados.
- [ ] Backup e restore demonstrados em banco isolado.
- [ ] Cinco tipos de diagramas consistentes com código e requisitos.
- [ ] Quadro de planejamento em uso e commits de todos os integrantes.
- [ ] Artigo no modelo UNOESC/ABNT, com telas e conclusões.
- [ ] Apresentações e avaliações individuais preparadas.
