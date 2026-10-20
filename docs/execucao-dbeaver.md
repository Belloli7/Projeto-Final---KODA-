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

| Ordem | Arquivo | O que faz | Situação informada pela equipe |
|---|---|---|---|
| 00 | [00_criar_banco.sql](../sql/00_criar_banco.sql) | Cria database `koda` (executar no database `postgres`) | ✅ Equipe informou criação |
| 01 | [01_tabelas.sql](../sql/01_tabelas.sql) | Cria as 9 tabelas e constraints | ✅ Consulta mostrou 9 tabelas, segundo execução local |
| 02 | [02_indices.sql](../sql/02_indices.sql) | Cria índices adicionais | ✅ Equipe informou sucesso |
| 03 | [03_dados_exemplo.sql](../sql/03_dados_exemplo.sql) | Insere 6 jogos fictícios, categorias e vínculos | ✅ Equipe informou 6 jogos, 6 categorias e 7 vínculos exibidos no DBeaver |
| 04 | [04_views.sql](../sql/04_views.sql) | Cria views de relatórios | ✅ Equipe confirmou que as 3 views foram criadas no DBeaver |
| 05 | [05_triggers.sql](../sql/05_triggers.sql) | Cria duas triggers | ✅ Equipe confirmou as duas funções e as duas triggers no DBeaver; falta testar comportamento |
| 06 | [06_procedures.sql](../sql/06_procedures.sql) | Cria duas procedures | ✅ Equipe confirmou a criação das 2 procedures; testes funcionais pendentes |
| 07 | [07_permissoes.sql](../sql/07_permissoes.sql) | Cria roles e concede privilégios (requer administrador do banco) | ✅ Equipe confirmou criação de 3 grupos, 3 usuários, vínculos e GRANT/REVOKE no DBeaver; login real ainda não testado |
| 08 | [08_relatorios.sql](../sql/08_relatorios.sql) | Executa SELECTs de relatórios | 🧪 Parcial: JOIN de jogos/categorias confirmado com 7 linhas; relatórios de vendas ainda sem testes com pedidos pagos |

**Status não equivale a teste feito pelo assistente:** os resultados marcados como sucesso foram **informados pela equipe** ao executar no próprio DBeaver. Ainda faltam testes reprodutíveis e evidências para a entrega.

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

Resultado relatado pela equipe: criação das três views com êxito no DBeaver. A verificação de conteúdo dos relatórios com pedidos pagos **ainda não foi executada**.

## Triggers criadas no DBeaver

A equipe executou separadamente, com **Ctrl+Enter**, as funções `fn_auditar_pagamento()` e `fn_liberar_jogos_biblioteca()`, e criou as triggers `tg_auditar_pagamento` e `tg_liberar_biblioteca`. A consulta a `pg_trigger` retornou **os dois nomes**.

O script [05_triggers.sql](../sql/05_triggers.sql) agora reúne exatamente esses comandos, com `DROP TRIGGER IF EXISTS` para permitir reexecução sem duplicidade, além das consultas de conferência.

**Atualização 20/10/2026:** a equipe confirmou auditoria de INSERT com status PENDENTE e liberação automática de Nebula Drift na biblioteca após pagamento aprovado. Falta conferir o registro de UPDATE na auditoria.

## Procedures criadas no DBeaver

A equipe executou individualmente as Stored Procedures `sp_confirmar_pagamento(bigint)` e `sp_cancelar_pedido(bigint)` e confirmou seus nomes com consultas ao catálogo PostgreSQL.

- `sp_confirmar_pagamento`: valida situação e valores do pedido/pagamento; aprova o pagamento e atualiza o pedido para pago.
- `sp_cancelar_pedido`: permite cancelar somente pedidos abertos e cancela pagamentos pendentes vinculados.
- As consultas `to_regprocedure(...)` e `information_schema.routines` estão incluídas no [script 06](../sql/06_procedures.sql), que contém o código informado como funcional pela equipe.

**Atualização 20/10/2026:** a equipe executou `CALL sp_confirmar_pagamento(1)` com pagamento fictício de R$ 79,90; confirmou pedido PAGO, pagamento APROVADO e jogo liberado na biblioteca. Ainda faltam `sp_cancelar_pedido`, testes de erros e duplicidade.

## Permissões criadas no DBeaver

A equipe confirmou as seguintes verificações em 07, agora registradas em [07_permissoes.sql](../sql/07_permissoes.sql):

- Usuário conectado com `rolsuper` e `rolcreaterole` verdadeiros.
- Três grupos `NOLOGIN`: `koda_consulta`, `koda_operacao`, `koda_auditoria`.
- Três usuários `LOGIN`: `koda_leitor`, `koda_api`, `koda_auditor`, associados respectivamente aos três grupos.
- Grupo consulta: acesso `SELECT` em jogos e categorias, sem leitura de pedidos no teste.
- Grupo operação: leitura e inserção nas tabelas autorizadas, sem `UPDATE` direto em pedidos no teste.
- Grupo auditoria: leitura do histórico e das views, sem `UPDATE` em pagamentos no teste.
- Privilégio `EXECUTE` das duas procedures concedido ao grupo de operação e negado ao leitor no teste de catálogo.

**Faltam:** configuração privada de senhas, teste real de login com as três contas (além da checagem das ACLs), revisão da segurança da aplicação e execução funcional de pagamentos para validar procedures e triggers.

## Relatórios com JOIN e VIEW

- A equipe executou no DBeaver a consulta de catálogo com `JOIN` entre `jogo`, `jogo_categoria` e `categoria`, retornando **7 linhas** (incluindo o jogo com duas categorias). Essa consulta foi incluída em [08_relatorios.sql](../sql/08_relatorios.sql).
- A equipe confirmou Nebula Drift na biblioteca após o pedido 1 ser pago. **Pendente:** testar os relatórios de vendas, faturamento e jogos mais vendidos após a compra.
- Próximo passo sugerido: consultar UPDATE na auditoria do pagamento 1 e conferir as views de vendas e faturamento.

## Cenário de compra fictícia informado como validado (20/10/2026)

Pedido **1**: cliente fictício `cliente.teste@koda.invalid`, jogo **Nebula Drift**, valor **R$ 79,90**; pagamento **1** inserido como PENDENTE, com auditoria de INSERT confirmada. `CALL sp_confirmar_pagamento(1)` foi executado e o pedido ficou **PAGO**, com pagamento **APROVADO**. Consulta à biblioteca confirmou a liberação do jogo.

**Pendências:** consultar auditoria de UPDATE da aprovação, validar views de faturamento/vendas, testar `sp_cancelar_pedido` e cenários de falha; guardar capturas para apresentação. Mais detalhes em [plano-testes.md](plano-testes.md).

## Próximas verificações do professor

Para Banco de Dados II será necessário testar **JOINs e VIEWs**, **índices e constraints**, **usuários/grupos e privilégios**, **pelo menos 2 triggers**, **2 stored procedures**, **backup e restore**. Consulte a [matriz de avaliação](matriz-avaliacao.md).
