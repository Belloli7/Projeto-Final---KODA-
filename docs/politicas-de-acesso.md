# Segurança e política de acesso inicial

## Permissões de atualização de pedidos com koda_api

O backend insere registros em `pedido` e `item_pedido` e atualiza `pedido.valor_total`. O script `07_permissoes.sql` concede a permissão necessária; em **bancos existentes**, a migração [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql) garante `UPDATE (valor_total)` para `koda_operacao`, sem permitir alteração direta de `pedido.status`. O script é repetível e não modifica dados existentes. A publicação no GitHub não executa automaticamente a migração em outras instalações.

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


## Resultados dos testes autenticados

**Ambiente:** SQL Shell (`psql`) conectado ao banco `koda`. Os logins de teste utilizam senhas privadas configuradas administrativamente, com conferência por `SELECT current_user, current_database();` em cada sessão.

| Grupo (NOLOGIN) | Usuário (LOGIN) | Teste permitido | Teste negado | Situação |
|---|---|---|---|---|
| `koda_consulta` | `koda_leitor` | `SELECT id, titulo, preco FROM jogo;` — 6 jogos | `SELECT * FROM pedido;` — permissão negada | ✅ |
| `koda_operacao` | `koda_api` | `SELECT id, status, valor_total FROM pedido;` — 2 pedidos | `UPDATE pedido SET status = 'ABERTO' WHERE id = -9999;` — permissão negada | ✅ |
| `koda_auditoria` | `koda_auditor` | `SELECT * FROM auditoria_pagamento;` — 4 eventos; `SELECT * FROM vw_faturamento_mensal;` — R$ 79,90 em outubro/2026 | `SELECT * FROM pedido;` e `UPDATE pagamento SET status = 'PENDENTE' WHERE id = -9999;` — permissão negada | ✅ |

Os UPDATEs negativos utilizaram um ID inexistente para evitar alterações em dados reais e foram recusados por falta de privilégio. Os privilégios `INSERT` e `EXECUTE` de `koda_api` foram consultados no catálogo; o teste de compra pela API sob esse login está documentado separadamente no [plano de testes](plano-testes.md). Trata-se de uma política acadêmica de privilégios, não de proteção pronta para produção.

As senhas não devem constar do README, scripts SQL, screenshots ou commits. Reprodução e saídas resumidas: [plano de testes](plano-testes.md).

## Auditoria e privilégios

A consulta `has_table_privilege('koda_api', 'public.auditoria_pagamento', 'INSERT')` retorna `false` na configuração documentada. Isso é intencional: a trigger registra a auditoria, não a conta da API. A função exige contexto de execução com privilégios apropriados.

O script [14_auditoria_privilegios.sql](../sql/14_auditoria_privilegios.sql) substitui a função sem apagar triggers nem dados, configura `SECURITY DEFINER`, restringe `search_path` e revoga EXECUTE de `PUBLIC`. A verificação local documentada confirmou proprietário `postgres`, `security_definer=true`, ausência de INSERT direto para a API e trigger ativa, incluindo auditoria de pagamento sob `koda_api`. Em outra instalação, a migração deve ser aplicada por um administrador autorizado.
