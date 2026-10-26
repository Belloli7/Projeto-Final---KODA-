# Evidências — Banco de Dados II (KODA)

Esta pasta destina-se às **capturas reais dos testes do PostgreSQL feitas pela equipe em 26/10/2026** no DBeaver. Os dez prints foram conferidos na conversa, mas **as imagens PNG precisam ser enviadas a esta pasta antes de serem consideradas publicadas no GitHub**.

| Arquivo PNG | Evidência |
|---|---|
| `BD01-tabelas-koda.png` | Consulta à estrutura: nove tabelas do esquema `public` |
| `BD02-modelo-relacional-koda.png` | Diagrama ER das tabelas e associações, com as três VIEWs |
| `BD03-consulta-join-koda.png` | Relatório com JOIN entre `jogo`, `jogo_categoria` e `categoria` (sete linhas) |
| `BD04-view-faturamento-koda.png` | VIEW `vw_faturamento_mensal`: um pedido pago, faturamento 79,90 |
| `BD05-trigger-auditoria-koda.png` | Auditoria de pagamentos: quatro registros de INSERT e UPDATE |
| `BD06-procedures-koda.png` | Listagem de `sp_cancelar_pedido` e `sp_confirmar_pagamento` |
| `BD07-permissoes-koda.png` | Três perfis de login e direitos de consulta/atualização |
| `BD08-restauracao-koda.png` | Banco **`koda_restauracao`**, seis jogos, dois pedidos, dois pagamentos |
| `BD09-objetos-restaurados-koda.png` | Banco **`koda_restauracao`**, três VIEWs, duas triggers e duas procedures |
| `BD10-arquivo-backup-koda.png` | Propriedades do arquivo de backup, criado em 20/10/2026 às 15:38 |

## Limites destas evidências

- As capturas de consulta mostram os resultados observados; **não substituem os scripts SQL**, mantidos em [`sql/`](../../../sql/).
- O arquivo de backup `.backup` **não deve ser publicado**, pois pode conter dados do banco.
- O print das propriedades do backup comprova a existência do arquivo, mas **não sua integridade**; as evidências BD08–BD09 comprovam que os dados e objetos estão presentes no banco restaurado, não substituindo o log original de `pg_restore`, que não foi localizado.
- Os testes de roles e procedures foram registrados no [plano de testes](../../plano-testes.md); os prints BD06–BD07 demonstram existência e privilégios, **não todas as execuções**.
- Não publicar senhas, credenciais, `.env` nem informações pessoais de terceiros.

**Situação:** estrutura preparada; após o envio dos dez PNGs, atualizar este registro com links para as imagens.
