-- KODA | Relatórios com JOINs e VIEWs.

-- Jogos e categorias (JOIN de três tabelas).
SELECT
    j.titulo AS jogo,
    c.nome AS categoria,
    j.preco AS preco
FROM jogo j
JOIN jogo_categoria jc
    ON jc.jogo_id = j.id
JOIN categoria c
    ON c.id = jc.categoria_id
ORDER BY j.titulo, c.nome;

-- Pedidos e valor vendido por cliente.
SELECT v.cliente, COUNT(DISTINCT v.pedido_id) AS pedidos,
       SUM(v.valor_venda) AS total_em_jogos
FROM vw_vendas_detalhadas v
JOIN usuario u ON u.id = v.usuario_id
GROUP BY v.cliente
ORDER BY total_em_jogos DESC;

-- Faturamento mensal dos pedidos pagos.
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal ORDER BY mes DESC;

-- Ranking de jogos mais vendidos.
SELECT v.jogo, v.unidades_vendidas, v.receita,
       j.preco AS preco_atual
FROM vw_jogos_mais_vendidos v
JOIN jogo j ON j.id = v.jogo_id
ORDER BY v.unidades_vendidas DESC, v.jogo;

-- Biblioteca de jogos dos clientes.
SELECT u.nome AS cliente, j.titulo AS jogo, b.adquirido_em
FROM biblioteca b
JOIN usuario u ON u.id = b.usuario_id
JOIN jogo j ON j.id = b.jogo_id
ORDER BY u.nome, b.adquirido_em DESC;

-- Detalhes das vendas realizadas.
SELECT
    cliente,
    jogo,
    valor_venda,
    data_pedido
FROM vw_vendas_detalhadas
ORDER BY data_pedido DESC;
