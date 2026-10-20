-- SQLs de relatorio exigidos: exemplos com JOINs e VIEWs.
-- Os resultados de vendas estarao vazios ate existirem pedidos pagos.

-- Relatorio 1: vendas por cliente (JOIN com view).
SELECT v.cliente, COUNT(DISTINCT v.pedido_id) AS pedidos,
       SUM(v.valor_venda) AS total_em_jogos
FROM vw_vendas_detalhadas v
JOIN usuario u ON u.id = v.usuario_id
GROUP BY v.cliente
ORDER BY total_em_jogos DESC;

-- Relatorio 2: faturamento por mes (view com JOIN interno).
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal ORDER BY mes DESC;

-- Relatorio 3: jogos mais vendidos (view + JOIN).
SELECT v.jogo, v.unidades_vendidas, v.receita,
       j.preco AS preco_atual
FROM vw_jogos_mais_vendidos v
JOIN jogo j ON j.id = v.jogo_id
ORDER BY v.unidades_vendidas DESC, v.jogo;

-- Relatorio 4: biblioteca por cliente (JOINs diretamente).
SELECT u.nome AS cliente, j.titulo AS jogo, b.adquirido_em
FROM biblioteca b
JOIN usuario u ON u.id = b.usuario_id
JOIN jogo j ON j.id = b.jogo_id
ORDER BY u.nome, b.adquirido_em DESC;
