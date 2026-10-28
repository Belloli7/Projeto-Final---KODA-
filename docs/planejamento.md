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

## Como trabalhar em equipe
- **Alex, Gabriel, Guilherme e Pedro:** divisão de responsabilidades a ser definida em reunião.
- Registrar decisões em issues.
- Não publicar credenciais, arquivos .env nem backups com dados.
- Testar scripts primeiro em banco de desenvolvimento.
- Marcar somente entregas efetivamente validadas como concluídas.


## Tarefas para organizar no quadro

A lista abaixo é um **backlog proposto**, não prova de que um quadro já está em uso. Responsáveis, prazos e movimentações devem ser definidos e registrados pela equipe. Tarefas de código são apenas descritas aqui.

| Tarefa proposta | Responsável a definir | Critério de aceite |
|---|---|---|
| Criar ou organizar o quadro Kanban e registrar as tarefas | A definir | Quadro acessível à equipe, com colunas e tarefas registradas |
| Distribuir atividades e definir prazos | A definir | Cada tarefa acordada possui responsável e prazo registrado |
| Revisar casos de uso com os requisitos | A definir | Atores e fluxos coerentes com o escopo acordado; diferenças registradas |
| Revisar sequência e atividades da compra | A definir | Modelos distinguem fluxo planejado do fluxo efetivamente implementado |
| Revisar estados do pedido | A definir | Transições e regras documentadas correspondem às regras adotadas |
| Atualizar diagrama de classes | A definir | Classes existentes e planejadas identificadas e conferidas com o código da entrega |
| Registrar evidências de planejamento e versionamento | A definir | Links ou capturas reais do quadro e histórico de alterações disponíveis |
| Preparar artigo e telas reais | A definir | Modelo oficial UNOESC aplicado e resultados e imagens verificáveis incluídos |
| Preparar apresentação individual | A definir | Cada integrante explica sua contribuição, diagramas e situação do projeto |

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
