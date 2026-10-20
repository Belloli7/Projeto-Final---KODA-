# Relatórios — Banco de Dados II

**Scripts:** [views](../sql/04_views.sql) e [SELECTs](../sql/08_relatorios.sql).

| Relatório | Base SQL | Métricas |
|---|---|---|
| Vendas por cliente | `vw_vendas_detalhadas` JOIN `usuario` | Pedidos distintos e total |
| Faturamento mensal | `vw_faturamento_mensal` (com JOIN interno) | Número de pedidos pagos, faturamento |
| Jogos mais vendidos | `vw_jogos_mais_vendidos` JOIN `jogo` | Unidades, receita e preço atual |
| Jogos na biblioteca por usuário | `biblioteca` JOIN `usuario` JOIN `jogo` | Títulos e datas de aquisição |

**Atenção:** sem pagamentos de teste aprovados, relatórios de vendas retornarão 0 linhas. Criar cenário de testes separado, com dados fictícios. Resultados e capturas ainda não validados.
