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

| Ordem | Arquivo | O que faz | Evidência documentada |
|---|---|---|---|
| 00 | [00_criar_banco.sql](../sql/00_criar_banco.sql) | Cria o banco `koda` (executar no banco `postgres`) | ✅ Criação documentada |
| 01 | [01_tabelas.sql](../sql/01_tabelas.sql) | Cria as 9 tabelas e constraints | ✅ Consulta mostrou 9 tabelas, segundo execução local |
| 02 | [02_indices.sql](../sql/02_indices.sql) | Cria índices adicionais | ✅ Execução documentada |
| 03 | [03_dados_exemplo.sql](../sql/03_dados_exemplo.sql) | Insere jogos fictícios, categorias e vínculos | ✅ 6 jogos, 6 categorias e 7 vínculos conferidos |
| 04 | [04_views.sql](../sql/04_views.sql) | Cria views de relatórios | ✅ 3 views e consultas de relatórios documentadas |
| 05 | [05_triggers.sql](../sql/05_triggers.sql) | Cria duas triggers | ✅ 2 triggers e eventos de auditoria/biblioteca documentados |
| 06 | [06_procedures.sql](../sql/06_procedures.sql) | Cria duas procedures | ✅ 2 procedures e testes de confirmação/cancelamento documentados, incluindo rejeições esperadas |
| 07 | [07_permissoes.sql](../sql/07_permissoes.sql) | Cria roles e concede privilégios (requer administrador) | ✅ 3 grupos, 3 usuários e testes de GRANT/REVOKE e login documentados |
| 08 | [08_relatorios.sql](../sql/08_relatorios.sql) | Relatórios com JOIN e VIEWs | ✅ JOIN com 7 linhas e 3 views conferidos |
| 09 | [09_testes.sql](../sql/09_testes.sql) | Consultas, constraints e privilégios | ✅ Cenários SQL documentados; INSERT/CALL de testes concluídos permanecem comentados para evitar repetição |

**Limites dos resultados:** os indicadores de sucesso se referem a execuções locais documentadas no [plano de testes](plano-testes.md). As nove validações de `sql/10_validar_modelo.sql` foram reexecutadas no DBeaver em 20/11/2026 sobre o esquema atual de 48 colunas, sem divergências nos resultados informados.

## Script 16 — permissões da edição de jogos

No banco `koda` já configurado com os scripts 13 a 15, execute apenas [`sql/16_edicao_jogos.sql`](../sql/16_edicao_jogos.sql) como administrador no DBeaver, usando Alt+X. O script é repetível e concede `UPDATE (titulo, descricao, preco, imagem_url)` sobre `jogo` e `DELETE` em `jogo_categoria` para substituir vínculos. O `INSERT` em `jogo_categoria` já é concedido no script 13. Os seis resultados de verificação devem ser `true`.

**Evidência local da edição:** a migração 16 foi aplicada no banco `koda` e as seis verificações de privilégios retornaram `true`. Em 20/11/2026, a edição de Noite no Farol (ID 4) pelo endpoint `PUT /api/admin/jogos/4` retornou HTTP 200 e atualizou o preço de R$ 39,90 para R$ 40,90. A consulta SQL confirmou o preço atual em `jogo` e a preservação dos preços históricos de `item_pedido` (IDs 8, 26 e 62, todos em R$ 39,90). O preço do catálogo foi depois restaurado a R$ 39,90 e a consulta final confirmou os registros históricos intactos. Consulte o [registro detalhado da evidência](evidencias/edicao-admin-preco.md). As seis capturas HTTP e SQL estão versionadas em [evidencias/edicao-admin-preco/](evidencias/edicao-admin-preco/) e relacionadas no [registro detalhado](evidencias/edicao-admin-preco.md). O script 16 não altera jogos nem a estrutura, mantendo 9 tabelas e 48 colunas; em outro banco, deve ser executado por administrador antes do endpoint `PUT /api/admin/jogos/{id}`.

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

**Resultados documentados:** as três VIEWs foram conferidas em cenário de compra simulada e cancelamento. A view de faturamento apresentou **1 pedido pago e R$ 79,90** no período de referência dos dados de teste.

## Migrações 14 e 15 — verificações

As migrações 14 e 15 possuem registros de execução no banco `koda`. A auditoria utiliza proprietário `postgres`, `SECURITY DEFINER`, `search_path` restrito, sem INSERT direto para `koda_api` e com trigger habilitada. As verificações de privilégios da migração 15 retornaram `true, true, true, false, true, true`. O pagamento de teste 15 gerou registros `INSERT` (`PENDENTE`) e `UPDATE` (`PENDENTE` → `APROVADO`) com `usuario_banco=koda_api`. Não é necessário reaplicar migrações já instaladas; as instruções seguintes servem para novas instalações.

## Criar pedidos com DB_USER=koda_api

Para o backend completar a criacao de pedidos, execute a migracao especifica de permissoes:

1. Atualize o projeto com `git pull origin main`.
2. Abra o DBeaver com a conexao **postgres** no banco **koda** e confira `SELECT current_database(), current_user;`.
3. Abra [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql) e execute **todo o arquivo com Alt+X**. Confirme a transacao, se necessario.
4. Confira: `criar_pedido=true`, `criar_item=true`, `atualizar_valor_total=true`, `alterar_status_diretamente=false`, `criar_pagamento=true` e `confirmar_pagamento=true`.
5. Mantenha no Eclipse **DB_USER=koda_api** e a senha dessa conta, reinicie o backend uma vez e teste pedido/pagamento simulados com conta CLIENTE.

A migracao so concede UPDATE na coluna `pedido.valor_total` e nao modifica os pedidos existentes. Nao execute scripts de recriacao de tabelas para esta correcao.

## Corrigir a auditoria em banco existente

A conta `koda_api` não possui `INSERT` direto em `auditoria_pagamento`, conforme a política de acesso. Para evitar falhas na auditoria ao executar com essa conta:

1. Atualize o GitHub e abra conexão **administrativa** no banco `koda`, verificando `SELECT current_database(), current_user;`.
2. Execute **todo** o arquivo [14_auditoria_privilegios.sql](../sql/14_auditoria_privilegios.sql) pelo DBeaver com **Alt+X**. Se auto-commit estiver desligado, confirme a transação.
3. Na consulta de verificação, espere `security_definer=true`, `search_path=pg_catalog, pg_temp`, `api_insert_direto=false` e trigger `tg_auditar_pagamento` existente/habilitada.
4. Como teste de integração, realize uma **nova compra simulada** com o backend efetivamente conectado como `koda_api` (configuração local `DB_USER`) e consulte o registro resultante na auditoria com conta autorizada.

A migração não recria tabelas, triggers ou compras antigas, nem concede escrita direta na auditoria à API. A publicação no GitHub não substitui a execução local.

## Triggers criadas no DBeaver

As funções `fn_auditar_pagamento()` e `fn_liberar_jogos_biblioteca()` e as triggers `tg_auditar_pagamento` e `tg_liberar_biblioteca` estão documentadas no [script 05](../sql/05_triggers.sql). A consulta a `pg_trigger` confirmou a existência das duas triggers no banco de teste.

O script [05_triggers.sql](../sql/05_triggers.sql) agora reúne exatamente esses comandos, com `DROP TRIGGER IF EXISTS` para permitir reexecução sem duplicidade, além das consultas de conferência.

**Resultados da auditoria:** há registros de INSERT/UPDATE em pagamentos, cancelamento e liberação de jogos na biblioteca. As permissões negadas e a auditoria do pagamento de teste executado com `koda_api` estão documentadas no [plano de testes](plano-testes.md).

## Procedures criadas no DBeaver

As stored procedures `sp_confirmar_pagamento(bigint)` e `sp_cancelar_pedido(bigint)` foram verificadas com consultas ao catálogo PostgreSQL.

- `sp_confirmar_pagamento`: valida situação e valores do pedido/pagamento; aprova o pagamento e atualiza o pedido para pago.
- `sp_cancelar_pedido`: permite cancelar somente pedidos abertos e cancela pagamentos pendentes vinculados.
- As consultas `to_regprocedure(...)` e `information_schema.routines` integram o [script 06](../sql/06_procedures.sql), que contém as procedures documentadas.

**Resultados das procedures:** `CALL sp_confirmar_pagamento(1)` produziu pedido PAGO, pagamento APROVADO e biblioteca liberada; `CALL sp_cancelar_pedido(2)` produziu pedido e pagamento CANCELADOS. Os testes negativos de duplicidade e privilégio estão no [plano de testes](plano-testes.md).

## Permissões criadas no DBeaver

As seguintes verificações estão documentadas em [07_permissoes.sql](../sql/07_permissoes.sql):

- Usuário conectado com `rolsuper` e `rolcreaterole` verdadeiros.
- Três grupos `NOLOGIN`: `koda_consulta`, `koda_operacao`, `koda_auditoria`.
- Três usuários `LOGIN`: `koda_leitor`, `koda_api`, `koda_auditor`, associados respectivamente aos três grupos.
- Grupo consulta: acesso `SELECT` em jogos e categorias, sem leitura de pedidos no teste.
- Grupo operação: leitura e inserção nas tabelas autorizadas, sem `UPDATE` direto em pedidos no teste.
- Grupo auditoria: leitura do histórico e das views, sem `UPDATE` em pagamentos no teste.
- `has_table_privilege` retornou `true` para SELECT na auditoria por `koda_auditor` e `false` para UPDATE. Trata-se de inspeção da ACL, não de sessão autenticada.
- Privilégio `EXECUTE` das duas procedures concedido ao grupo de operação e negado ao leitor no teste de catálogo.
- `has_function_privilege` retornou `true, true, false` para permissões de `koda_api` confirmar/cancelar e de `koda_leitor` confirmar, respectivamente. A consulta não equivale a teste de sessão autenticada.

**Verificações de privilégios:** os logins das três contas PostgreSQL e as operações permitidas/negadas foram documentados em sessões `psql`. Também existem registros de tests de procedures, triggers e pagamento simulado com `koda_api`. Essas verificações acadêmicas não substituem uma auditoria de segurança para produção.

## Relatórios com JOIN e VIEW

- A consulta SQL de catálogo com `JOIN` entre `jogo`, `jogo_categoria` e `categoria` retornou **7 linhas** no cenário de teste, incluindo um jogo associado a duas categorias. Consulte [08_relatorios.sql](../sql/08_relatorios.sql).
- No cenário de compra de Nebula Drift, as três views apresentaram faturamento mensal (1 pedido/R$ 79,90), jogos mais vendidos (1 unidade/R$ 79,90) e vendas detalhadas (cliente e jogo). Após o cancelamento do pedido 2 de Pixel Valley, o faturamento **permaneceu em 1 pedido e R$ 79,90**.
- Consulta à biblioteca confirmou que Pixel Valley não foi liberado após cancelamento. Os testes de constraints, controles de acesso e backup/restore também foram documentados nas seções seguintes.

## Cenário de compra fictícia documentado

Pedido **1**: cliente fictício `cliente.teste@koda.invalid`, jogo **Nebula Drift**, valor **R$ 79,90**; pagamento **1** inserido como PENDENTE, com auditoria de INSERT confirmada. `CALL sp_confirmar_pagamento(1)` foi executado e o pedido ficou **PAGO**, com pagamento **APROVADO**. Consulta à biblioteca confirmou a liberação do jogo.

**Segundo cenário de teste:** o pedido 2 de Pixel Valley (R$ 49,90) possuía pagamento pendente. `CALL sp_cancelar_pedido(2)` levou pedido e pagamento ao estado CANCELADO. A auditoria registrou INSERT PENDENTE e UPDATE PENDENTE → CANCELADO, mantendo **1 pedido pago e R$ 79,90** na view de faturamento.

**Consulta à biblioteca após o cancelamento:** o resultado documentado apresentou apenas **Nebula Drift**, sem liberação de **Pixel Valley**.

**Teste de constraints:** um bloco `DO` tentou inserir pedido com `valor_total = -10.00`, e o PostgreSQL retornou `TESTE APROVADO: valor negativo bloqueado!` pelo `CHECK`. Nenhum registro inválido foi persistido.

**Teste de UNIQUE:** uma tentativa de pagamento duplicado para o pedido 1 retornou `TESTE APROVADO: pagamento duplicado bloqueado!` em bloco `DO` com tratamento de `unique_violation`. Não houve inserção duplicada.

**Teste de FOREIGN KEY:** uma tentativa de item com pedido inexistente retornou `TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!` em bloco `DO`. Nenhum item inválido foi persistido.

**Outras evidências:** os testes de erro, logins de privilégio e backup/restore constam do [plano de testes](plano-testes.md) e das capturas publicadas.

## Backup do banco `koda`

A exportação foi realizada pelo assistente **Dump do PostgreSQL** do DBeaver, com **backup completo** em formato **Custom**. A captura do log apresenta nove tabelas exportadas e a mensagem `Tarefa 'Dump do PostgreSQL' completa`. O horário da captura permanece registrado na evidência original.

**Restauração documentada:** um backup em formato **Custom** foi restaurado no banco separado `koda_restauracao`, sem excluir a base original. O registro do DBeaver mostra conclusão da tarefa de `pg_restore`. As [evidências de Banco de Dados II](evidencias/BDII/README.md) apresentam os objetos e o arquivo de backup; o log integral da restauração não foi anexado.

**Dados e objetos restaurados:** as consultas no `koda_restauracao` verificaram **6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 Stored Procedures**. As consultas comprovam a presença dos objetos, não a execução funcional de todas as procedures no banco restaurado. O log integral pode ser revisado para eventuais avisos.

**Restauração segura:** criar base diferente, por exemplo `koda_restauracao`, e executar a restauração do formato Custom **somente nela**. Conferir tabelas, dados, views, triggers e procedures após concluir. O backup de um banco não inclui automaticamente os roles globais; o script `07_permissoes.sql` documenta sua criação.

## Abrangência das verificações de Banco de Dados II

As evidências registradas abrangem **JOINs e VIEWs**, **índices e constraints**, **usuários/grupos e privilégios**, **duas triggers**, **duas stored procedures** e **backup com restauração em banco separado**. Os resultados e limites de cada comprovação estão no [plano de testes](plano-testes.md); a avaliação acadêmica compete aos professores.

## Separação dos scripts 08 e 09

O texto original do editor do DBeaver reunia relatórios e testes, incluindo marcações e alguns trechos truncados; os arquivos SQL versionados apresentam os comandos organizados.

- [08_relatorios.sql](../sql/08_relatorios.sql): mantidas as cinco consultas anteriores e acrescentada a consulta de `vw_vendas_detalhadas` para cliente, jogo, valor e data da venda. Nao modifica registros.
- [09_testes.sql](../sql/09_testes.sql): consultas de conferência de pedidos, pagamentos, auditoria, biblioteca, constraints CHECK/UNIQUE/FK e privilégios, com resultados documentados no [plano de testes](plano-testes.md).
- Os scripts 08 e 09 incluem comentários explicativos. Os comandos de modificação histórica de pedidos permanecem fora do script 09 para evitar reexecução indevida; os resultados correspondentes ficam no [plano de testes](plano-testes.md).
- Para novos testes, confirmar `SELECT current_database()` e preservar o banco original. Registrar evidências específicas de qualquer nova execução.
