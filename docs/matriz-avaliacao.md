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

| Nº | Peso | Critério oficial | Onde demonstrar / tarefa | Status |
|:--:|:--:|---|---|:--:|
| 1 | 1,0 | Modelo lógico relacional desenhado e **normalizado** | [Modelo](modelo-relacional.md), [dicionário](dicionario-de-dados.md), justificativa, [verificador SQL](../sql/10_validar_modelo.sql) | 🟡 Auditoria documental concluída e contagens físicas confirmadas; conferência detalhada pendente |
| 2 | 1,0 | SQLs de relatórios usando **junções e views** | [JOINs](../sql/08_relatorios.sql) e [views](../sql/04_views.sql) | 🧱 |
| 3 | 1,0 | Scripts de banco/tabelas, **índices, views, constraints** | [Banco](../sql/00_criar_banco.sql), [tabelas](../sql/01_tabelas.sql), [índices](../sql/02_indices.sql), [views](../sql/04_views.sql) | 🧱 |
| 4 | 1,0 | Políticas de acesso: **usuários, grupos e privilégios** | [SQL permissões](../sql/07_permissoes.sql), [políticas](politicas-de-acesso.md) | 🧱 |
| 5 | 1,0 | **2+ triggers** para integridade ou auditoria | [Triggers](../sql/05_triggers.sql), testes de comportamento | 🧱 |
| 6 | 1,0 | **2 stored procedures** para regras do sistema | [Procedures](../sql/06_procedures.sql), testes e demonstração | 🧱 |
| 7 | 1,0 | Políticas e configuração de **backup e restore** | [Guia](backup-restore.md) e [scripts](../scripts/), restore de teste | 🧱 |
| 8 | 1,0 | Escrita, formatação e organização do **README GitHub** | [README](../README.md), documentação em Markdown | 🧱 |
| 9 | 1,5 | Apresentação oral (**individual**) | Demonstrar SQL, permissões e recuperação | ⏳ |

## Artigo e entrega no README — exigências transversais

O enunciado também determina artigo no **modelo UNOESC**, conforme **padrões metodológicos ABNT**, disponibilizando a entrega no README e incluindo:

| Item obrigatório | Arquivo associado | O que falta |
|---|---|---|
| Telas do sistema | [Frontend](../frontend/), [capturas](imagens/) | Capturar telas reais da versão funcionando |
| Scripts de criação do banco | [SQL](../sql/) | Testar sequência e registrar resultados |
| Diagrama do modelo relacional | [Modelo](modelo-relacional.md) | Validar normalização com professores |
| Diagramas UML | [UML](uml/) | Revisar equivalência com requisitos e código |
| Scripts SELECT dos relatórios | [Consultas](../sql/08_relatorios.sql) | Validar valores com dados simulados |
| Dicionário de dados | [Dicionário](dicionario-de-dados.md) | Detalhar todas as colunas, tipos e nulidade |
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
