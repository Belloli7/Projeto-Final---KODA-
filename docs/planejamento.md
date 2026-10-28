# Planejamento de atividades

Este documento descreve a **metodologia e as atividades propostas**, não é um painel paralelo de progresso. Para consultar os critérios concluídos e pendentes de Programação II, Engenharia de Software I e Banco de Dados II, use exclusivamente a [matriz de avaliação](matriz-avaliacao.md).

## Metodologia proposta
Kanban no GitHub Projects, com colunas **Backlog → A fazer → Em desenvolvimento → Em revisão → Concluído**. Cada tarefa deve ter responsável, critério de aceite e issue vinculada; usar pull requests para revisão.

## Fases
| Fase | Entregas | Critério de pronto |
|---|---|---|
| 1. Requisitos | Escopo, RF/RNF, casos de uso | Revisado pelos 4 integrantes |
| 2. Modelagem | Modelo normalizado e dicionário | Tabelas e chaves coerentes |
| 3. Banco | Scripts, índices, views, procedures, triggers e perfis | Testes SQL reproduzíveis |
| 4. Backend | CRUD, autenticação, compra, biblioteca, JavaDoc | Endpoints e testes |
| 5. Frontend | Catálogo, formulários, administração, biblioteca | Integração funcional |
| 6. ES I | 5 tipos de diagramas e planejamento | Diagramas correspondem à implementação |
| 7. Entrega | README, artigo UNOESC/ABNT, capturas e ensaio | Checklist validado e revisado |

## Divisão de responsabilidades — registrada em 28/10/2026

A divisão abaixo foi **aceita nesta conversa de planejamento**. As atividades já associadas à equipe foram informadas pelo responsável pelo acompanhamento; as próximas entregas são uma distribuição **proposta e aprovada para organizar o trabalho futuro**, não uma declaração de que todos já as executaram ou que a equipe inteira ratificou a distribuição individualmente.

| Integrante | Frente já atribuída | Próximas responsabilidades acordadas |
|---|---|---|
| **Gabriel Klein** | README e diagramas UML | Revisar a coerência dos cinco diagramas com o sistema entregue, manter a documentação organizada e revisar visualmente o frontend |
| **Alex De Bortoli** | Trabalho acadêmico no formato UNOESC/ABNT, junto de Guilherme | Redigir introdução, objetivos, metodologia e referências do artigo; desenvolver a estrutura das telas e os estilos HTML/CSS do frontend |
| **Guilherme Bertol** | Trabalho acadêmico no formato UNOESC/ABNT, junto de Alex | Redigir resultados, discussão e conclusão do artigo; conectar as telas à API por JavaScript |
| **Pedro Belloli** | Backend Java e banco de dados PostgreSQL | Manter os testes das funcionalidades, apoiar a integração do frontend com a API e o banco, e auxiliar na resolução de problemas técnicos |

**Responsabilidades comuns:** revisar o sistema integrado, validar a entrega acadêmica, conferir as evidências e preparar a apresentação individual. As atividades futuras ficam sujeitas à disponibilidade, ao conhecimento técnico e aos ajustes combinados pela equipe. Não foram atribuídos prazos fictícios.

## Como trabalhar em equipe

- Registrar decisões e mudanças de escopo nos canais realmente usados pela equipe; usar issues e pull requests **se** o fluxo GitHub for adotado.
- Manter o acompanhamento de status exclusivamente na [matriz de avaliação](matriz-avaliacao.md).
- Não publicar credenciais, arquivos `.env` reais nem backups com dados privados.
- Testar scripts primeiro em banco de desenvolvimento.
- Marcar entregas como concluídas somente após a conferência.


## Tarefas para organizar no quadro

A lista abaixo é um **backlog proposto**, não prova de que um quadro já está em uso. A divisão geral de responsabilidades está registrada acima; os responsáveis por cada tarefa específica, os prazos e as movimentações devem ser confirmados e registrados conforme o trabalho real. Tarefas de código são apenas descritas aqui.

| Atividade prevista | Frente responsável | Critério de aceite |
|---|---|---|
| Confirmar o método de acompanhamento e registrar tarefas e prazos | Equipe | Método realmente usado, tarefas, responsáveis e prazos documentados |
| Conferir casos de uso, requisitos e cinco diagramas UML | Gabriel, com revisão da equipe | Modelos coerentes com os fluxos da entrega e eventuais diferenças registradas |
| Manter diagrama de classes coerente com o backend | Gabriel, com suporte técnico de Pedro | SVG e PlantUML reproduzem as classes Java existentes |
| Produzir HTML/CSS das telas previstas | Alex | Telas prontas para utilização e integração |
| Integrar frontend com a API por JavaScript | Guilherme, com suporte de Pedro | Fluxos entre interface, API e PostgreSQL testáveis |
| Preparar artigo no formato UNOESC/ABNT | Alex e Guilherme | Introdução, metodologia, resultados, conclusão e referências revisados |
| Verificar backend, banco de dados e testes de integração | Pedro, com colaboração da equipe | Cenários funcionais e de erro registrados |
| Reunir evidências de planejamento e versionamento | Equipe, com apoio documental de Gabriel | Registros reais e links verificáveis, sem inventar quadro ou reuniões |
| Preparar a apresentação oral individual | Cada integrante | Cada integrante explica sua contribuição, os diagramas e a situação do projeto |

### Registro de cada tarefa

Ao abrir uma tarefa no quadro, registrar **descrição**, **responsável**, **prazo**, **critério de aceite** e links para arquivos ou evidências. Mover o cartão conforme o trabalho real: Backlog, A fazer, Em desenvolvimento, Em revisão e Concluído. Não marcar como concluída antes da conferência.

## Pontos de revisão para Engenharia de Software I

Esses pontos orientam a conferência documental; seu **status** é registrado somente na [matriz de avaliação](matriz-avaliacao.md).

- Relacionar os casos de uso aos requisitos e confirmar os atores e fluxos.
- Conferir os diagramas de sequência e atividades com o fluxo efetivamente entregue, mantendo explícito o que for planejado.
- Conferir os estados e transições do pedido com as regras e a implementação.
- Atualizar o diagrama de classes para representar as classes Java atualmente existentes e distingui-las das propostas.
- Registrar o uso real do planejamento, com responsáveis e evolução das tarefas.
- Consultar o histórico de commits como evidência de versionamento.
- Preparar e ensaiar a apresentação oral individual prevista no enunciado.

## Histórico verificável de trabalho da equipe

A metodologia Kanban segue **proposta** no início deste documento. Para comprovar as etapas realmente desenvolvidas, o repositório mantém o histórico de commits de código e documentação:

| Período | Entrega documentada no repositório | Evidência |
|---|---|---|
| 20/10/2026 | Modelo físico, testes de permissões e regras do PostgreSQL, backup e restore | [Histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [evidências BDII](evidencias/BDII/README.md) |
| 21/10/2026 | Elaboração de diagramas de casos de uso, sequência, atividades, estados e classes | [Fontes PlantUML](uml/) · [documentação UML](diagrama-classes.md) · histórico de commits |
| 27–28/10/2026 | Backend Java, testes JUnit, geração de JavaDoc, revisão de documentação e evidências extras | [Backend](../backend/) · [plano de testes](plano-testes.md) · [evidências](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |

**O que isso prova:** houve etapas de trabalho com artefatos e versionamento verificáveis; agora também há uma divisão nominal das frentes e próximas tarefas registrada neste documento. **O que ainda não prova:** execução efetiva de Kanban com cartões movimentados, atribuições registradas no quadro, prazos cumpridos ou reuniões de acompanhamento. Não foram localizadas issues e pull requests no repositório durante a conferência anterior; não se deve inventá-las para cumprir a rubrica.

Para demonstrar a metodologia exigida pela professora, a equipe deve documentar apenas fatos sobre **como organizou, priorizou e acompanhou as tarefas ao longo do trabalho**, incluindo evidências de um quadro, mensagens de coordenação, registros de reuniões ou movimentações, caso existam. A **divisão nominal já foi registrada** acima; ainda falta evidência da aplicação do método, e a metodologia deve refletir o que realmente for utilizado. O progresso oficial continua registrado apenas na [matriz de avaliação](matriz-avaliacao.md).

## Roteiro para apresentação oral

1. Apresentar o problema, o público e a proposta do KODA.
2. Explicar os requisitos e os atores no diagrama de casos de uso.
3. Percorrer a compra nos diagramas de sequência e atividades e explicar os estados do pedido.
4. Apresentar as classes implementadas e identificar as planejadas.
5. Mostrar como a equipe planejou as atividades e utilizou Git e GitHub.
6. Demonstrar somente funcionalidades executadas e explicar as limitações e próximos passos.

O enunciado atribui nota individual à apresentação. A equipe deve confirmar com a professora o formato, o tempo e os critérios de avaliação.

## Convenção de commits
`docs: ...`, `feat: ...`, `fix: ...`, `test: ...`, `chore: ...`.
