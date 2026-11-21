# Kanban — Projeto KODA


**Equipe:** Gabriel Klein, Alex De Bortoli, Guilherme Bertol e Pedro Belloli.  
**Disciplina:** Engenharia de Software I — Critério 6: metodologia de planejamento de atividades.

## Metodologia de planejamento

As atividades são organizadas em um grupo de WhatsApp, com responsabilidades registradas em [planejamento.md](planejamento.md) e entregas versionadas no GitHub. Os [commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) e arquivos do repositório permitem consultar os artefatos efetivamente publicados.

O quadro Kanban utiliza as colunas **A fazer → Em andamento → Concluído** e reúne as atividades documentadas. Trata-se de uma visão de planejamento e acompanhamento, não de reprodução exaustiva de cada movimentação histórica de cartão.

## Quadro Kanban — fechamento documental da entrega

O quadro conserva as três colunas do método Kanban. As atividades de desenvolvimento e documentação desta versão foram encerradas no GitHub; itens externos ou opcionais não são tratados como falhas técnicas nem como tarefas internas pendentes.

| A fazer | Em andamento | Concluído |
|---|---|---|
| — | — | **Backend Java e API** — Gabriel e Pedro · [código](../backend/src/main/java/br/edu/unoesc/koda/) |
| — | — | **Banco de dados PostgreSQL** — Pedro · [scripts](../sql/) e [evidências](evidencias/BDII/README.md) |
| — | — | **Interface React** — Gabriel · [código](../frontend%20koda/) |
| — | — | **Integração do catálogo com API e banco** — Gabriel e Pedro · [evidência](evidencias/KODA-integracao-react-postgresql.webp) |
| — | — | **Validação estrutural (9 verificações / 48 colunas)** — Pedro · [registro](plano-testes.md) |
| — | — | **Edição ADMIN e preservação do preço histórico** — Pedro · [seis capturas](evidencias/edicao-admin-preco.md) |
| — | — | **Requisitos, casos de uso e cinco diagramas UML** — equipe · [requisitos](requisitos.md) · [diagramas](uml/) |
| — | — | **Relatório acadêmico e versão complementar** — equipe · [README](../README.md) · [artigo](artigo/ARTIGO-KODA.md) |
| — | — | **Planejamento e material documental para apresentação oral** — equipe · [planejamento](planejamento.md) |
| — | — | **Conferência dos links, arquivos e evidências para entrega** — equipe · [plano de testes](plano-testes.md) |

**Limites do fechamento:** as Issues encerradas documentam a organização do repositório, não a aprovação dos professores ou a realização da apresentação oral. A adequação a um modelo institucional específico depende das instruções oficiais da disciplina. O log integral do `pg_restore` não foi localizado; [dados e objetos restaurados](evidencias/BDII/README.md) já estão documentados. Responsividade e acessibilidade permanecem possíveis melhorias, sem tratá-las como requisito avaliativo comprovado.

## Cartões registrados no GitHub Issues

As atividades documentais abaixo estão registradas como **Issues concluídas** no GitHub. O encerramento significa o fechamento do acompanhamento no repositório, não a confirmação docente do formato acadêmico ou da apresentação oral. Os registros foram criados retrospectivamente e **não constituem um GitHub Projects interativo**.

| Nº | Cartão | Estado |
|---|---|---|
| [#2](https://github.com/Belloli7/Projeto-Final---KODA-/issues/2) | Backend Java e API | Concluído |
| [#3](https://github.com/Belloli7/Projeto-Final---KODA-/issues/3) | Banco PostgreSQL e testes | Concluído |
| [#4](https://github.com/Belloli7/Projeto-Final---KODA-/issues/4) | Integração do catálogo React | Concluído |
| [#5](https://github.com/Belloli7/Projeto-Final---KODA-/issues/5) | Diagramas UML e casos de uso | Concluído |
| [#6](https://github.com/Belloli7/Projeto-Final---KODA-/issues/6) | Requisitos e README | Concluído |
| [#7](https://github.com/Belloli7/Projeto-Final---KODA-/issues/7) | Relatório e artigo complementar | Concluído |
| [#8](https://github.com/Belloli7/Projeto-Final---KODA-/issues/8) | Material de apoio à apresentação oral | Concluído |
| [#9](https://github.com/Belloli7/Projeto-Final---KODA-/issues/9) | Revisão documental final | Concluído |

**Acesso rápido:** [Issues encerradas](https://github.com/Belloli7/Projeto-Final---KODA-/issues?q=is%3Aissue%20is%3Aclosed).

## Cartões e critérios de conclusão

| Atividade | Responsável / frente | Critério de conclusão ou acompanhamento | Evidência |
|---|---|---|---|
| Implementar a API Java | Gabriel e Pedro | Endpoints, serviços e repositórios presentes | [backend](../backend/) e [testes](plano-testes.md) |
| Criar banco e regras SQL | Pedro | Modelo, tabelas, triggers, procedures e permissões presentes | [scripts](../sql/) e [modelo relacional](modelo-relacional.md) |
| Desenvolver a interface React | Gabriel | Catálogo, busca, filtros, capas JPEG, conta, perfil, carrinho, pedidos, boleto demonstrativo, histórico e biblioteca | [frontend](../frontend%20koda/) |
| Integrar catálogo à API e ao banco | Gabriel e Pedro | Catálogo consultando seis jogos reais | [captura](evidencias/KODA-integracao-react-postgresql.webp) |
| Elaborar diagramas UML | Alex e Guilherme, com revisão da equipe | Cinco diagramas publicados; os fluxos principais estão descritos, e o diagrama de classes é uma visão dos principais elementos, não um inventário exaustivo de todas as classes auxiliares e controllers | [arquivos UML](uml/) e [casos de uso](casos-de-uso.md) |
| Organizar README e documentação | Alex, Guilherme e equipe | Documentação acessível e vinculada aos artefatos | [README](../README.md) e [requisitos](requisitos.md) |
| Sincronizar artigo acadêmico e README | Alex e Guilherme | README e versão complementar alinhados; aceitação do formato institucional depende da orientação docente | [README](../README.md) e [artigo complementar](artigo/ARTIGO-KODA.md) |
| Organizar material para apresentações orais | Cada integrante | Planejamento e documentos de apoio disponíveis; realização dos ensaios e apresentações não atestada por este cartão | [planejamento](planejamento.md) |
| Conferir a entrega integrada | Equipe | Links, arquivos e critérios finais conferidos | [README](../README.md) e [plano de testes](plano-testes.md) |

## Rastreabilidade da entrega

O [planejamento](planejamento.md) registra as responsabilidades e a metodologia de organização. O [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) permite consultar o versionamento; o [plano de testes](plano-testes.md) distingue execução documentada, evidência publicada e cenários complementares. Novas solicitações dos docentes, se houver, não são representadas como trabalhos já realizados.

**Base documental:** [divisão de responsabilidades e histórico](planejamento.md) · [commits do repositório](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [plano de testes](plano-testes.md).
