# Plano de testes e evidências — KODA

Este plano reúne testes Java, API, React e PostgreSQL. Os resultados são registros de execução local; não representam nova execução independente. Capturas ilustram estados específicos e não substituem os logs de cada endpoint. Os códigos PII, BDII e ESI da coluna de rastreabilidade são identificadores internos de organização do projeto; não substituem nem afirmam reproduzir integralmente a rubrica oficial das disciplinas, que deve ser conferida nos enunciados e com os docentes.

## Testes Maven e JavaDoc

Após a substituição textual do nickname de exemplo em `UsuarioServiceApelidoTest`, a suíte Maven foi reexecutada no Eclipse em **20/11/2026**: **24 testes executados, 0 falhas, 0 erros, 0 ignorados e BUILD SUCCESS**. A captura da saída foi apresentada na revisão do projeto; o log integral ainda não está anexado ao repositório. A composição documentada da suíte é `UsuarioPooTest` (3), `UsuarioTest` (2), `JogoServiceAdminTest` (9), `PedidoServiceCancelamentoTest` (3) e `UsuarioServiceApelidoTest` (7). O JavaDoc foi gerado em `backend/target/reports/apidocs/` e [publicado](../backend/docs/javadoc/index.html), incluindo `editarJogo`, no [commit `f851e97`](https://github.com/Belloli7/Projeto-Final---KODA-/commit/f851e97fe02f2ce2d12a867cc97d79102b0c8f21).

## Testes integrados e limites das evidências

A [galeria da interface](evidencias/koda-interface-2026-11-11/README.md) mostra catálogo, carrinho, pedidos, pagamentos fictícios, biblioteca e ADMIN. Os resultados locais documentados incluem autenticação ADMIN/CLIENTE, compra simulada com `koda_api`, pedido `PAGO`, biblioteca liberada e auditoria do pagamento de teste 15 com INSERT/PENDENTE e UPDATE/APROVADO. A migração 15 retornou `true, true, true, false, true, true`.

Para o editor ADMIN (`PUT /api/admin/jogos/{id}`), a [migração SQL 16](../sql/16_edicao_jogos.sql) foi aplicada e as seis verificações de privilégios ADMIN registradas retornaram `true`. Em 20/11/2026, a edição de preço do jogo Noite no Farol (ID 4) foi comprovada com `PUT /api/admin/jogos/4`, resposta `200 OK`, payload/preço de R$ 40,90 e retorno da API com o valor atualizado. A consulta SQL confirmou `jogo.preco = 40.90` enquanto os itens históricos 8, 26 e 62 permaneceram em R$ 39,90. Depois, o preço do catálogo foi restaurado a R$ 39,90 e uma nova consulta confirmou os três valores históricos intactos. O [registro detalhado](evidencias/edicao-admin-preco.md) documenta a execução. As capturas foram apresentadas durante a validação, mas ainda não estão anexadas ao repositório. O teste cobre um cenário positivo de edição de preço, não todos os campos nem cenários negativos.

O banco possui nove tabelas e **48 colunas**. Os nove testes físicos de [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql) foram reexecutados no DBeaver em **20/11/2026**, já sobre o esquema atual de 48 colunas. Os testes 1–3 e 5–8 retornaram zero divergências; o teste 4 apresentou `OK` para 9 PK, 9 FK, 7 UNIQUE e 10 CHECK; e o teste 9 listou as dez expressões CHECK esperadas, conferidas com `sql/01_tabelas.sql`. O backup foi restaurado em `koda_restauracao` com objetos conferidos; o log integral não foi anexado.

## Como registrar uma execução
Para cada caso anotar: identificação, responsável, pré-condições, dados fictícios usados, comandos/passos, resultado esperado, observado e captura/log. Nunca incluir senhas nem dados pessoais reais.

| ID | Verificação | Esperado | Rubrica associada | Resultado |
|:--:|---|---|---|:--:|
| T01 | Cadastro/login e controle de acesso | Cadastro válido, e-mail repetido rejeitado e área admin protegida | PII-01, RNF05/06 | 🟡 Login ADMIN/CLIENTE e bloqueios HTTP 401/403 registrados; teste específico de cadastro com e-mail duplicado não está individualizado nas evidências |
| T02 | Catálogo, busca e detalhes | Consulta válida e erro de jogo inexistente | PII-01/05 | 🟡 Catálogo e `GET /api/jogos` demonstrados; sem evidência específica do cenário de identificador inexistente. Responsividade/acessibilidade é tratada separadamente como melhoria complementar em T11 |
| T03 | Carrinho e pedido | Um ou mais itens, total consistente, preço histórico preservado | PII-01, BDII-03 | ✅ Fluxo positivo de carrinho/pedido testado localmente; [capturas atuais](evidencias/koda-interface-2026-11-11/README.md) mostram carrinho e pedidos, e testes SQL documentam persistência. Outros casos de erro são complementares |
| T04 | Confirmar pagamento | Procedure aprova pendente, recusa duplicados e libera biblioteca | BDII-05/06 | ✅ Fluxos principais e testes negativos documentados: pedido 1 PAGO/APROVADO com biblioteca liberada, pedido 2 CANCELADO, IDs inexistentes bloqueados, cancelamento de pago negado e confirmação repetida recusada; cenários integrados adicionais podem complementar a cobertura |
| T05 | Auditar pagamentos | Registra INSERT/UPDATE e não permite adulteração pelo operador | BDII-04/05 | ✅ INSERT/UPDATE de pagamentos 1 e 2 confirmados; acesso direto do auditor a UPDATE pagamento negado no psql; não é teste de todos os caminhos da API |
| T06 | Relatórios | JOINs e VIEWs refletem pedidos pagos | BDII-02 | ✅ JOIN com 7 linhas, três VIEWs e 1 pedido pago/R$ 79,90 no cenário documentado |
| T07 | Constraints/índices | FK/UNIQUE/CHECK rejeitam dados inválidos | BDII-01/03 | ✅ Nove validações estruturais reexecutadas em 20/11/2026 no esquema de 48 colunas; sem divergências; contagens de PK/FK/UNIQUE/CHECK conferidas |
| T08 | Roles e privilégios | Perfis só executam ações permitidas | BDII-04 | ✅ 3 grupos/3 logins e verificações de catálogo; autenticação real dos três via psql, `SELECT current_user, current_database()` confirmado; leituras permitidas e ações negadas testadas com cada perfil (detalhes abaixo) |
| T09 | Backup e restauração | Dump criado e restaurado numa base separada | BDII-07 | ✅ Validação acadêmica do cenário: backup Custom restaurado em `koda_restauracao`; 6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 procedures confirmados por consultas; revisar log completo antes de declarar ausência de avisos |
| T10 | Testes Java e JavaDoc | Maven e JavaDoc | PII-02/03/04 | ✅ Reexecução em 20/11/2026: 24 testes, 0 falhas, 0 erros, 0 ignorados; `BUILD SUCCESS`; JavaDoc publicado |
| T11 | Verificação complementar de responsividade e acessibilidade | Navegação por teclado e adaptação a desktop/mobile | Melhoria complementar; não corresponde ao RNF07 tal como definido em `requisitos.md` | — Não executada nesta revisão; não tratada como critério oficial nem como impedimento da entrega sem previsão expressa no enunciado |
| T12 | Coerência documental | RF, UML, banco, artigo e README | ESI-01–07, BDII-08 | 🟡 README e `ARTIGO-KODA.md` foram conferidos e estão alinhados ao estado funcional, ao esquema de 48 colunas, aos 24 testes e à evidência da edição ADMIN; permanece a confirmação com o docente do modelo UNOESC/ABNT e da aceitação do README como relatório principal |
| T13 | Edição ADMIN e preservação do preço histórico | PUT altera o preço do catálogo; valores de `item_pedido` permanecem inalterados | PII-05, BDII-03 | ✅ `PUT /api/admin/jogos/4` retornou HTTP 200; preço R$ 39,90 → R$ 40,90 confirmado no PostgreSQL; itens 8, 26 e 62 permaneceram em R$ 39,90; preço do catálogo restaurado a R$ 39,90. [Registro](evidencias/edicao-admin-preco.md). Capturas ainda não anexadas ao repositório |

Comandos sugeridos, **não executados nem validados aqui**:

```bash
cd backend
mvn test
mvn javadoc:javadoc

# Na raiz do repositório, com PostgreSQL preparado
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
```


## Scripts SQL e validação do modelo

Os [scripts 08](../sql/08_relatorios.sql) e [09](../sql/09_testes.sql) separam consultas gerenciais e testes de restrições/privilégios. As chamadas de procedures e operações que modificam pedidos já existentes não devem ser repetidas apenas para produzir imagens. Em **20/11/2026**, o script `10_validar_modelo.sql` foi reexecutado no esquema atual de **48 colunas**: foram confirmadas 9 tabelas, 9 PKs, 9 FKs, 7 UNIQUE e 10 CHECKs, sem divergências nos testes estruturais. Consultar [modelo relacional](modelo-relacional.md) e [dicionário](dicionario-de-dados.md).

## Resultados locais do PostgreSQL

**Ambiente:** DBeaver e PostgreSQL `koda`. Os resultados abaixo refletem as operações locais documentadas e não uma nova execução dos testes.

**Cenário de compra fictícia:**
- Usuário fictício de teste com e-mail reservado `cliente.teste@koda.invalid` e marcador de senha sem autenticação válida.
- Criado pedido **ID 1**, status `ABERTO`, valor total **79,90**.
- Adicionado jogo **Nebula Drift** (ID 1) como item por **79,90**.
- Criado pagamento fictício **ID 1**, status `PENDENTE`.
- Trigger `tg_auditar_pagamento`: eventos INSERT (NULL → PENDENTE) e UPDATE (PENDENTE → APROVADO) registrados para o pagamento 1.
- `CALL sp_confirmar_pagamento(1)`: pedido `PAGO` e pagamento `APROVADO` confirmados no cenário de teste.
- Trigger `tg_liberar_biblioteca`: **Nebula Drift** identificado na biblioteca do cliente fictício por consulta com JOIN.
- Views `vw_faturamento_mensal`, `vw_jogos_mais_vendidos` e `vw_vendas_detalhadas`: resultados documentados de um pedido pago, jogo Nebula Drift e receita de R$ 79,90.

**Consultas executadas para o pedido 1 (resultados documentados):**

```sql
-- Confirmar o evento UPDATE que aprovou o pagamento.
SELECT operacao, status_anterior, status_novo
FROM auditoria_pagamento
WHERE pagamento_id = 1
ORDER BY id;

-- Validar faturamento após a compra.
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal
ORDER BY mes DESC;

-- Validar ranking de jogos após a compra.
SELECT jogo, unidades_vendidas, receita
FROM vw_jogos_mais_vendidos
ORDER BY unidades_vendidas DESC;
```

**Confirmação de pagamento inexistente:** o teste `CALL sp_confirmar_pagamento(-9999)` retornou `TESTE APROVADO: pagamento inexistente bloqueado!` e não alterou pagamentos válidos.

**Cancelamento de pedido inexistente:** o teste `CALL sp_cancelar_pedido(-9999)` retornou `TESTE APROVADO: pedido inexistente bloqueado!`, sem alterar pedidos válidos.

**Cancelamento de pedido pago:** o teste `CALL sp_cancelar_pedido(1)` retornou `TESTE APROVADO: cancelamento de pedido pago bloqueado!`.

**Confirmação repetida:** o teste `CALL sp_confirmar_pagamento(1)` retornou `TESTE APROVADO: confirmação repetida bloqueada!`.

**Cenário de cancelamento fictício:**
- Criado pedido **ID 2**, com **Pixel Valley** (jogo ID 5) e valor **R$ 49,90**.
- Inserido pagamento pendente vinculado ao pedido 2.
- Execução de `CALL sp_cancelar_pedido(2)`: pedido e pagamento registrados no status `CANCELADO`.
- Consulta à auditoria do pagamento do pedido 2 mostrou `INSERT` (NULL → PENDENTE) e `UPDATE` (PENDENTE → CANCELADO).
- Após o cancelamento, a consulta à view `vw_faturamento_mensal` apresentou **1 pedido pago** e **faturamento de R$ 79,90**, sem incluir o pedido cancelado.
- Consulta à biblioteca do cliente após o cancelamento: **Nebula Drift** presente e **Pixel Valley** ausente, conforme o resultado documentado.

**Testes de restrições do pedido:**
- Consulta `pg_constraint` para a tabela `pedido` retornou restrições cadastradas.
- O bloco `DO` que tentou `INSERT INTO pedido (usuario_id, valor_total)` com valor negativo `-10.00` foi bloqueado pela restrição `CHECK`, retornando `TESTE APROVADO: valor negativo bloqueado!`.
- O bloco possui captura de exceção `check_violation` e erro explícito caso o banco aceitasse o valor; não há inserção inválida persistida no cenário de sucesso.
- Teste de `UNIQUE` em `pagamento(pedido_id)`: o bloco `DO` para um segundo pagamento do pedido 1 retornou `TESTE APROVADO: pagamento duplicado bloqueado!` por `unique_violation`. Nenhum pagamento duplicado foi persistido.
- Teste de `FOREIGN KEY` em `item_pedido(pedido_id)`: o bloco `DO` tentou inserir item referenciando o pedido inexistente `-9999` e retornou `TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!` por `foreign_key_violation`. Nenhum item inválido foi persistido.

**Permissão de leitura:** `has_table_privilege` retornou SELECT em jogo `true` e SELECT em pedido `false` para `koda_leitor`; essa consulta verifica ACLs, não login.

**Permissão de auditoria:** `has_table_privilege` retornou SELECT `true` e UPDATE `false` sobre a auditoria para `koda_auditor`; trata-se de ACL, não autenticação.

**Permissão de EXECUTE:** `has_function_privilege` retornou `true, true, false` para `koda_api` confirmar/cancelar e `koda_leitor` confirmar, respectivamente. A consulta verifica ACL, não sessão autenticada.

**Permissões do operador:** o catálogo confirmou INSERT em pedido por `koda_api`, com restrições de atualização direta; a inspeção não equivale a login.

**Conexão dos roles:** `koda_leitor`, `koda_api` e `koda_auditor` possuem `rolcanlogin = true` e permissão CONNECT no banco; a consulta não comprova senha ou sessão.

**Login PostgreSQL:** há testes de autenticação real com `psql` para `koda_leitor`, `koda_api` e `koda_auditor`, com leituras permitidas e ações negadas. Nenhuma senha foi publicada.

**Backup e restauração documentados:**
- No DBeaver, o backup foi configurado como completo, no formato **Custom** (`pg_dump`), com extensão sugerida `.backup`.
- Captura de tela do progresso mostra `pg_dump: saving database definition`, operações `dumping contents` nas nove tabelas (`auditoria_pagamento`, `biblioteca`, `categoria`, `item_pedido`, `jogo`, `jogo_categoria`, `pagamento`, `pedido` e `usuario`) e a mensagem de conclusão da tarefa.
- O arquivo de backup em formato Custom tem 36,0 KB (36.914 bytes), conforme propriedades na captura BD10.
- O banco `koda_restauracao` foi utilizado como destino separado, sem DROP/CREATE DATABASE sobre o banco original.
- A captura registra operações de restauração de ACLs e a mensagem “Tarefa 'Restauração do PostgreSQL' completa”; o log integral não está publicado.
- **Verificação dos dados:** consultas SELECT no banco `koda_restauracao` retornaram `current_database() = 'koda_restauracao'`, 6 linhas em `jogo`, 2 em `pedido` e 2 em `pagamento`.
- **Verificação de objetos:** consultas ao catálogo do banco `koda_restauracao` identificaram **3 VIEWs**, **2 TRIGGERs não internas** e **2 Stored Procedures** com os nomes esperados.
- O requisito de demonstração do fluxo de **backup e restore** tem evidência de recuperação dos dados e principais objetos. Ainda convém inspecionar o log completo de `pg_restore` para eventuais avisos e guardar os prints para a apresentação; as permissões de login globais não fazem parte do backup do banco.
- O `pg_dump` de um banco não faz backup dos usuários/grupos globais do cluster PostgreSQL. Os comandos de criação de roles estão documentados separadamente em `sql/07_permissoes.sql`.

**Próximas ações de entrega:** preservar o arquivo `.backup` fora do GitHub; revisar, se recuperável, o log integral da restauração e complementar os dez prints já publicados com outras evidências que o professor solicitar. O banco original `koda` permanece como ambiente de trabalho. Casos negativos adicionais das procedures são recomendáveis para ampliar cobertura, mas não foram exigidos para considerar o cenário acadêmico testado.

**Não repetir** `CALL sp_confirmar_pagamento(1)` ou `CALL sp_cancelar_pedido(2)`: ambos os pedidos já foram processados.

Antes da entrega, registrar resultados observados e incluir evidências verificáveis.

## Validação física do modelo

**Ambiente:** banco `koda` no DBeaver. As nove consultas de [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql) foram reexecutadas em **20/11/2026** no esquema atual de **48 colunas**. A execução foi informada como concluída sem divergências nos testes 1–3 e 5–8; o teste 4 apresentou `OK` para todas as contagens; e o teste 9 listou dez expressões CHECK compatíveis com `sql/01_tabelas.sql`.

| Teste | Validação | Resultado informado |
|---|---|---|
| 1 | Existência das 9 tabelas | 0 divergências |
| 2 | 48 nomes de colunas, tipos, NOT NULL e identidade | 0 divergências |
| 3 | 9 relacionamentos de chaves estrangeiras | 0 divergências |
| 4 | Contagem de restrições | OK: 9 PK, 9 FK, 7 UNIQUE, 10 CHECK |
| 5 | Colunas integrantes das PK e UNIQUE | 0 divergências |
| 6 | Ações e validação das FKs | 0 divergências |
| 7 | Quantidade de CHECK por tabela | 0 divergências |
| 8 | Presença de DEFAULTs por coluna | 0 divergências |
| 9 | Conteúdo das expressões CHECK | 10 expressões listadas; confronto com o SQL sem diferença identificada |

**Limite:** isso confirma a correspondência do modelo instalado com o esquema esperado nos nove testes realizados, mas não substitui a análise de normalização pelo professor. Esses testes não alteraram dados.

## Testes autenticados de acesso

**Ambiente:** SQL Shell (`psql`), banco `koda`, com autenticação real de usuários cujas senhas foram definidas privadamente por administrador via `\password`. **Nenhuma senha foi compartilhada ou versionada.** Os resultados abaixo correspondem às sessões locais documentadas.

| Usuário autenticado | Comando / ação | Resultado observado |
|---|---|---|
| `koda_leitor` | `SELECT current_user, current_database();` | `koda_leitor / koda` |
| `koda_leitor` | `SELECT id, titulo, preco FROM jogo;` | Permitido; 6 jogos |
| `koda_leitor` | `SELECT * FROM pedido;` | Negado: permissão negada para `pedido` |
| `koda_api` | `SELECT current_user, current_database();` | `koda_api / koda` |
| `koda_api` | `SELECT id, status, valor_total FROM pedido;` | Permitido; pedido 1 PAGO/R$ 79,90 e pedido 2 CANCELADO/R$ 49,90 |
| `koda_api` | `UPDATE pedido SET status = 'ABERTO' WHERE id = -9999;` | Negado: permissão negada para `pedido` |
| `koda_auditor` | `SELECT current_user, current_database();` | `koda_auditor / koda` |
| `koda_auditor` | `SELECT * FROM auditoria_pagamento;` | Permitido; 4 linhas de auditoria (INSERT/UPDATE dos pagamentos 1 e 2) |
| `koda_auditor` | `SELECT * FROM pedido;` | Negado: permissão negada para `pedido` |
| `koda_auditor` | `SELECT * FROM vw_faturamento_mensal;` | Permitido; outubro/2026: 1 pedido pago, faturamento R$ 79,90 |
| `koda_auditor` | `UPDATE pagamento SET status = 'PENDENTE' WHERE id = -9999;` | Negado: permissão negada para `pagamento` |

**Escopo desta sessão de testes de permissões via `psql`:** os dois comandos negativos de UPDATE utilizaram `id = -9999` e foram bloqueados sem afetar dados reais. Foram comprovados o login e as consultas permitidas/negadas; **nessa sessão não houve INSERT real nem chamada das procedures autenticada como `koda_api`**, apenas inspeção dos privilégios no catálogo. **Em um teste de integração posterior e separado**, o backend foi conectado ao PostgreSQL com `DB_USER=koda_api`, e a criação/pagamento simulados produziram registros de pedido, pagamento e auditoria, conforme descrito em [Testes integrados e limites das evidências](#testes-integrados-e-limites-das-evidências) e [execução pelo DBeaver](execucao-dbeaver.md). Essa distinção não implica reexecução de testes nesta revisão.

**Conclusão:** os três perfis autenticados respeitaram a política acadêmica de acesso nos cenários positivos e negativos testados. A separação de acesso **não constitui endurecimento de segurança suficiente para produção**; consultar [políticas de acesso](politicas-de-acesso.md).


## Perfil de usuário — apelido

**Apelido:** `UsuarioServiceApelidoTest` integra a suíte Maven e a coluna `usuario.apelido` está presente no esquema de 48 colunas. Verificações manuais de apelido, novo login e rejeição de valores inválidos permanecem como roteiro complementar, não como testes executados nesta revisão.


## Complemento — nome e nickname de qualquer conta

**Roteiro complementar sem registro de execução manual específico:** criar duas contas fictícias com nomes diferentes, fazer login em cada uma e usar **Meu perfil → Nome de cadastro e Apelido → Salvar alterações**. O endpoint `PATCH /api/usuarios/me` deve atualizar somente a conta identificada pelo JWT, sem aceitar um ID fornecido pelo cliente. Conferir após logout/login que nome e nickname persistem. Testar apelido vazio, nome com menos de 2 caracteres, nome acima de 120 caracteres, apelido com espaços, apelido acima de 32 caracteres e tentativa sem token. Confirmar que e-mail, senha e perfil permanecem inalterados. O script `sql/11_apelido_usuario.sql` deve ser reexecutado de forma segura para conceder privilégios de atualização quando aplicável. A implementação está disponível, mas este cenário **não possui registro específico de execução manual**.


## PIX, cancelamento e gestão ADMIN

**Fluxos documentados:** painel ADMIN visualizado com seis jogos e autorização confirmada; resultados locais positivos informados de PIX demonstrativo, cancelamento de pedidos abertos e cadastro/desativação de jogos. A [galeria de telas](evidencias/koda-interface-2026-11-11/README.md) não substitui logs de todos os endpoints. Cenários sem execução integrada específica permanecem identificados abaixo.

| ID | Cenário de verificação | Resultado esperado |
|---|---|---|
| N01 | CLIENTE cria pedido ABERTO e abre PIX simulado | Exibe QR Code demonstrativo não escaneável, número e valor do pedido; pedido permanece ABERTO até clicar no botão. **Fluxo básico testado localmente; a [galeria atual](evidencias/koda-interface-2026-11-11/README.md) inclui a tela de PIX demonstrativo.** |
| N02 | CLIENTE confirma PIX demonstrativo | POST /api/pedidos/{id}/pagamento retorna sucesso; pedido PAGO; jogo aparece na biblioteca. **Confirmação manual testada localmente; a galeria registra estados da interface e não substitui logs específicos da API.** |
| N03 | CLIENTE cria outro pedido ABERTO e clica em Cancelar pedido | POST /api/pedidos/{id}/cancelar retorna status CANCELADO. **Cancelamento funcional nos testes locais; pode-se anexar log específico da requisição, se exigido.** |
| N04 | CLIENTE tenta cancelar pedido PAGO ou CANCELADO | API rejeita a solicitação; status e biblioteca não mudam |
| N05 | CLIENTE tenta cancelar pedido de outra conta | API rejeita operação; nenhuma alteração no banco |
| N06 | ADMIN cadastra jogo com título, descrição, preço e categoria existentes | POST /api/admin/jogos retorna HTTP 201 e o jogo aparece no catálogo. **Cadastro testado localmente; a galeria atual mostra o formulário ADMIN, mas não um log HTTP de criação nem um teste específico de persistência após recarregar a página.** |
| N07 | ADMIN desativa jogo de teste e consulta a biblioteca de comprador anterior | Jogo desaparece do catálogo ativo; pedido e biblioteca anteriores continuam preservados. **Desativação testada localmente; a galeria mostra a área ADMIN, mas não um log HTTP específico. A preservação das compras de um jogo desativado ainda não possui evidência própria.** |
| N08 | CLIENTE ou visitante tenta acessar rotas /api/admin/jogos | HTTP 403 com CLIENTE e HTTP 401 sem JWT |
| N09 | Cadastro ADMIN com categoria inexistente, imagem inválida, preço zero, inferior a R$ 0,01 ou negativo | API rejeita os dados sem criar jogo; o formulário exige R$ 0,01 ou mais e o backend aplica a mesma regra |
| N10 | Verificação de privilégios do papel koda_api depois de sql/13_admin_catalogo.sql | INSERT/UPDATE(ativo) em jogo permitidos; UPDATE direto em pedido/pagamento continua negado |
| N11 | Conta de teste promovida a ADMIN por responsável autorizado, logout/login, tela ADMIN e botão Verificar autorização | Painel administrativo carregado e API `/api/admin/status` responde com autorização. **Resultado de autorização confirmado localmente; o painel ADMIN está na galeria publicada, mas a captura da resposta específica de `/api/admin/status` não está anexada separadamente.** |
| N12 | Cadastro normal de novo usuário e tentativa de acessar funções ADMIN | Novo cadastro permanece CLIENTE; API recusa requisições administrativas sem JWT ADMIN |
| N13 | ADMIN edita o preço de um jogo que já possui itens em pedidos | `PUT /api/admin/jogos/4` responde HTTP 200; o preço atual muda de R$ 39,90 para R$ 40,90, os itens históricos 8, 26 e 62 permanecem em R$ 39,90 e o preço do catálogo é restaurado ao valor original. **Cenário positivo executado e conferido por HTTP e SQL em 20/11/2026; capturas ainda não anexadas ao repositório.** [Registro](evidencias/edicao-admin-preco.md) |

Executar `./mvnw test` caso haja wrapper Maven; em instalações Eclipse com Maven instalado, usar `mvn test` na pasta `backend`. Também é possível executar os testes JUnit em `backend/src/test/java/br/edu/unoesc/koda/service/` pelo Eclipse.

**Testes de preço mínimo:** `JogoServiceAdminTest` inclui casos unitários para aceitar R$ 0,01 e rejeitar R$ 0,00, R$ -0,01 e R$ 0,001; pertencem à suíte Maven de 24 testes. Testes unitários não modificam o banco.

**Arquivos de teste:** `PedidoServiceCancelamentoTest` e `JogoServiceAdminTest` utilizam mocks e não alteram o PostgreSQL. Os fluxos básicos informados têm resultados locais, mas os cenários integrados negativos específicos e a preservação de biblioteca após desativação ainda não possuem evidências individualizadas.
