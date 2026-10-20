# Plano de testes e evidências — KODA

**Status:** execução local parcial informada pela equipe em 20/10/2026; resultados ainda precisam de capturas de tela/logs para evidência de entrega. O assistente não executou PostgreSQL localmente.

## Resumo do progresso de Banco de Dados II — 20/10/2026

**Critérios da [matriz de avaliação](matriz-avaliacao.md): 5 ✅, 3 🟡 e 1 ⏳.** A classificação ✅ significa implementação e teste de um cenário acadêmico, não pontuação atribuída pelo docente.

- **✅ Implementados e testados:** relatórios com JOINs e 3 VIEWs; estrutura com 9 tabelas, índices e constraints; 2 TRIGGERs; 2 Stored Procedures; backup Custom restaurado em banco separado.
- **🟡 Em validação/ajuste:** modelo lógico e normalização (9 tabelas, 47 colunas, 9 PKs, 9 FKs, 7 UNIQUE e 10 CHECK confirmados; verificador detalhado ainda não executado); roles e privilégios (testes de catálogo e login real de `koda_leitor`, faltam negativas/positivas autenticadas); README (organizado, mas faltam evidências e revisão da entrega final).
- **⏳ Pendente:** apresentação oral individual.
- **Evidências faltantes:** execução das consultas detalhadas em [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql), testes reais restantes das roles, revisão do log completo de restauração, prints/capturas e roteiro da apresentação.

**Origem dos resultados:** observações e respostas fornecidas pela equipe ao executar no DBeaver/psql. Não houve acesso ou execução remota do PostgreSQL local pelo assistente.

## Como registrar uma execução
Para cada caso anotar: identificação, data, responsável, pré-condições, dados fictícios usados, comandos/passos, resultado esperado, observado e captura/log. Nunca incluir senhas nem dados pessoais reais.

| ID | Verificação | Esperado | Rubrica associada | Resultado |
|:--:|---|---|---|:--:|
| T01 | Cadastro/login e controle de acesso | Cadastro válido, e-mail repetido rejeitado e área admin protegida | PII-01, RNF05/06 | ⏳ |
| T02 | Catálogo, busca e detalhes | Consultas GET válidas e erro para jogo inexistente | PII-01/05 | ⏳ |
| T03 | Carrinho e pedido | Um ou mais itens, total consistente, preço histórico preservado | PII-01, BDII-03 | 🟡 Parcial: pedido 1 e Nebula Drift inseridos por SQL por R$ 79,90; carrinho Java não testado |
| T04 | Confirmar pagamento | Procedure aprova pendente, recusa duplicados e libera biblioteca | BDII-05/06 | 🟡 Parcial: pedido 1 PAGO/pagamento APROVADO e biblioteca liberada; pedido 2/pagamento CANCELADO; procedures rejeitaram IDs inexistentes (-9999), cancelamento do pedido pago (1) e confirmação repetida do pagamento aprovado (1); demais cenários de erro pendentes |
| T05 | Auditar pagamentos | Registra INSERT/UPDATE e não permite adulteração pelo operador | BDII-04/05 | 🟡 Parcial: INSERT e UPDATE confirmados para pagamentos 1 (APROVADO) e 2 (CANCELADO); falta verificar adulteração por operador |
| T06 | Relatórios | JOINs e VIEWs refletem totais dos pedidos pagos | BDII-02 | ✅ Cenário simples confirmado pela equipe: JOIN de categorias (7 linhas), 3 VIEWs após compra e faturamento preservado em 1 pedido/R$ 79,90 após cancelamento |
| T07 | Constraints/índices | Scripts criam esquema; FK/UNIQUE/CHECK rejeitam dados inválidos | BDII-01/03 | 🟡 Parcial: 9 tabelas, 47 colunas, 9 PKs, 9 FKs, 7 UNIQUE e 10 CHECKs confirmados; índices informados como criados; CHECK de `pedido.valor_total >= 0` bloqueou valor negativo, UNIQUE de pagamento impediu duplicidade e FK rejeitou item com pedido inexistente; falta conferir definições individualmente |
| T08 | Roles e privilégios | Perfis só executam ações permitidas | BDII-04 | 🟡 Parcial: 3 grupos e 3 logins; `has_table_privilege` confirmou `koda_leitor` SELECT jogo=true/pedido=false e `koda_auditor` SELECT auditoria=true/UPDATE=false; `has_function_privilege` confirmou EXECUTE das 2 procedures para `koda_api` e bloqueio ao `koda_leitor`; teste de `koda_api` confirmou INSERT pedido=true, UPDATE pedido=false, UPDATE pagamento=false; `rolcanlogin` e `has_database_privilege(..., CONNECT)` retornaram true/true para os 3 logins; login real via psql com `koda_leitor` confirmado; faltam testes de leitura negada/permitida e login dos demais |
| T09 | Backup e restauração | Dump criado e restaurado numa base separada | BDII-07 | ✅ Validação acadêmica do cenário: backup Custom restaurado em `koda_restauracao`; 6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 procedures confirmados por consultas; revisar log completo antes de declarar ausência de avisos |
| T10 | Testes Java e JavaDoc | `mvn test` e `mvn javadoc:javadoc` executados | PII-02/03/04 | ⏳ |
| T11 | Responsividade/acessibilidade | Interfaces usam teclado, funcionam em desktop/mobile | RNF07 | ⏳ |
| T12 | Coerência documental | RF, UML, banco, artigo e README correspondentes à entrega | ESI-01–07, BDII-08 | ⏳ |

Comandos sugeridos, **não executados nem validados aqui**:

```bash
cd backend
mvn test
mvn javadoc:javadoc

# Na raiz do repositório, com PostgreSQL preparado
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
```


## Scripts organizados a partir do editor do DBeaver — 20/10/2026

A equipe encaminhou o SQL do editor usado durante os testes para separacao dos arquivos `08_relatorios.sql` e `09_testes.sql`. O arquivo 08 preserva os relatorios anteriores e acrescenta a consulta de vendas detalhadas; o arquivo 09 contem SELECTs de verificacao, blocos DO de CHECK/UNIQUE/FK e inspecao de privilegios. As inserções de pedidos/pagamentos e as chamadas `CALL sp_confirmar_pagamento(1)` e `CALL sp_cancelar_pedido(2)` já executadas estão documentadas no histórico de resultados desta página, **não como comandos reexecutáveis no arquivo 09**. Os scripts 08 e 09 agora usam um comentário breve antes de cada consulta ou teste.

O texto recebido tinha fragmento solto de `AND p.status = 'ABERTO'` sem inicio de instrucao; o fragmento nao foi incluido como codigo executavel. A reorganizacao em GitHub nao significa nova execucao dos testes. 

## Revisão documental do modelo relacional — 20/10/2026

Revisados os arquivos `docs/modelo-relacional.md` e `docs/dicionario-de-dados.md` de acordo com `sql/01_tabelas.sql`. O diagrama agora descreve **9 tabelas**, seus campos e relacionamentos; corrigida a cardinalidade `pedido`–`item_pedido` para refletir que a tabela pode inicialmente não ter itens. O dicionário detalha **47 colunas** com tipos, nulidade, chaves, padrões e regras. Acrescentada justificativa de 1FN, 2FN e 3FN, explicitando os totais armazenados e o preço histórico. **Revisão documental apenas:** nenhuma alteração ou novo teste foi executado no PostgreSQL. A validação acadêmica final da normalização permanece sujeita à avaliação do professor.

**Testes físicos de contagem no DBeaver (20/10/2026):** a equipe confirmou no banco `koda` **9 tabelas, 47 colunas, 9 chaves estrangeiras** e os seguintes totais de restrições no esquema `public`: **9 PRIMARY KEY, 9 FOREIGN KEY, 7 UNIQUE e 10 CHECK**. Os SELECTs efetivamente executados foram registrados como testes 19 a 22 no `sql/09_testes.sql`. Esses resultados validam quantidades, não necessariamente o nome/tipo/destino de cada campo ou FK; a execução do verificador detalhado `sql/10_validar_modelo.sql` segue pendente.

**Validação de contagens do modelo no DBeaver (20/10/2026):** a equipe confirmou **9 tabelas, 47 colunas, 9 PKs, 9 FKs, 7 UNIQUE e 10 CHECKs** no esquema `public` do banco `koda`. São contagens de objetos, não inspeção individual das definições. Ainda falta executar as consultas detalhadas de `sql/10_validar_modelo.sql`.

**Auditoria estática complementar do modelo (20/10/2026):** conferidos por comparação automática os 47 nomes das colunas do diagrama e do dicionário em relação ao SQL, inclusive tipos e nulidade, sem divergências encontradas. Revisadas as 9 FKs, cardinalidades, 7 UNIQUE adicionais, 9 PKs e 10 CHECKs esperados. Ampliado `sql/10_validar_modelo.sql` com testes somente de leitura de tabelas, colunas, tipos, NOT NULL, identidade, PK/UNIQUE por coluna, FK, ações de exclusão/atualização, CHECK por tabela e presença de DEFAULTs. **Ainda não executado pela equipe no DBeaver**; nenhuma conclusão sobre resultado físico foi registrada.

## Registro de execução informado pela equipe — 20/10/2026

**Ambiente:** DBeaver, PostgreSQL `koda`. Registro fundamentado nas respostas e capturas da equipe; não representa execução do banco local pelo assistente.

**Cenário de compra fictícia:**
- Usuário fictício de teste com e-mail reservado `cliente.teste@koda.invalid` e marcador de senha sem autenticação válida.
- Criado pedido **ID 1**, status `ABERTO`, valor total **79,90**.
- Adicionado jogo **Nebula Drift** (ID 1) como item por **79,90**.
- Criado pagamento fictício **ID 1**, status `PENDENTE`.
- Trigger `tg_auditar_pagamento`: equipe confirmou os eventos `INSERT` (NULL → PENDENTE) e `UPDATE` (PENDENTE → APROVADO) para o pagamento 1.
- `CALL sp_confirmar_pagamento(1)`: equipe confirmou pedido `PAGO` e pagamento `APROVADO`.
- Trigger `tg_liberar_biblioteca`: equipe confirmou **Nebula Drift na biblioteca** do cliente fictício via JOIN.
- Views `vw_faturamento_mensal`, `vw_jogos_mais_vendidos` e `vw_vendas_detalhadas`: equipe confirmou um pedido pago, o jogo Nebula Drift e a receita de R$ 79,90.

**Consultas executadas para o pedido 1 (resultados confirmados pela equipe):**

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

**Teste de erro da Stored Procedure de confirmação (20/10/2026):** a equipe executou no PostgreSQL `DO $$` com `CALL sp_confirmar_pagamento(-9999)` e conferência da mensagem de erro `Pagamento -9999 nao existe.`. Foi confirmado o NOTICE `TESTE APROVADO: pagamento inexistente bloqueado!`. Teste negativo não alterou pedidos/pagamentos existentes e foi acrescentado a `sql/09_testes.sql`.

**Teste negativo da procedure de cancelamento (20/10/2026):** a equipe executou bloco `DO $$` com `CALL sp_cancelar_pedido(-9999)` e confirmou o NOTICE `TESTE APROVADO: pedido inexistente bloqueado!`. A procedure rejeitou o ID inexistente e o teste não alterou os pedidos válidos. Registrado em `sql/09_testes.sql`.

**Teste de pedido pago (20/10/2026):** a equipe confirmou no DBeaver a mensagem `TESTE APROVADO: cancelamento de pedido pago bloqueado!` ao executar bloco `DO $$` com `CALL sp_cancelar_pedido(1)`. O pedido 1 já estava pago e a procedure impediu o cancelamento. Código adicionado como teste 15 em `sql/09_testes.sql`.

**Teste de confirmação repetida (20/10/2026):** a equipe informou sucesso ao executar bloco `DO $$` com `CALL sp_confirmar_pagamento(1)` e tratamento do erro `Pagamento e pedido precisam estar pendente e aberto.`. Confirmou a mensagem `TESTE APROVADO: confirmação repetida bloqueada!`; o pagamento 1 já estava aprovado. Código registrado no teste 16 do `sql/09_testes.sql`.

**Cenário de cancelamento fictício:**
- Criado pedido **ID 2**, com **Pixel Valley** (jogo ID 5) e valor **R$ 49,90**.
- Inserido pagamento pendente vinculado ao pedido 2.
- Executado `CALL sp_cancelar_pedido(2)`; equipe confirmou pedido e pagamento no status `CANCELADO`.
- Consulta à auditoria do pagamento do pedido 2 mostrou `INSERT` (NULL → PENDENTE) e `UPDATE` (PENDENTE → CANCELADO).
- Após o cancelamento, a equipe consultou `vw_faturamento_mensal` e confirmou **1 pedido pago** e **faturamento R$ 79,90**: o pedido cancelado não foi somado.
- Consulta à biblioteca do cliente após o cancelamento: apareceu **somente Nebula Drift**; **Pixel Valley não apareceu**, conforme confirmação da equipe.

**Teste de restrições do pedido confirmado em 20/10/2026:**
- Consulta `pg_constraint` para a tabela `pedido` retornou restrições cadastradas.
- Execução do bloco `DO` com `INSERT INTO pedido (usuario_id, valor_total)` usando valor negativo `-10.00` foi bloqueada pela restrição `CHECK`; a equipe confirmou a mensagem `TESTE APROVADO: valor negativo bloqueado!`.
- O bloco possui captura de exceção `check_violation` e erro explícito caso o banco aceitasse o valor; não há inserção inválida persistida no cenário de sucesso.
- Teste de `UNIQUE` em `pagamento(pedido_id)`: a equipe confirmou a mensagem `TESTE APROVADO: pagamento duplicado bloqueado!` ao tentar cadastrar outro pagamento para o pedido 1 usando bloco `DO` e captura `unique_violation`. Nenhum pagamento duplicado foi persistido.
- Teste de `FOREIGN KEY` em `item_pedido(pedido_id)`: a equipe confirmou a mensagem `TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!` ao tentar inserir item apontando para pedido `-9999` em um bloco `DO` com tratamento `foreign_key_violation`. Nenhum item inválido foi persistido.

**Permissão de leitura validada em 20/10/2026:** a equipe confirmou a consulta `has_table_privilege('koda_leitor','public.jogo','SELECT') = true` e `has_table_privilege('koda_leitor','public.pedido','SELECT') = false`. Esta consulta verifica privilégios cadastrados, **não** autenticação numa sessão real com esse usuário.

**Permissão de auditoria validada em 20/10/2026:** a equipe confirmou `has_table_privilege('koda_auditor', 'public.auditoria_pagamento', 'SELECT') = true` e `has_table_privilege('koda_auditor', 'public.auditoria_pagamento', 'UPDATE') = false`. É teste de privilégios cadastrados; não é teste de login efetivo.

**EXECUTE das Stored Procedures validado em 20/10/2026:** a equipe confirmou via `has_function_privilege` o resultado `true, true, false` para: `koda_api` executar `sp_confirmar_pagamento(bigint)`, `koda_api` executar `sp_cancelar_pedido(bigint)` e `koda_leitor` executar `sp_confirmar_pagamento(bigint)`, respectivamente. Este teste verifica as ACLs, não autenticação/login real nem execução com a identidade da aplicação.

**Teste de permissões do operador (20/10/2026):** a equipe confirmou com `has_table_privilege` que `koda_api` tem `INSERT` na tabela `pedido` (`true`), não tem `UPDATE` direto em `pedido` (`false`) nem em `pagamento` (`false`). Registrado como teste 17 em `sql/09_testes.sql`. Trata-se de verificação de privilégios cadastrados, não de login real autenticado.

**Teste de conexão dos roles (20/10/2026):** a equipe confirmou que os usuários `koda_leitor`, `koda_api` e `koda_auditor` aparecem com `rolcanlogin = true` e `has_database_privilege(..., 'CONNECT') = true` no banco `koda`. O teste foi incluído no `sql/09_testes.sql` como teste 18. É conferência das permissões no catálogo, **não** prova de autenticação efetiva nem de senha configurada.

**Login real do usuário de leitura (20/10/2026):** a equipe abriu o SQL Shell (`psql`), conectou-se como administrador, definiu senha privada do usuário `koda_leitor` via `\\password koda_leitor` e informou conexão autenticada bem-sucedida ao banco `koda` usando `\\c koda koda_leitor localhost 5432`, exibindo o prompt `koda=>`. A senha não foi coletada ou versionada. Ainda falta confirmar `SELECT` permitido na tabela `jogo`, `SELECT` negado na tabela `pedido` e autenticação com as demais roles.

**Backup informado como concluído (20/10/2026 às 15:38:15, GMT-03:00):**
- No DBeaver, a equipe selecionou backup completo e formato **Custom** (`pg_dump`), com extensão sugerida `.backup` para o arquivo.
- Captura de tela do progresso mostra `pg_dump: saving database definition`, operações `dumping contents` nas nove tabelas (`auditoria_pagamento`, `biblioteca`, `categoria`, `item_pedido`, `jogo`, `jogo_categoria`, `pagamento`, `pedido` e `usuario`) e a mensagem de conclusão da tarefa.
- A equipe confirmou que localizou o arquivo `C:\\Users\\USUARIO\\dump-koda-202610201538.backup` no Windows. O formato selecionado foi **Custom**. O tamanho do arquivo não foi conferido.
- A equipe criou o banco separado `koda_restauracao` e confirmou que iniciou o assistente de restauração sobre ele, sem opções `DROP` ou `CREATE DATABASE` e com o arquivo indicado.
- Captura do log de `pg_restore` mostra restauração de ACLs (inclusive para as três views) e a mensagem **"Tarefa 'Restauração do PostgreSQL' completa" em 20/10/2026 às 15:55:46 GMT-03:00**.
- **Verificação dos dados concluída pela equipe:** SELECT executado no banco `koda_restauracao` confirmou `current_database() = 'koda_restauracao'`, 6 linhas em `jogo`, 2 em `pedido` e 2 em `pagamento`.
- **Verificação de objetos concluída pela equipe:** no banco `koda_restauracao`, consulta ao catálogo confirmou **3 VIEWs**, **2 TRIGGERs não internas** e **2 Stored Procedures** com os nomes esperados.
- O requisito de demonstração do fluxo de **backup e restore** tem evidência de recuperação dos dados e principais objetos. Ainda convém inspecionar o log completo de `pg_restore` para eventuais avisos e guardar os prints para a apresentação; as permissões de login globais não fazem parte do backup do banco.
- O `pg_dump` de um banco não faz backup dos usuários/grupos globais do cluster PostgreSQL. Os comandos de criação de roles estão documentados separadamente em `sql/07_permissoes.sql`.

**Próximos testes:** preservar o arquivo `.backup`; executar as consultas detalhadas do modelo no banco `koda`, testar permissões reais das roles e casos negativos adicionais das procedures, revisar o log de restauração e reunir capturas/logs como evidência. O banco original `koda` permanece como ambiente de trabalho.

**Não repetir** `CALL sp_confirmar_pagamento(1)` ou `CALL sp_cancelar_pedido(2)`: ambos os pedidos já foram processados.

Antes da entrega, registrar resultados observados e incluir evidências verificáveis.
