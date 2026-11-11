# BDII — Evidências do Banco de Dados II (KODA)

**Situação em 26/10/2026:** **10 de 10 capturas PNG reunidas, conferidas e publicadas no GitHub**. Esta pasta reúne evidências da execução local do PostgreSQL que produzimos durante os testes, complementando os [scripts SQL](../../../sql/), o [plano de testes](../../plano-testes.md) e a [matriz de avaliação](../../matriz-avaliacao.md).

| Evidência | O que demonstra |
|---|---|
| [BD01-tabelas-koda.png](BD01-tabelas-koda.png) | Listagem das nove tabelas do esquema `public` no banco `koda`. |
| [BD02-modelo-relacional-koda.png](BD02-modelo-relacional-koda.png) | Diagrama ER do esquema `public`, com tabelas, chaves e relacionamentos (e três VIEWs). |
| [BD03-consulta-join-koda.png](BD03-consulta-join-koda.png) | Consulta JOIN de jogos e categorias, com sete linhas retornadas. |
| [BD04-view-faturamento-koda.png](BD04-view-faturamento-koda.png) | Resultado da VIEW `vw_faturamento_mensal`: um pedido pago e R$ 79,90 de faturamento. |
| [BD05-trigger-auditoria-koda.png](BD05-trigger-auditoria-koda.png) | Consulta aos quatro registros de auditoria de pagamentos (`INSERT` e `UPDATE`). |
| [BD06-procedures-koda.png](BD06-procedures-koda.png) | Listagem das duas stored procedures existentes no banco. |
| [BD07-permissoes-koda.png](BD07-permissoes-koda.png) | Consulta dos três usuários do PostgreSQL e seus privilégios. |
| [BD08-restauracao-koda.png](BD08-restauracao-koda.png) | Dados do banco restaurado `koda_restauracao`: 6 jogos, 2 pedidos e 2 pagamentos. |
| [BD09-objetos-restaurados-koda.png](BD09-objetos-restaurados-koda.png) | Objetos de `koda_restauracao`: 3 VIEWs, 2 triggers e 2 procedures. |
| [BD10-arquivo-backup-koda.png](BD10-arquivo-backup-koda.png) | Propriedades do arquivo de backup de 20/10/2026, com 36,0 KB. |

## Como utilizar na entrega

Os nomes `BD01` a `BD10` identificam os prints. O conteúdo é original das capturas que realizamos no DBeaver, não uma simulação ou imagem gerada.

**Limites da comprovação:**

- BD05 mostra registros de auditoria; o funcionamento dos gatilhos em execução já foi testado separadamente, conforme o plano de testes.
- BD06 demonstra a presença das procedures; não demonstra, isoladamente, todos os caminhos de execução.
- BD07 lista permissões; os testes de login e operações autorizadas/negadas foram registrados no plano de testes.
- BD08 e BD09 mostram dados e objetos presentes em `koda_restauracao`; BD10 registra a existência do arquivo `.backup`. Essas capturas **não substituem o log integral do `pg_restore`**, que não foi recuperado.
- **Não publicar o arquivo binário `.backup`**, credenciais, senhas, arquivos `.env` nem dados pessoais.

Os oito critérios técnicos de Banco de Dados II estão concluídos no acompanhamento do projeto; **a nota depende da avaliação do professor**, e documentos/evidências adicionais podem ser exigidos.
