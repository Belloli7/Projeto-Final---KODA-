# Planejamento de atividades

Este documento registra as responsabilidades, o planejamento e as entregas do projeto. O [quadro Kanban do KODA](kanban.md) organiza as tarefas por situação e responsável. Para consultar os critérios concluídos e pendentes das três disciplinas, use exclusivamente a [matriz de avaliação](matriz-avaliacao.md).

## Metodologia de organização e acompanhamento

Organizamos e distribuímos as atividades do projeto por meio de um grupo no WhatsApp, que utilizamos como principal ferramenta de comunicação entre os integrantes. Por esse canal, definimos as responsabilidades de cada membro, dividimos as etapas de desenvolvimento, compartilhamos informações e acompanhamos o andamento das tarefas.

Durante o desenvolvimento do projeto, utilizamos o grupo para esclarecer dúvidas, discutir decisões e alinhar as atividades, buscando manter todos os integrantes informados sobre o progresso do trabalho.

Além disso, utilizamos o GitHub para armazenar os arquivos do projeto e registrar as alterações realizadas. O [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) permite acompanhar as atualizações feitas ao longo do desenvolvimento, enquanto os arquivos publicados apresentam os resultados do trabalho realizado pela equipe.

Para visualizar as atividades, organizamos o [quadro Kanban](kanban.md) em 08/11/2026, com as colunas **A fazer → Em andamento → Concluído**. O quadro reúne as entregas já realizadas e as tarefas restantes, servindo de apoio ao acompanhamento final do projeto. Como foi estruturado após o início do desenvolvimento, não representa movimentações dos cartões desde as primeiras etapas.

## Fases
| Fase | Entregas | Critério de pronto |
|---|---|---|
| 1. Requisitos | Escopo, RF/RNF, casos de uso | Revisado pelos 4 integrantes |
| 2. Modelagem | Modelo normalizado e dicionário | Tabelas e chaves coerentes |
| 3. Banco | Scripts, índices, views, procedures, triggers e perfis | Testes SQL reproduzíveis |
| 4. Backend | Consultas de jogos, cadastro, JWT, pedidos, pagamento, biblioteca e JavaDoc | Endpoints implementados e testes registrados; **inclui cadastro, consulta, edição e desativação lógica de jogos por ADMIN, sem exclusão física** |
| 5. Interface | React com catálogo, capas, cadastro/login, carrinho, pedidos, boleto/PIX demonstrativos, cancelamento, biblioteca, perfil e gestão ADMIN | Fluxos consumindo API Java/PostgreSQL; registramos compra, biblioteca e auditoria com `koda_api` em 11/11/2026 |
| 6. ES I | 5 tipos de diagramas e planejamento | Diagramas correspondem à implementação |
| 7. Entrega | README, artigo UNOESC/ABNT, capturas e ensaio | Checklist validado e revisado |

## Divisão de responsabilidades — atualização de 11/11/2026

Atualizamos nossa divisão de responsabilidades em 11/11/2026, substituindo as atribuições anteriores. Essa divisão indica as frentes de trabalho de cada integrante, sem atribuir autoria exclusiva de arquivos ou commits. Mantemos o histórico de entregas como registro separado: Gabriel publicou a interface React na branch `frontend-gabriel` em 03/11/2026, e demonstramos localmente a integração do catálogo com Java e PostgreSQL.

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

## Histórico verificável de trabalho da equipe

O [Kanban atual](kanban.md) reúne as entregas e atividades pendentes com base neste histórico; para identificar a evolução que pode ser verificada independentemente, o repositório mantém os commits de código e documentação:

| Período | Entrega documentada no repositório | Evidência |
|---|---|---|
| 20/10/2026 | Modelo físico, testes de permissões e regras do PostgreSQL, backup e restore | [Histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) · [evidências BDII](evidencias/BDII/README.md) |
| 21/10/2026 | Elaboração de diagramas de casos de uso, sequência, atividades, estados e classes | [Fontes PlantUML](uml/) · [documentação UML](diagrama-classes.md) · histórico de commits |
| 27–28/10/2026 | Backend Java, testes JUnit, geração de JavaDoc, revisão de documentação e evidências extras | [Backend](../backend/) · [plano de testes](plano-testes.md) · [evidências](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| 03/11/2026 | Gabriel publicou interface React; demonstramos localmente o catálogo com seis jogos reais e capas via Spring Boot/PostgreSQL; interface incorporada à `main` e publicada na pasta `frontend koda` | [Interface React](../frontend%20koda/) · [print com capas](evidencias/koda_1200_20.webp) · [histórico de commits](https://github.com/Belloli7/Projeto-Final---KODA-/commits/main/) |
| 09/11/2026 | Frontend ampliado com cadastro/login, carrinho, pedidos, boleto ilustrativo, pagamento fictício, biblioteca e edição de perfil; capas e descrições novas publicadas no GitHub e conferidas no PostgreSQL local; registramos testes positivos da interface | [Frontend](../frontend%20koda/) · [requisitos](requisitos.md) · [plano de testes](plano-testes.md) · [atualização SQL](../sql/12_capas_descricoes_jogos.sql) |
| 10–11/11/2026 | Ampliação do painel ADMIN, PIX demonstrativo e cancelamento; revisões de requisitos/UML, testes Maven aprovados, migrações de permissões, auditoria com `koda_api` e conferência local das 48 colunas | [Requisitos](requisitos.md) · [plano de testes](plano-testes.md) · [modelo relacional](modelo-relacional.md) |
| 11/11/2026 | Publicação de oito capturas atuais do catálogo, carrinho, pedidos, pagamentos demonstrativos, biblioteca e painel ADMIN | [Galeria da interface](evidencias/koda-interface-2026-11-11/README.md) |

**O que podemos comprovar:** os arquivos e commits registram entregas e versionamento. Utilizamos o WhatsApp para organizar as atividades, mas não incluímos capturas das conversas neste repositório. Criamos o Kanban em 08/11/2026 para representar a situação das tarefas naquela data e acompanhar as etapas seguintes; por isso, não o apresentamos como histórico de movimentações anteriores, prazos cumpridos ou reuniões que não documentamos.

Documentamos nossa metodologia com a **divisão de tarefas, a comunicação pelo WhatsApp, o histórico de entregas e o quadro Kanban atual**. As evidências publicadas demonstram as entregas; as mensagens do grupo não foram anexadas. A avaliação e a atribuição de nota cabem à professora. Registramos o progresso dos critérios exclusivamente na [matriz de avaliação](matriz-avaliacao.md).

## Revisão documental de escopo (05/11/2026)

Em 05/11/2026, recebemos a orientação de que **uma interface simples seria aceitável**, com foco no backend. Em 09/11/2026, ampliamos voluntariamente a interface para exibir cadastro, login, carrinho, pedidos, boleto demonstrativo, pagamento fictício, biblioteca e edição de perfil. Os [requisitos](requisitos.md) registram os fluxos implementados: **RF09 corresponde à verificação ADMIN** e **RF10 aos relatórios SQL**, com **cadastro, edição e desativação lógica de jogos pelo ADMIN (RF14)** após ampliação de 16/11/2026, e sem tela de relatórios SQL. O histórico e as responsabilidades não devem ser reescritos retroativamente; o acompanhamento visual está no [Kanban](kanban.md).

## Roteiro para apresentação oral

1. Apresentar o problema, o público e a proposta do KODA.
2. Explicar os requisitos e os atores no diagrama de casos de uso.
3. Percorrer a compra nos diagramas de sequência e atividades e explicar os estados do pedido.
4. Apresentar as principais classes implementadas, explicando seus relacionamentos e a aplicação dos conceitos de encapsulamento, herança e polimorfismo.
5. Mostrar como a equipe planejou as atividades e utilizou Git e GitHub.
6. Demonstrar somente funcionalidades executadas e explicar as limitações e próximos passos.

O enunciado atribui nota individual à apresentação. Precisamos confirmar com a professora o formato, o tempo e os critérios de avaliação.

## Convenção de commits
`docs: ...`, `feat: ...`, `fix: ...`, `test: ...`, `chore: ...`.
