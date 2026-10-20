-- Views dos relatorios exigidos por BDII (com JOINs).
-- Versao confirmada pela equipe no DBeaver.
-- Executar os CREATE OR REPLACE VIEW individualmente com Ctrl+Enter,
-- ou o arquivo inteiro com Alt+X.

CREATE OR REPLACE VIEW vw_jogos_mais_vendidos AS
SELECT
    j.id AS jogo_id,
    j.titulo AS jogo,
    COUNT(i.id) AS unidades_vendidas,
    COALESCE(SUM(i.preco_unitario), 0)::NUMERIC(14,2) AS receita
FROM jogo j
JOIN item_pedido i ON i.jogo_id = j.id
JOIN pedido p ON p.id = i.pedido_id
WHERE p.status = 'PAGO'
GROUP BY j.id, j.titulo;

CREATE OR REPLACE VIEW vw_vendas_detalhadas AS
SELECT
    p.id AS pedido_id,
    p.criado_em AS data_pedido,
    u.id AS usuario_id,
    u.nome AS cliente,
    j.id AS jogo_id,
    j.titulo AS jogo,
    i.preco_unitario AS valor_venda
FROM pedido p
JOIN usuario u ON u.id = p.usuario_id
JOIN item_pedido i ON i.pedido_id = p.id
JOIN jogo j ON j.id = i.jogo_id
WHERE p.status = 'PAGO';

CREATE OR REPLACE VIEW vw_faturamento_mensal AS
SELECT
    date_trunc('month', p.criado_em)::DATE AS mes,
    COUNT(*) AS pedidos_pagos,
    COALESCE(SUM(p.valor_total), 0)::NUMERIC(14,2) AS faturamento
FROM pedido p
JOIN pagamento pg ON pg.pedido_id = p.id
WHERE p.status = 'PAGO'
  AND pg.status = 'APROVADO'
GROUP BY date_trunc('month', p.criado_em)::DATE;

-- Conferir as tres views criadas.
SELECT table_name
FROM information_schema.views
WHERE table_schema = 'public'
ORDER BY table_name;
