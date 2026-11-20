# Kanban — Projeto KODA


**Equipe:** Gabriel Klein, Alex De Bortoli, Guilherme Bertol e Pedro Belloli.  
**Disciplina:** Engenharia de Software I — Critério 6: metodologia de planejamento de atividades.

## Metodologia de planejamento

As atividades são organizadas em um grupo de WhatsApp, com responsabilidades registradas em [planejamento.md](planejamento.md) e entregas versionadas no GitHub. Os [commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) e arquivos do repositório permitem consultar os artefatos efetivamente publicados.

O quadro Kanban utiliza as colunas **A fazer → Em andamento → Concluído** e reúne as atividades documentadas. Trata-se de uma visão de planejamento e acompanhamento, não de reprodução exaustiva de cada movimentação histórica de cartão.

## Quadro Kanban — situação atual

| A fazer — complementos | Em andamento | Concluído |
|---|---|---|
| **Anexar capturas HTTP e SQL da edição ADMIN, se solicitadas na avaliação** — [registro](evidencias/edicao-admin-preco.md) | **Confirmar o modelo oficial UNOESC/ABNT e a aceitação do README como relatório principal** — [relatório](../README.md) · [versão complementar](artigo/ARTIGO-KODA.md) | **Backend Java** — Gabriel e Pedro · [código](../backend/src/main/java/br/edu/unoesc/koda/) |
| **Anexar o log integral do `pg_restore`, se ainda estiver disponível** — [backup e restauração](backup-restore.md) | **Preparação da apresentação oral** — todos · [planejamento](planejamento.md) | **Banco de dados PostgreSQL** — Pedro · [scripts](../sql/) e [testes](evidencias/BDII/README.md) |
| **Verificar responsividade e acessibilidade como melhoria complementar** — [plano de testes](plano-testes.md) | **Revisão final da entrega integrada** — todos · [README](../README.md) | **Interface React** — Gabriel · [código](../frontend%20koda/) |
| — | **Adequar a versão complementar ao modelo institucional, se solicitado após confirmação docente** — Alex e Guilherme · [relatório principal](../README.md) · [versão complementar](artigo/ARTIGO-KODA.md) | **Edição ADMIN: preço e preservação histórica comprovados (HTTP 200 + SQL)** — Pedro · [registro](evidencias/edicao-admin-preco.md) · [execução DBeaver](execucao-dbeaver.md) |
| — | — | **Integração e demonstração do catálogo** — Gabriel e Pedro · [evidência](evidencias/KODA-integracao-react-postgresql.webp) |
| — | — | **Validação estrutural PostgreSQL (9 testes / 48 colunas)** — Pedro · [script e resultados](../sql/10_validar_modelo.sql) · [plano de testes](plano-testes.md) |
| — | — | **Diagramas UML e casos de uso** — Alex e Guilherme, com revisão da equipe · [diagramas](uml/) |
| — | — | **Requisitos e documentação do sistema** — equipe · [requisitos](requisitos.md) |
| — | — | **Relatório acadêmico principal (README)** — Alex e Guilherme, com contribuições da equipe · [README](../README.md) |
| — | — | **Quadro Kanban e registro da organização** — equipe · [planejamento](planejamento.md) |

A coluna **A fazer — complementos** reúne materiais que podem ampliar a documentação, mas cuja ausência não invalida os resultados já registrados: o log integral só deve ser anexado se recuperável; as capturas específicas da edição ADMIN podem ser incluídas se solicitadas; responsividade e acessibilidade permanecem como melhoria complementar, sem associação automática a um critério oficial. **Em andamento** reúne a confirmação do formato acadêmico, a preparação oral e a revisão final. As tarefas só devem passar para **Concluído** após conferência da respectiva entrega.
## Cartões registrados no GitHub Issues

As tarefas abaixo também foram registradas como **Issues** no GitHub. As issues de entregas anteriores estão fechadas como concluídas e as tarefas futuras permanecem abertas. Esses registros foram criados retrospectivamente e **não constituem um GitHub Projects interativo**.

| Nº | Cartão | Estado |
|---|---|---|
| [#2](https://github.com/Belloli7/Projeto-Final---KODA-/issues/2) | Backend Java e API | Concluído |
| [#3](https://github.com/Belloli7/Projeto-Final---KODA-/issues/3) | Banco PostgreSQL e testes | Concluído |
| [#4](https://github.com/Belloli7/Projeto-Final---KODA-/issues/4) | Integração do catálogo React | Concluído |
| [#5](https://github.com/Belloli7/Projeto-Final---KODA-/issues/5) | Diagramas UML e casos de uso | Concluído |
| [#6](https://github.com/Belloli7/Projeto-Final---KODA-/issues/6) | Requisitos e README | Concluído |
| [#7](https://github.com/Belloli7/Projeto-Final---KODA-/issues/7) | Artigo acadêmico | Em andamento |
| [#8](https://github.com/Belloli7/Projeto-Final---KODA-/issues/8) | Apresentações orais | Em andamento |
| [#9](https://github.com/Belloli7/Projeto-Final---KODA-/issues/9) | Revisão final da entrega | Em andamento |

**Acesso rápido:** [Issues abertas](https://github.com/Belloli7/Projeto-Final---KODA-/issues?q=is%3Aissue%20is%3Aopen) · [Issues concluídas](https://github.com/Belloli7/Projeto-Final---KODA-/issues?q=is%3Aissue%20is%3Aclosed).

## Cartões e critérios de conclusão

| Atividade | Responsável / frente | Critério de conclusão ou acompanhamento | Evidência |
|---|---|---|---|
| Implementar a API Java | Gabriel e Pedro | Endpoints, serviços e repositórios presentes | [backend](../backend/) e [testes](plano-testes.md) |
| Criar banco e regras SQL | Pedro | Modelo, tabelas, triggers, procedures e permissões presentes | [scripts](../sql/) e [modelo relacional](modelo-relacional.md) |
| Desenvolver a interface React | Gabriel | Catálogo, busca, filtros, capas JPEG, conta, perfil, carrinho, pedidos, boleto demonstrativo, histórico e biblioteca | [frontend](../frontend%20koda/) |
| Integrar catálogo à API e ao banco | Gabriel e Pedro | Catálogo consultando seis jogos reais | [captura](evidencias/KODA-integracao-react-postgresql.webp) |
| Elaborar diagramas UML | Alex e Guilherme, com revisão da equipe | Cinco diagramas publicados; os fluxos principais estão descritos, e o diagrama de classes é uma visão dos principais elementos, não um inventário exaustivo de todas as classes auxiliares e controllers | [arquivos UML](uml/) e [casos de uso](casos-de-uso.md) |
| Organizar README e documentação | Alex, Guilherme e equipe | Documentação acessível e vinculada aos artefatos | [README](../README.md) e [requisitos](requisitos.md) |
| Sincronizar artigo acadêmico e README | Alex e Guilherme | README como relatório principal; versão complementar sincronizada e conferida no modelo UNOESC/ABNT | [README](../README.md) e [artigo complementar](artigo/ARTIGO-KODA.md) |
| Preparar apresentações orais | Cada integrante | Cada integrante prepara e ensaia a explicação de sua contribuição e dos artefatos do projeto | [planejamento](planejamento.md) |
| Conferir a entrega integrada | Equipe | Links, arquivos e critérios finais conferidos | [README](../README.md) e [plano de testes](plano-testes.md) |

## Como acompanhar as próximas etapas

1. As atividades são combinadas e distribuídas no grupo de WhatsApp.
2. Os responsáveis realizam as tarefas e registram as entregas no GitHub.
3. Quando uma tarefa pendente começar, seu cartão poderá passar de **A fazer** para **Em andamento**.
4. Quando a entrega estiver finalizada e verificada, o cartão poderá passar para **Concluído**, com link para o arquivo ou commit correspondente.
5. As entregas do projeto estão vinculadas no [README](../README.md), enquanto os resultados técnicos constam no [plano de testes](plano-testes.md).

**Base documental:** [divisão de responsabilidades e histórico](planejamento.md) · [commits do repositório](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [plano de testes](plano-testes.md).
