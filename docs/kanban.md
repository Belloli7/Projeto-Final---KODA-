# Kanban — Projeto KODA

**Data de organização deste quadro:** 08/11/2026  
**Equipe:** Gabriel Klein, Alex De Bortoli, Guilherme Bertol e Pedro Belloli.  
**Disciplina:** Engenharia de Software I — Critério 6: metodologia de planejamento de atividades.

## Metodologia utilizada pela equipe

Conforme informado pela equipe, a **distribuição e a coordenação das atividades ocorreram em um grupo de WhatsApp**. As responsabilidades foram registradas em [planejamento.md](planejamento.md), e a realização das entregas pode ser acompanhada pelos [commits do GitHub](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) e pelos arquivos do repositório.

Este quadro Kanban foi **organizado posteriormente, em 08/11/2026** e teve as atribuições atualizadas conforme informação da equipe em **11/11/2026**, para visualizar a situação atual e acompanhar o trabalho restante. Não representa um quadro que estivesse em uso desde outubro, nem presume histórico de movimentação de cartões, prazos ou mensagens do WhatsApp que não foram apresentados.

## Quadro Kanban — situação atual

| A fazer | Em andamento | Concluído |
|---|---|---|
| **Artigo acadêmico UNOESC/ABNT** — Alex e Guilherme · [roteiro](artigo/roteiro-artigo.md) | — | **Backend Java** — Gabriel e Pedro · [código](../backend/src/main/java/br/edu/unoesc/koda/) |
| **Preparação da apresentação oral** — todos · [planejamento](planejamento.md#roteiro-para-apresentação-oral) | — | **Banco de dados PostgreSQL** — Pedro · [scripts](../sql/) e [testes](evidencias/BDII/README.md) |
| **Revisão da entrega integrada** — todos · [matriz](matriz-avaliacao.md) | — | **Interface React** — Gabriel · [código](../frontend%20koda/) |
| — | — | **Integração e demonstração do catálogo** — Gabriel e Pedro · [evidência](evidencias/KODA-integracao-react-postgresql.webp) |
| — | — | **Diagramas UML e casos de uso** — Alex e Guilherme, com revisão da equipe · [diagramas](uml/) |
| — | — | **Requisitos e documentação do sistema** — equipe · [requisitos](requisitos.md) |
| — | — | **README técnico** — Alex e Guilherme, com contribuições da equipe · [README](../README.md) |
| — | — | **Quadro Kanban atual e registro da organização** — equipe · [planejamento](planejamento.md) |

*Sem atividade especificamente confirmada na coluna “Em andamento” na data de criação deste quadro. As tarefas pendentes poderão ser movimentadas quando a equipe informar o início e a conclusão de cada uma.*

## Cartões registrados no GitHub Issues

As tarefas abaixo também foram registradas como **Issues** em 08/11/2026. As issues de entregas anteriores estão fechadas como concluídas e as tarefas futuras permanecem abertas. Esses registros foram criados retrospectivamente e **não constituem um GitHub Projects interativo**.

| Nº | Cartão | Estado |
|---|---|---|
| [#2](https://github.com/Belloli7/Projeto-Final---KODA-/issues/2) | Backend Java e API | Concluído |
| [#3](https://github.com/Belloli7/Projeto-Final---KODA-/issues/3) | Banco PostgreSQL e testes | Concluído |
| [#4](https://github.com/Belloli7/Projeto-Final---KODA-/issues/4) | Integração do catálogo React | Concluído |
| [#5](https://github.com/Belloli7/Projeto-Final---KODA-/issues/5) | Diagramas UML e casos de uso | Concluído |
| [#6](https://github.com/Belloli7/Projeto-Final---KODA-/issues/6) | Requisitos e README | Concluído |
| [#7](https://github.com/Belloli7/Projeto-Final---KODA-/issues/7) | Artigo acadêmico | A fazer |
| [#8](https://github.com/Belloli7/Projeto-Final---KODA-/issues/8) | Apresentações orais | A fazer |
| [#9](https://github.com/Belloli7/Projeto-Final---KODA-/issues/9) | Revisão final da entrega | A fazer |

**Acesso rápido:** [Issues abertas](https://github.com/Belloli7/Projeto-Final---KODA-/issues?q=is%3Aissue%20is%3Aopen) · [Issues concluídas](https://github.com/Belloli7/Projeto-Final---KODA-/issues?q=is%3Aissue%20is%3Aclosed).

## Cartões e critérios de conclusão

| Atividade | Responsável / frente | Critério de conclusão ou acompanhamento | Evidência |
|---|---|---|---|
| Implementar a API Java | Gabriel e Pedro | Endpoints, serviços e repositórios presentes | [backend](../backend/) e [testes](plano-testes.md) |
| Criar banco e regras SQL | Pedro | Modelo, tabelas, triggers, procedures e permissões presentes | [scripts](../sql/) e [modelo relacional](modelo-relacional.md) |
| Desenvolver a interface React | Gabriel | Catálogo, busca, filtros, capas JPEG, conta, perfil, carrinho, pedidos, boleto demonstrativo, histórico e biblioteca | [frontend](../frontend%20koda/) |
| Integrar catálogo à API e ao banco | Gabriel e Pedro | Catálogo consultando seis jogos reais | [captura](evidencias/KODA-integracao-react-postgresql.webp) |
| Elaborar diagramas UML | Alex e Guilherme, com revisão da equipe | Cinco diagramas publicados e alinhados ao código | [arquivos UML](uml/) e [casos de uso](casos-de-uso.md) |
| Organizar README e documentação | Alex, Guilherme e equipe | Documentação acessível e vinculada aos artefatos | [README](../README.md) e [requisitos](requisitos.md) |
| Consolidar artigo acadêmico | Alex e Guilherme | Texto final revisado no modelo UNOESC/ABNT | [roteiro de elaboração](artigo/roteiro-artigo.md) |
| Preparar apresentações orais | Cada integrante | Apresentações preparadas e realizadas | [roteiro](planejamento.md#roteiro-para-apresentação-oral) |
| Conferir a entrega integrada | Equipe | Links, arquivos e critérios finais conferidos | [matriz de avaliação](matriz-avaliacao.md) |

## Como acompanhar as próximas etapas

1. A equipe combina as atividades no grupo de WhatsApp, que foi o canal informado de organização.
2. Os responsáveis realizam as tarefas e registram as entregas no GitHub.
3. Quando uma tarefa pendente começar, seu cartão poderá passar de **A fazer** para **Em andamento**.
4. Quando a entrega estiver finalizada e verificada, o cartão poderá passar para **Concluído**, com link para o arquivo ou commit correspondente.
5. A [matriz de avaliação](matriz-avaliacao.md) permanece como registro central da situação dos critérios acadêmicos.

**Base documental:** [divisão de responsabilidades e histórico](planejamento.md) · [commits do repositório](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [matriz de avaliação](matriz-avaliacao.md).
