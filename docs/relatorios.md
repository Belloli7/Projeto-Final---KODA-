# Relatórios — Banco de Dados II

**Scripts:** [views](../sql/04_views.sql) e [SELECTs](../sql/08_relatorios.sql).

**Escopo:** RF10 corresponde a **consultas SQL feitas diretamente no PostgreSQL por DBeaver/psql**, conforme a frente de Banco de Dados II. Não há controller, endpoint REST administrativo ou tela React para emitir relatórios. Consulte os [requisitos](requisitos.md).

| Relatório | Base SQL | Métricas |
|---|---|---|
| Vendas por cliente | `vw_vendas_detalhadas` JOIN `usuario` | Pedidos distintos e total |
| Faturamento mensal | `vw_faturamento_mensal` (com JOIN interno) | Número de pedidos pagos, faturamento |
| Jogos mais vendidos | `vw_jogos_mais_vendidos` JOIN `jogo` | Unidades, receita e preço atual |
| Jogos na biblioteca por usuário | `biblioteca` JOIN `usuario` JOIN `jogo` | Títulos e datas de aquisição |

**Resultados documentados:** relatórios com JOINs e três VIEWs foram conferidos no banco `koda` em um cenário de compra simulada. A `vw_faturamento_mensal` apresentou **1 pedido pago** e **R$ 79,90 de faturamento**, também acessíveis pelo usuário `koda_auditor`. Os resultados e as capturas estão em [evidências/BDII](evidencias/BDII/README.md) e no [plano de testes](plano-testes.md). Não reexecutar operações de modificação sobre pedidos já finalizados apenas para produzir capturas.
