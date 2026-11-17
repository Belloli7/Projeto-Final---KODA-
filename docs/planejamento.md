# Planejamento de atividades

Este documento registra as responsabilidades, o planejamento e as entregas do projeto. O [quadro Kanban do KODA](kanban.md) organiza as tarefas por situação e responsável. Para consultar os critérios concluídos e pendentes das três disciplinas, use exclusivamente a [matriz de avaliação](matriz-avaliacao.md).

## Metodologia de organização e acompanhamento

Organizamos e distribuímos as atividades do projeto por meio de um grupo no WhatsApp, que utilizamos como principal ferramenta de comunicação entre os integrantes. Por esse canal, definimos as responsabilidades de cada membro, dividimos as etapas de desenvolvimento, compartilhamos informações e acompanhamos o andamento das tarefas.

Durante o desenvolvimento do projeto, utilizamos o grupo para esclarecer dúvidas, discutir decisões e alinhar as atividades, buscando manter todos os integrantes informados sobre o progresso do trabalho.

O GitHub armazena código e documentação, enquanto o [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) permite verificar o versionamento dos artefatos.

O [quadro Kanban](kanban.md) apresenta as colunas **A fazer → Em andamento → Concluído**, reunindo entregas e tarefas pendentes; não representa uma cronologia completa das movimentações.

## Fases
| Fase | Entregas | Critério de pronto |
|---|---|---|
| 1. Requisitos | Escopo, RF/RNF, casos de uso | Revisado pelos 4 integrantes |
| 2. Modelagem | Modelo normalizado e dicionário | Tabelas e chaves coerentes |
| 3. Banco | Scripts, índices, views, procedures, triggers e perfis | Testes SQL reproduzíveis |
| 4. Backend | Consultas de jogos, cadastro, JWT, pedidos, pagamento, biblioteca e JavaDoc | Endpoints implementados e testes registrados; **inclui cadastro, consulta, edição e desativação lógica de jogos por ADMIN, sem exclusão física** |
| 5. Interface | React com catálogo, capas, cadastro/login, carrinho, pedidos, boleto/PIX demonstrativos, cancelamento, biblioteca, perfil e gestão ADMIN | Fluxos integrados à API Java/PostgreSQL; resultados no [plano de testes](plano-testes.md) |
| 6. ES I | 5 tipos de diagramas e planejamento | Diagramas correspondem à implementação |
| 7. Entrega | README, artigo UNOESC/ABNT, capturas e ensaio | Checklist validado e revisado |

## Divisão de responsabilidades

A divisão identifica as frentes de trabalho, sem atribuir autoria exclusiva de arquivos ou commits. O versionamento está disponível no [GitHub](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/).

| Integrante | Responsabilidades no projeto | Próxima atividade planejada |
|---|---|---|
| **Gabriel Klein** | [Frontend React](../frontend%20koda/) e backend Java | Revisar a interface, os endpoints e a integração entre frontend e backend |
| **Pedro Belloli** | [Banco de dados PostgreSQL](../sql/) e backend Java | Apoiar testes SQL, persistência e validações de integração |
| **Alex De Bortoli** | Artigo acadêmico UNOESC/ABNT, diagramas UML e [README](../README.md) | Revisar os diagramas, o texto acadêmico e o README em conjunto com Guilherme |
| **Guilherme Bertol** | Artigo acadêmico UNOESC/ABNT, diagramas UML e [README](../README.md) | Consolidar o artigo, conferir os diagramas e revisar o README |

**Responsabilidades comuns:** revisar o sistema integrado, validar a entrega acadêmica, conferir as evidências e preparar a apresentação individual. As atividades futuras ficam sujeitas à disponibilidade, ao conhecimento técnico e aos ajustes combinados pela equipe. Não foram atribuídos prazos fictícios.

## Como trabalhar em equipe

- Registrar decisões e mudanças de escopo nos canais realmente usados pela equipe; usar issues e pull requests **se** o fluxo GitHub for adotado.
- Manter o acompanhamento de status exclusivamente na [matriz de avaliação](matriz-avaliacao.md).
- Não publicar credenciais, arquivos `.env` reais nem backups com dados privados.
- Testar scripts primeiro em banco de desenvolvimento.
- Marcar entregas como concluídas somente após a conferência.


## Tarefas para organizar no quadro

Esta tabela registra atividades previstas e critérios de aceite. O [quadro Kanban](kanban.md) apresenta as tarefas, os responsáveis, seus estados atuais e as evidências disponíveis. As datas e movimentações anteriores à criação do quadro não foram reconstruídas artificialmente.

| Atividade prevista | Frente responsável | Critério de aceite |
|---|---|---|
| Confirmar o método de acompanhamento e registrar tarefas e prazos | Equipe | Método realmente usado, tarefas, responsáveis e prazos documentados |
| Conferir casos de uso, requisitos e cinco diagramas UML | Alex e Guilherme, com revisão da equipe | Modelos coerentes com os fluxos da entrega e eventuais diferenças registradas |
| Manter diagrama de classes coerente com o backend | Alex e Guilherme, com suporte técnico de Gabriel e Pedro | SVG e PlantUML reproduzem as classes Java existentes |
| Demonstrar a interface React atual | Gabriel (frontend e backend), Pedro (backend e banco) | Seis jogos reais, capas, conta, carrinho, pedidos, boleto simulado e biblioteca conectados à API; resultados reais da equipe sem inventar novas capturas |
| Conferir o escopo final dos requisitos com a implementação | Equipe, conforme disponibilidade | RF09 descrito como verificação de acesso ADMIN e RF10 como consultas SQL; demais funcionalidades descritas conforme o código |
| Preparar artigo no formato UNOESC/ABNT | Alex e Guilherme | Introdução, metodologia, resultados, conclusão e referências revisados |
| Verificar backend, banco de dados e testes de integração | Gabriel e Pedro | Cenários funcionais e de erro registrados |
| Reunir evidências de planejamento e versionamento | Equipe, com organização do README por Alex e Guilherme | Registros reais e links verificáveis, sem inventar quadro ou reuniões |
| Preparar a apresentação oral individual | Cada integrante | Cada integrante explica sua contribuição, os diagramas e a situação do projeto |

### Registro de cada tarefa

Para tarefas novas ou ainda abertas, registrar **descrição**, **responsável**, **critério de aceite** e links para arquivos ou evidências. Informar prazo apenas quando tiver sido combinado pela equipe. Atualizar os cartões entre **A fazer**, **Em andamento** e **Concluído**, conforme a evolução real do trabalho.

## Pontos de revisão para Engenharia de Software I

Esses pontos orientam a conferência documental; seu **status** é registrado somente na [matriz de avaliação](matriz-avaliacao.md).

- Relacionar os casos de uso aos requisitos e confirmar os atores e fluxos.
- Conferir os diagramas de sequência e atividades com os endpoints reais de criação de pedido e pagamento, representados separadamente na API.
- Conferir os estados e transições do pedido com as regras e a implementação.
- Atualizar o diagrama de classes para representar as classes Java atualmente existentes e distingui-las das propostas.
- Registrar o uso real do planejamento, com responsáveis e evolução das tarefas.
- Consultar o histórico de commits como evidência de versionamento.
- Preparar e ensaiar a apresentação oral individual prevista no enunciado.

## Evidências do planejamento e das entregas

A organização das atividades está documentada no [Kanban](kanban.md) e na [matriz de avaliação](matriz-avaliacao.md). Os artefatos publicados podem ser consultados no [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/), [backend](../backend/), [frontend](../frontend%20koda/), [diagramas UML](uml/) e [plano de testes](plano-testes.md). A comunicação de organização é feita por WhatsApp; conversas privadas não são apresentadas como evidências no GitHub. A avaliação formal cabe aos professores.

## Roteiro para apresentação oral

1. Apresentar o problema, o público e a proposta do KODA.
2. Explicar os requisitos e os atores no diagrama de casos de uso.
3. Percorrer a compra nos diagramas de sequência e atividades e explicar os estados do pedido.
4. Apresentar as principais classes implementadas, explicando seus relacionamentos e a aplicação dos conceitos de encapsulamento, herança e polimorfismo.
5. Apresentar a metodologia de planejamento e o versionamento das atividades em Git e GitHub.
6. Demonstrar somente funcionalidades executadas e explicar as limitações e próximos passos.

O enunciado atribui nota individual à apresentação. Precisamos confirmar com a professora o formato, o tempo e os critérios de avaliação.

## Convenção de commits
`docs: ...`, `feat: ...`, `fix: ...`, `test: ...`, `chore: ...`.
