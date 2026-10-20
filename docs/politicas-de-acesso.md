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
