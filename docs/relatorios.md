# Relatórios — Banco de Dados II

**Scripts:** [views](../sql/04_views.sql) e [SELECTs](../sql/08_relatorios.sql).

**Escopo efetivo (05/11/2026):** o RF10 foi implementado como **consultas SQL executadas diretamente no PostgreSQL por DBeaver/psql**, atendendo à frente de Banco de Dados II. Não existe controller, endpoint REST administrativo ou tela React para emitir esses relatórios. A interface simples do KODA não apresenta relatórios. Consulte os [requisitos revisados](requisitos.md).

| Relatório | Base SQL | Métricas |
|---|---|---|
| Vendas por cliente | `vw_vendas_detalhadas` JOIN `usuario` | Pedidos distintos e total |
| Faturamento mensal | `vw_faturamento_mensal` (com JOIN interno) | Número de pedidos pagos, faturamento |
| Jogos mais vendidos | `vw_jogos_mais_vendidos` JOIN `jogo` | Unidades, receita e preço atual |
| Jogos na biblioteca por usuário | `biblioteca` JOIN `usuario` JOIN `jogo` | Títulos e datas de aquisição |

**Resultado local informado pela equipe (20/10/2026):** relatórios SQL com JOINs e as três VIEWs foram conferidos no banco `koda` com cenário de compra simulada. Após um pedido pago e outro cancelado, `vw_faturamento_mensal` exibiu outubro/2026, **1 pedido pago** e **R$ 79,90 de faturamento**. A mesma VIEW foi consultada com login real `koda_auditor` e retornou os mesmos dados. Os scripts foram validados no cenário acadêmico; **dez capturas de BDII já publicadas** em [evidências/BDII](evidencias/BDII/README.md); guardar logs adicionais somente se necessários. Não reexecutar comandos de modificação dos pedidos já finalizados apenas para gerar prints. Consulte [plano de testes](plano-testes.md).
