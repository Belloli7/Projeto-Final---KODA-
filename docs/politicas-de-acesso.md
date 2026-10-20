# Segurança e política de acesso inicial

Arquivo: [07_permissoes.sql](../sql/07_permissoes.sql).

- **koda_consulta / koda_leitor:** SELECT em catálogo.
- **koda_operacao / koda_api:** SELECT nas tabelas operacionais; INSERT em contas, pedidos, itens e pagamentos; edição limitada de campos de conta; EXECUTE nas procedures aprovadas.
- **koda_auditoria / koda_auditor:** SELECT nas views gerenciais e auditoria.
- **Nenhuma senha** é armazenada no Git; configurar por meio de `\password` no psql.
- O usuário PostgreSQL que gerencia migrações deve ser separado do usuário usado pela API.

> [!WARNING]
> **Configuração acadêmica, não pronta para produção.** As permissões de INSERT em pedido/pagamento e a futura API precisam reforço para impedir mudanças de estado forjadas; implementar controles de sessão e propriedade do pedido, restrições adicionais no banco, isolamento do schema e menor privilégio. Não expor o backend na internet antes disso.

## Exemplos de teste de privilégios
Conecte-se como `koda_leitor` e tente executar `SELECT * FROM jogo` (permitido) e `DELETE FROM jogo` (esperado: negado). Como `koda_auditor`, o acesso às views deve funcionar; alterações em pagamentos devem ser negadas.


## Resultados dos testes autenticados — 20/10/2026

**Ambiente:** SQL Shell (`psql`) conectado ao banco `koda`. A equipe criou senhas privadas de cada usuário com `\password` pelo administrador `postgres` e confirmou `SELECT current_user, current_database();` em cada sessão.

| Grupo (NOLOGIN) | Usuário (LOGIN) | Teste permitido | Teste negado | Situação |
|---|---|---|---|---|
| `koda_consulta` | `koda_leitor` | `SELECT id, titulo, preco FROM jogo;` — 6 jogos | `SELECT * FROM pedido;` — permissão negada | ✅ |
| `koda_operacao` | `koda_api` | `SELECT id, status, valor_total FROM pedido;` — 2 pedidos | `UPDATE pedido SET status = 'ABERTO' WHERE id = -9999;` — permissão negada | ✅ |
| `koda_auditoria` | `koda_auditor` | `SELECT * FROM auditoria_pagamento;` — 4 eventos; `SELECT * FROM vw_faturamento_mensal;` — R$ 79,90 em outubro/2026 | `SELECT * FROM pedido;` e `UPDATE pagamento SET status = 'PENDENTE' WHERE id = -9999;` — permissão negada | ✅ |

Os UPDATEs negativos usaram um ID inexistente para não atingir dados reais e o SGBD bloqueou a execução pela ausência de privilégio. Os privilégios `INSERT` e `EXECUTE` do `koda_api` foram inspecionados no catálogo, mas **não** exercitados por esse login em uma transação real. Estes cenários demonstram uma política **acadêmica** de privilégios; não significam proteção pronta para internet/produção.

As senhas não devem constar do README, scripts SQL, screenshots ou commits. Reprodução e saídas resumidas: [plano de testes](plano-testes.md).
