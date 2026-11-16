# Execução dos scripts SQL no DBeaver — KODA

Esta página orienta a execução dos arquivos da pasta [sql](../sql/) no **PostgreSQL**, pelo DBeaver.

## Banco correto e comandos

1. Expanda a conexão PostgreSQL e abra um editor SQL no banco **koda**.
2. Execute `SELECT current_database();` e confira se a resposta é `koda`.
3. Para executar **todos os comandos de um arquivo** use **Alt+X** (*Executar script SQL*).
4. Para executar **apenas um comando** coloque o cursor nele e use **Ctrl+Enter** (*Executar instrução SQL*).
5. Ao copiar um arquivo, preserve **todos os pontos e vírgulas** entre os comandos. Se Auto-commit estiver desativado, confirme com **Commit**.
6. Se uma execução falhar, guarde a mensagem de erro e não avance para os próximos scripts.

## Ordem para banco novo

| Ordem | Arquivo | O que faz | Situação dos nossos testes |
|---|---|---|---|
| 00 | [00_criar_banco.sql](../sql/00_criar_banco.sql) | Cria database `koda` (executar no database `postgres`) | ✅ Registramos a criação |
| 01 | [01_tabelas.sql](../sql/01_tabelas.sql) | Cria as 9 tabelas e constraints | ✅ Consulta mostrou 9 tabelas, segundo execução local |
| 02 | [02_indices.sql](../sql/02_indices.sql) | Cria índices adicionais | ✅ Registramos a execução bem-sucedida |
| 03 | [03_dados_exemplo.sql](../sql/03_dados_exemplo.sql) | Insere 6 jogos fictícios, categorias e vínculos | ✅ Conferimos 6 jogos, 6 categorias e 7 vínculos no DBeaver |
| 04 | [04_views.sql](../sql/04_views.sql) | Cria views de relatórios | ✅ Confirmamos 3 views criadas e os relatórios consultados |
| 05 | [05_triggers.sql](../sql/05_triggers.sql) | Cria duas triggers | ✅ Confirmamos 2 triggers e seus eventos nos testes locais de auditoria e biblioteca |
| 06 | [06_procedures.sql](../sql/06_procedures.sql) | Cria duas procedures | ✅ Confirmamos 2 procedures e testes de confirmação/cancelamento, incluindo rejeições esperadas |
| 07 | [07_permissoes.sql](../sql/07_permissoes.sql) | Cria roles e concede privilégios (requer administrador do banco) | ✅ Criamos 3 grupos e 3 usuários; registramos GRANT/REVOKE e logins reais via psql |
| 08 | [08_relatorios.sql](../sql/08_relatorios.sql) | Executa SELECTs de relatórios com JOINs e VIEWs | ✅ Conferimos JOIN de jogos/categorias (7 linhas) e 3 views após compra/cancelamento |
| 09 | [09_testes.sql](../sql/09_testes.sql) | Consulta resultados dos cenários, testa constraints com DO e confere privilégios | ✅ Executamos testes SQL em 20/10/2026; INSERT/CALL históricos ficaram comentados para não repetir operações, e os logins reais via psql também foram registrados |

**Sobre o status dos testes:** os resultados marcados como sucesso correspondem às **execuções que realizamos no DBeaver**, não a uma nova rodada de testes nesta revisão. O plano de testes e as pastas de evidências já reúnem os cenários executados. Os testes detalhados históricos foram realizados com 47 colunas; após a migração de apelido, conferimos no banco local o total atualizado de **48 colunas**.

## Script 16 — permissões da edição de jogos (16/11/2026)

No banco `koda` já configurado com os scripts 13 a 15, execute apenas [`sql/16_edicao_jogos.sql`](../sql/16_edicao_jogos.sql) como administrador no DBeaver, usando Alt+X. O script é repetível e concede `UPDATE (titulo, descricao, preco, imagem_url)` sobre `jogo` e `DELETE` em `jogo_categoria` para substituir vínculos. O `INSERT` em `jogo_categoria` já é concedido no script 13. Os seis resultados de verificação devem ser `true`.

**Execução local confirmada pela equipe em 16/11/2026:** o script 16 foi aplicado no banco `koda` e os **seis testes de privilégios retornaram `true`**. Antes da correção de permissões, o formulário de edição mostrou erro HTTP 500; depois, a equipe confirmou o **salvamento bem-sucedido de uma alteração de preço** no painel ADMIN. Não foi anexado log do erro original nem a consulta SQL de antes/depois, de modo que o relato documenta o resultado observado, não uma análise independente da causa. O script 16 em si **não altera jogos nem estrutura**: permanecem 9 tabelas e 48 colunas. Para outros bancos, o script deve ser executado como administrador antes de usar o endpoint `PUT /api/admin/jogos/{id}`.

## Conferência de jogos e categorias

Após executar **todos os três INSERTs** do arquivo 03, rode:

```sql
SELECT COUNT(*) AS total_jogos FROM jogo;
SELECT COUNT(*) AS total_categorias FROM categoria;
SELECT COUNT(*) AS total_vinculos FROM jogo_categoria;
```

Em uma instalação nova, o esperado é **6 jogos, 6 categorias e 7 vínculos**. Se os jogos já foram inseridos anteriormente, `ON CONFLICT` evita duplicações. Se os números não conferirem, verifique se o cursor executou apenas um bloco, e se havia transação não confirmada.

## Conferência das views criadas

Executar [04_views.sql](../sql/04_views.sql) no banco `koda` e conferir:

```sql
SELECT table_name
FROM information_schema.views
WHERE table_schema = 'public'
ORDER BY table_name;
```

Resultado dos nossos testes: criamos as três views e conferimos seu conteúdo após a compra simulada e o cancelamento. A view de faturamento preservou **1 pedido pago e R$ 79,90** no cenário acadêmico de 20/10/2026.

## Migrações 14 e 15 validadas em nosso banco — 11/11/2026

Registramos execução das migrações no banco `koda`. A função de auditoria foi conferida com proprietário `postgres`, `SECURITY DEFINER`, `search_path` restrito, sem INSERT direto para `koda_api` e trigger habilitada. A migração 15 retornou `true, true, true, false, true, true`. Na compra realizada pela API como `koda_api`, o pagamento **15** gerou auditoria `INSERT` (`PENDENTE`) e `UPDATE` (`PENDENTE` → `APROVADO`) com `usuario_banco=koda_api`. **Não é necessário reaplicar as migrações no banco atual apenas para comprovar esse teste**; as instruções seguintes servem para outras instalações.

## Criar pedidos com DB_USER=koda_api (11/11/2026)

Para o backend completar a criacao de pedidos, execute a migracao especifica de permissoes:

1. Atualize o projeto com `git pull origin main`.
2. Abra o DBeaver com a conexao **postgres** no banco **koda** e confira `SELECT current_database(), current_user;`.
3. Abra [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql) e execute **todo o arquivo com Alt+X**. Confirme a transacao, se necessario.
4. Confira: `criar_pedido=true`, `criar_item=true`, `atualizar_valor_total=true`, `alterar_status_diretamente=false`, `criar_pagamento=true` e `confirmar_pagamento=true`.
5. Mantenha no Eclipse **DB_USER=koda_api** e a senha dessa conta, reinicie o backend uma vez e teste pedido/pagamento simulados com conta CLIENTE.

A migracao so concede UPDATE na coluna `pedido.valor_total` e nao modifica os pedidos existentes. Nao execute scripts de recriacao de tabelas para esta correcao.

## Corrigir a auditoria em banco existente (11/11/2026)

Mostramos que `koda_api` não possui `INSERT` direto em `auditoria_pagamento`, o que é desejável. Para evitar falha da antiga trigger ao executar como essa conta:

1. Atualize o GitHub e abra conexão **administrativa** no banco `koda`, verificando `SELECT current_database(), current_user;`.
2. Execute **todo** o arquivo [14_auditoria_privilegios.sql](../sql/14_auditoria_privilegios.sql) pelo DBeaver com **Alt+X**. Se auto-commit estiver desligado, confirme a transação.
3. Na consulta de verificação, espere `security_definer=true`, `search_path=pg_catalog, pg_temp`, `api_insert_direto=false` e trigger `tg_auditar_pagamento` existente/habilitada.
4. Como teste de integração, realize uma **nova compra simulada** com o backend efetivamente conectado como `koda_api` (configuração local `DB_USER`) e consulte o registro resultante na auditoria com conta autorizada.

A migração não recria tabelas, triggers ou compras antigas, nem concede escrita direta na auditoria à API. A publicação no GitHub não substitui a execução local.

## Triggers criadas no DBeaver

Executamos separadamente, com **Ctrl+Enter**, as funções `fn_auditar_pagamento()` e `fn_liberar_jogos_biblioteca()` e criamos as triggers `tg_auditar_pagamento` e `tg_liberar_biblioteca`. A consulta a `pg_trigger` retornou **os dois nomes**.

O script [05_triggers.sql](../sql/05_triggers.sql) agora reúne exatamente esses comandos, com `DROP TRIGGER IF EXISTS` para permitir reexecução sem duplicidade, além das consultas de conferência.

**Atualização 20/10/2026:** confirmamos auditoria de INSERT/UPDATE no pagamento 1 e no cancelamento do pagamento do pedido 2, além da liberação de Nebula Drift na biblioteca. Posteriormente, também testamos permissões negadas em sessões autenticadas e, em 11/11/2026, a auditoria do pagamento 15 executado por `koda_api`; consulte [plano de testes](plano-testes.md).

## Procedures criadas no DBeaver

Executamos individualmente as Stored Procedures `sp_confirmar_pagamento(bigint)` e `sp_cancelar_pedido(bigint)` e confirmamos seus nomes com consultas ao catálogo PostgreSQL.

- `sp_confirmar_pagamento`: valida situação e valores do pedido/pagamento; aprova o pagamento e atualiza o pedido para pago.
- `sp_cancelar_pedido`: permite cancelar somente pedidos abertos e cancela pagamentos pendentes vinculados.
- As consultas `to_regprocedure(...)` e `information_schema.routines` estão incluídas no [script 06](../sql/06_procedures.sql), que contém o código validado em nossos testes locais.

**Atualização 20/10/2026:** validamos `CALL sp_confirmar_pagamento(1)` (pedido PAGO, pagamento APROVADO e biblioteca liberada) e `CALL sp_cancelar_pedido(2)` (pedido e pagamento CANCELADOS). Na sequência, também registramos testes de erro, duplicidade e privilégios em sessões reais, descritos no [plano de testes](plano-testes.md).

## Permissões criadas no DBeaver

Confirmamos as seguintes verificações em 07, agora registradas em [07_permissoes.sql](../sql/07_permissoes.sql):

- Usuário conectado com `rolsuper` e `rolcreaterole` verdadeiros.
- Três grupos `NOLOGIN`: `koda_consulta`, `koda_operacao`, `koda_auditoria`.
- Três usuários `LOGIN`: `koda_leitor`, `koda_api`, `koda_auditor`, associados respectivamente aos três grupos.
- Grupo consulta: acesso `SELECT` em jogos e categorias, sem leitura de pedidos no teste.
- Grupo operação: leitura e inserção nas tabelas autorizadas, sem `UPDATE` direto em pedidos no teste.
- Grupo auditoria: leitura do histórico e das views, sem `UPDATE` em pagamentos no teste.
- Em 20/10/2026, `has_table_privilege` confirmou `SELECT` na tabela `auditoria_pagamento` para `koda_auditor` (true) e `UPDATE` na mesma tabela (false). É conferência da ACL, não substitui um login real.
- Privilégio `EXECUTE` das duas procedures concedido ao grupo de operação e negado ao leitor no teste de catálogo.
- Em 20/10/2026, confirmamos via `has_function_privilege` o resultado `true, true, false` para `koda_api` confirmar, `koda_api` cancelar e `koda_leitor` confirmar, respectivamente. Não equivale a um teste de sessão autenticada.

**Atualização dos testes:** configuramos as senhas localmente e confirmamos o login dos três usuários PostgreSQL via `psql`, com operações permitidas/negadas. As procedures, triggers e o pagamento simulado também foram exercitados, inclusive com `koda_api` em 11/11/2026. Essas verificações acadêmicas não equivalem a uma auditoria completa de segurança para produção.

## Relatórios com JOIN e VIEW

- Executamos no DBeaver a consulta de catálogo com `JOIN` entre `jogo`, `jogo_categoria` e `categoria`, retornando **7 linhas** (incluindo o jogo com duas categorias). Essa consulta foi incluída em [08_relatorios.sql](../sql/08_relatorios.sql).
- Confirmamos as três views após a compra de Nebula Drift: faturamento mensal (1 pedido/R$ 79,90), jogos mais vendidos (1 unidade/R$ 79,90) e vendas detalhadas (cliente e jogo). Após o cancelamento do pedido 2 de Pixel Valley, o faturamento **permaneceu em 1 pedido e R$ 79,90**.
- Consulta à biblioteca confirmou que Pixel Valley não foi liberado após cancelamento. Na sequência do desenvolvimento, também concluímos os testes de constraints, controles de acesso e backup/restore, documentados nas seções seguintes.

## Cenário de compra fictícia informado como validado (20/10/2026)

Pedido **1**: cliente fictício `cliente.teste@koda.invalid`, jogo **Nebula Drift**, valor **R$ 79,90**; pagamento **1** inserido como PENDENTE, com auditoria de INSERT confirmada. `CALL sp_confirmar_pagamento(1)` foi executado e o pedido ficou **PAGO**, com pagamento **APROVADO**. Consulta à biblioteca confirmou a liberação do jogo.

**Segundo cenário que validamos (20/10/2026):** pedido 2 de Pixel Valley, R$ 49,90, com item e pagamento pendente. Executamos `CALL sp_cancelar_pedido(2)` e confirmamos os status CANCELADO tanto no pedido quanto no pagamento. A auditoria exibiu INSERT (PENDENTE) e UPDATE (PENDENTE → CANCELADO). Nova consulta à view de faturamento manteve **1 pedido pago, R$ 79,90**.

**Consulta à biblioteca após o cancelamento:** confirmamos que apenas **Nebula Drift** foi exibido e que **Pixel Valley** não foi liberado.

**Teste de constraints (20/10/2026):** consulta às restrições da tabela `pedido` retornou linhas; executamos um bloco `DO` para tentar inserir pedido com `valor_total = -10.00` e recebemos `TESTE APROVADO: valor negativo bloqueado!`, confirmando o funcionamento do `CHECK`. O teste não deixa dados inválidos persistidos.

**Teste de UNIQUE (20/10/2026):** confirmamos a mensagem `TESTE APROVADO: pagamento duplicado bloqueado!` ao tentar `INSERT INTO pagamento (pedido_id, valor) VALUES (1, 79.90)` em bloco `DO` com tratamento de `unique_violation`. Nenhum pagamento duplicado foi gravado.

**Teste de FOREIGN KEY (20/10/2026):** confirmamos a mensagem `TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!` ao tentar inserir item com `pedido_id = -9999`; o erro `foreign_key_violation` foi tratado no bloco `DO` e o registro inválido não persistiu.

**Atualização posterior:** os cenários de erro, os testes autenticados de privilégios e o backup/restore foram executados e documentados nas seções seguintes e em [plano-testes.md](plano-testes.md). As capturas já publicadas podem ser utilizadas na apresentação.

## Backup do banco `koda` (20/10/2026)

Realizamos a exportação pelo assistente **Dump do PostgreSQL** do DBeaver, com opção de **backup completo** e formato **Custom**. Captura do log mostrou as nove tabelas exportadas e `Tarefa 'Dump do PostgreSQL' completa` às **15:38:15 (GMT-03:00)**.

**Atualização:** localizamos o arquivo `C:\\Users\\USUARIO\\dump-koda-202610201538.backup` no Windows. O banco `koda_restauracao` foi criado como destino separado. A restauração foi iniciada nele com formato **Custom**, sem `DROP` e sem `CREATE DATABASE`. O print da conclusão mostra `pg_restore` criando ACLs e **"Tarefa 'Restauração do PostgreSQL' completa" às 15:55:46 (GMT-03:00)**.

**Dados e objetos restaurados validados:** executamos consultas no `koda_restauracao` e confirmamos `current_database()` com esse nome, **6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 Stored Procedures**. Essas verificações sustentam o teste acadêmico de backup/restore. **Pendente:** revisar o log completo para eventuais avisos/erros; as consultas confirmam presença dos objetos, não execução funcional das procedures no banco restaurado.

**Restauração segura:** criar base diferente, por exemplo `koda_restauracao`, e executar a restauração do formato Custom **somente nela**. Conferir tabelas, dados, views, triggers e procedures após concluir. O backup de um banco não inclui automaticamente os roles globais; o script `07_permissoes.sql` documenta sua criação.

## Próximas verificações do professor

Para Banco de Dados II será necessário testar **JOINs e VIEWs**, **índices e constraints**, **usuários/grupos e privilégios**, **pelo menos 2 triggers**, **2 stored procedures**, **backup e restore**. Consulte a [matriz de avaliação](matriz-avaliacao.md).

## Separacao dos scripts 08 e 09 (20/10/2026)

O código que utilizamos no editor do DBeaver reunia relatórios e testes, com marcação de texto e alguns trechos truncados no registro original.

- [08_relatorios.sql](../sql/08_relatorios.sql): mantidas as cinco consultas anteriores e acrescentada a consulta de `vw_vendas_detalhadas` para cliente, jogo, valor e data da venda. Nao modifica registros.
- [09_testes.sql](../sql/09_testes.sql): consultas de conferência dos pedidos 1/2, pagamentos, auditoria, biblioteca, restricoes CHECK/UNIQUE/FK e privilegios de roles/procedures. Registramos resultados positivos no DBeaver, antes da reorganizacao.
- Scripts 08 e 09 revisados para ter um comentário breve antes de cada consulta ou teste. Removido o bloco longo de `INSERT`/`CALL` históricos do arquivo 09 para evitar reexecução de compras; os cenários e os resultados continuam em [plano-testes.md](plano-testes.md). O trecho incompleto do editor original não foi transformado em comando.
- **Nesta revisão documental, não reexecutamos esses arquivos.** Para novos testes, conferir `SELECT current_database()` e preservar o banco original. Guardar evidencias dos resultados.
