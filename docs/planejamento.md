# Planejamento de atividades

Este documento registra as responsabilidades, o planejamento e as entregas do projeto. O [quadro Kanban do KODA](kanban.md) organiza as tarefas por situação e responsável. Para consultar os critérios concluídos e pendentes das três disciplinas, use exclusivamente a [matriz de avaliação](matriz-avaliacao.md).

## Metodologia de organização e acompanhamento

A equipe informou que **organizou e distribuiu as atividades pelo grupo de WhatsApp**, atribuindo frentes de trabalho aos integrantes. As responsabilidades e os resultados constam neste documento; o [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) e os arquivos publicados fornecem evidências das entregas. Não foram disponibilizadas capturas das conversas, portanto a utilização do WhatsApp é um **relato da equipe**, não uma comprovação direta do conteúdo das mensagens.

Em 08/11/2026, as atividades foram organizadas retrospectivamente em um **[Kanban documental no GitHub](kanban.md)**, com colunas **A fazer → Em andamento → Concluído**. O quadro retrata entregas realizadas e atividades restantes e passa a servir de acompanhamento atual; não se apresenta como um histórico de cartões movimentados desde o início do desenvolvimento.

## Fases
| Fase | Entregas | Critério de pronto |
|---|---|---|
| 1. Requisitos | Escopo, RF/RNF, casos de uso | Revisado pelos 4 integrantes |
| 2. Modelagem | Modelo normalizado e dicionário | Tabelas e chaves coerentes |
| 3. Banco | Scripts, índices, views, procedures, triggers e perfis | Testes SQL reproduzíveis |
| 4. Backend | Consultas de jogos, cadastro, JWT, pedidos, pagamento, biblioteca e JavaDoc | Endpoints implementados e testes registrados; **inclui cadastro e desativação lógica de jogos por ADMIN, não um CRUD completo** |
| 5. Interface | React com catálogo, capas, cadastro/login, carrinho, pedidos, boleto fictício, biblioteca e perfil | Catálogo e fluxos consumindo API Java/PostgreSQL; equipe relatou validação local de compra, biblioteca e auditoria com `koda_api` em 11/11/2026 |
| 6. ES I | 5 tipos de diagramas e planejamento | Diagramas correspondem à implementação |
| 7. Entrega | README, artigo UNOESC/ABNT, capturas e ensaio | Checklist validado e revisado |

## Divisão de responsabilidades — registrada em 28/10/2026 e complementada em 03/11/2026

A divisão inicial foi registrada em 28/10/2026. Em 03/11/2026 foi confirmado, por commit e teste local relatado pela equipe, que **Gabriel desenvolveu a interface React** e que o catálogo foi executado com a API Java e o PostgreSQL. A tabela distingue contribuições já relatadas das atividades futuras sugeridas: não é prova de uso de um quadro Kanban nem de validação individual por cada integrante.

| Integrante | Contribuição informada / evidenciada | Próxima atividade sugerida |
|---|---|---|
| **Gabriel Klein** | README, diagramas UML e [frontend React](../frontend%20koda/) (commit de 03/11/2026 na branch original `frontend-gabriel`) | Revisar a coerência dos diagramas com a demonstração final e conferir o visual da interface |
| **Alex De Bortoli** | Trabalho acadêmico UNOESC/ABNT, em conjunto com Guilherme | Consolidar introdução, objetivos, metodologia e referências do artigo |
| **Guilherme Bertol** | Trabalho acadêmico UNOESC/ABNT, em conjunto com Alex | Consolidar resultados, discussão, conclusão e evidências do artigo |
| **Pedro Belloli** | Backend Java e banco PostgreSQL; execução local da API e do catálogo integrado relatada em 03/11/2026 | Conferir a demonstração do catálogo real e apoiar os testes finais, se necessários |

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
| Conferir casos de uso, requisitos e cinco diagramas UML | Gabriel, com revisão da equipe | Modelos coerentes com os fluxos da entrega e eventuais diferenças registradas |
| Manter diagrama de classes coerente com o backend | Gabriel, com suporte técnico de Pedro | SVG e PlantUML reproduzem as classes Java existentes |
| Demonstrar a interface React atual | Gabriel (interface), Pedro (API e banco) | Seis jogos reais, capas, conta, carrinho, pedidos, boleto simulado e biblioteca conectados à API; resultados reais da equipe sem inventar novas capturas |
| Conferir o escopo final dos requisitos com a implementação | Equipe, conforme disponibilidade | RF09 descrito como verificação de acesso ADMIN e RF10 como consultas SQL; demais funcionalidades descritas conforme o código |
| Preparar artigo no formato UNOESC/ABNT | Alex e Guilherme | Introdução, metodologia, resultados, conclusão e referências revisados |
| Verificar backend, banco de dados e testes de integração | Pedro, com colaboração da equipe | Cenários funcionais e de erro registrados |
| Reunir evidências de planejamento e versionamento | Equipe, com apoio documental de Gabriel | Registros reais e links verificáveis, sem inventar quadro ou reuniões |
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

## Histórico verificável de trabalho da equipe

O [Kanban atual](kanban.md) reúne as entregas e atividades pendentes com base neste histórico; para identificar a evolução que pode ser verificada independentemente, o repositório mantém os commits de código e documentação:

| Período | Entrega documentada no repositório | Evidência |
|---|---|---|
| 20/10/2026 | Modelo físico, testes de permissões e regras do PostgreSQL, backup e restore | [Histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [evidências BDII](evidencias/BDII/README.md) |
| 21/10/2026 | Elaboração de diagramas de casos de uso, sequência, atividades, estados e classes | [Fontes PlantUML](uml/) · [documentação UML](diagrama-classes.md) · histórico de commits |
| 27–28/10/2026 | Backend Java, testes JUnit, geração de JavaDoc, revisão de documentação e evidências extras | [Backend](../backend/) · [plano de testes](plano-testes.md) · [evidências](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| 03/11/2026 | Gabriel publicou interface React; equipe demonstrou localmente catálogo com seis jogos reais e capas via Spring Boot/PostgreSQL; interface incorporada à `main` e publicada na pasta `frontend koda` | [Interface React](../frontend%20koda/) · [print com capas](evidencias/koda_1200_20.webp) · [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) |
| 09/11/2026 | Frontend ampliado com cadastro/login, carrinho, pedidos, boleto ilustrativo, pagamento fictício, biblioteca e edição de perfil; capas e descrições novas publicadas no GitHub e conferidas no PostgreSQL local; equipe relatou testes positivos da interface | [Frontend](../frontend%20koda/) · [requisitos](requisitos.md) · [plano de testes](plano-testes.md) · [atualização SQL](../sql/12_capas_descricoes_jogos.sql) |

**O que isso comprova:** entregas reais, versionamento e divisão de responsabilidades. A equipe também relatou organização pelo WhatsApp, sem fornecer prints. O Kanban publicado em 08/11/2026 é um registro atual e retrospectivo; ele não demonstra movimentação histórica de cartões, prazos cumpridos ou reuniões não documentadas. Esses acontecimentos não são inventados.

A metodologia fica documentada pela **divisão de tarefas informada, pelo uso relatado do WhatsApp, pelo histórico de entregas e pelo quadro Kanban atual**. A eventual atribuição de nota e a suficiência das evidências cabem à professora. O progresso oficial dos critérios continua registrado apenas na [matriz de avaliação](matriz-avaliacao.md).

## Revisão documental de escopo (05/11/2026)

Em 05/11/2026, a equipe relatou a orientação de que **uma interface simples seria aceitável**, com foco no backend. Em 09/11/2026, entretanto, a interface foi ampliada voluntariamente para exibir cadastro, login, carrinho, pedidos, boleto demonstrativo, pagamento fictício, biblioteca e edição de perfil. Os [requisitos](requisitos.md) registram os fluxos implementados: **RF09 corresponde à verificação ADMIN** e **RF10 aos relatórios SQL**, sem CRUD administrativo de jogos ou tela de relatórios. O histórico e as responsabilidades não devem ser reescritos retroativamente; o acompanhamento visual está no [Kanban](kanban.md).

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
