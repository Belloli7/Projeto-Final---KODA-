# Segurança e política de acesso inicial

## Atualizacao de pedidos com koda_api — 11/11/2026

O backend executa INSERT em `pedido` e `item_pedido` e depois `UPDATE pedido SET valor_total = ...`. A politica original concedia INSERT, mas nao UPDATE em `pedido.valor_total`, causando falha na criacao de pedidos ao usar `DB_USER=koda_api`. O script de instalacao `07_permissoes.sql` foi corrigido. Para **bancos existentes**, executar [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql) como administrador no banco `koda`. Apenas `UPDATE (valor_total)` e concedido ao grupo `koda_operacao`, sem UPDATE direto em `pedido.status`. A migracao nao altera dados e pode ser repetida. **A equipe executou a migração 15 e validou a compra sob `koda_api` em 11/11/2026.** A publicação no GitHub não altera outros bancos automaticamente.

Arquivos: [07_permissoes.sql](../sql/07_permissoes.sql), [05_triggers.sql](../sql/05_triggers.sql), [14_auditoria_privilegios.sql](../sql/14_auditoria_privilegios.sql) e [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql).

- **koda_consulta / koda_leitor:** SELECT em catálogo.
- **koda_operacao / koda_api:** SELECT nas tabelas operacionais; INSERT em contas, pedidos, itens e pagamentos; UPDATE restrito a campos de perfil, `pedido.valor_total` e permissões de catálogo do script 13; EXECUTE nas procedures aprovadas. Não tem UPDATE direto de status de pedidos/pagamentos.
- **koda_auditoria / koda_auditor:** SELECT nas views gerenciais e auditoria.
- **Auditoria por trigger:** `koda_api` não recebe `INSERT` direto em `auditoria_pagamento`. A função `fn_auditar_pagamento()` utiliza `SECURITY DEFINER` com proprietário confiável e `search_path` restrito para registrar automaticamente os eventos.
- **Nenhuma senha** é armazenada no Git; configurar por meio de `\password` no psql.
- O usuário PostgreSQL que gerencia migrações deve ser separado do usuário usado pela API.

> [!WARNING]
> **Configuração acadêmica, não pronta para produção.** As permissões de INSERT em pedido/pagamento e a API existente precisam reforço para impedir mudanças de estado forjadas; implementar controles de sessão e propriedade do pedido, restrições adicionais no banco, isolamento do schema e menor privilégio. Não expor o backend na internet antes disso.

## Exemplos de teste de privilégios
Conecte-se como `koda_leitor` e tente executar `SELECT * FROM jogo` (permitido) e `DELETE FROM jogo` (esperado: negado). Como `koda_auditor`, o acesso às views deve funcionar; alterações em pagamentos devem ser negadas.


## Resultados dos testes autenticados — 20/10/2026

**Ambiente:** SQL Shell (`psql`) conectado ao banco `koda`. A equipe criou senhas privadas de cada usuário com `\password` pelo administrador `postgres` e confirmou `SELECT current_user, current_database();` em cada sessão.

| Grupo (NOLOGIN) | Usuário (LOGIN) | Teste permitido | Teste negado | Situação |
|---|---|---|---|---|
| `koda_consulta` | `koda_leitor` | `SELECT id, titulo, preco FROM jogo;` — 6 jogos | `SELECT * FROM pedido;` — permissão negada | ✅ |
| `koda_operacao` | `koda_api` | `SELECT id, status, valor_total FROM pedido;` — 2 pedidos | `UPDATE pedido SET status = 'ABERTO' WHERE id = -9999;` — permissão negada | ✅ |
| `koda_auditoria` | `koda_auditor` | `SELECT * FROM auditoria_pagamento;` — 4 eventos; `SELECT * FROM vw_faturamento_mensal;` — R$ 79,90 em outubro/2026 | `SELECT * FROM pedido;` e `UPDATE pagamento SET status = 'PENDENTE' WHERE id = -9999;` — permissão negada | ✅ |

Os UPDATEs negativos usaram um ID inexistente para não atingir dados reais e o SGBD bloqueou a execução pela ausência de privilégio. Os privilégios `INSERT` e `EXECUTE` do `koda_api` foram inspecionados no catálogo, mas **não** exercitados por esse login em uma transação real naquela data; o fluxo foi posteriormente validado com `koda_api` em 11/11/2026. Estes cenários demonstram uma política **acadêmica** de privilégios; não significam proteção pronta para internet/produção.

As senhas não devem constar do README, scripts SQL, screenshots ou commits. Reprodução e saídas resumidas: [plano de testes](plano-testes.md).

## Diagnóstico e correção preparada — 11/11/2026

A consulta local enviada pela equipe confirmou `has_table_privilege('koda_api', 'public.auditoria_pagamento', 'INSERT') = false`. Esse resultado deve permanecer **false**: apenas a trigger é responsável pela escrita da auditoria. Como a definição anterior usava as permissões do invocador, existe risco de falha ao efetuar pagamento quando o Spring Boot conectar como `koda_api`.

O script [14_auditoria_privilegios.sql](../sql/14_auditoria_privilegios.sql) substitui apenas a definição da função, preservando triggers e dados, verifica o proprietário, configura `SECURITY DEFINER`, restringe `search_path` e revoga EXECUTE de `PUBLIC`. A função precisa pertencer a um usuário confiável com permissão de INSERT na auditoria. **Executado e comprovado pela equipe em 11/11/2026:** proprietário `postgres`, `security_definer=true`, `api_insert_direto=false`, trigger ativa e pagamento 15 auditado sob `koda_api`. Para outra instalação a migração continua necessária.
