-- Duas stored procedures de regra de negocio (PostgreSQL 14+).
-- Execute chamadas de negocio em uma transacao; o SQL nao faz COMMIT interno.

CREATE OR REPLACE PROCEDURE sp_confirmar_pagamento(IN p_pagamento_id BIGINT)
LANGUAGE plpgsql
SECURITY DEFINER
SET search_path = public, pg_temp
AS $$
DECLARE
    v_pedido_id BIGINT;
    v_valor NUMERIC(12,2);
    v_total NUMERIC(12,2);
    v_status_pagamento VARCHAR(15);
    v_status_pedido VARCHAR(15);
    v_qtd_itens INTEGER;
BEGIN
    SELECT pg.pedido_id, pg.valor, pe.valor_total, pg.status, pe.status
      INTO v_pedido_id, v_valor, v_total, v_status_pagamento, v_status_pedido
    FROM pagamento pg JOIN pedido pe ON pe.id = pg.pedido_id
    WHERE pg.id = p_pagamento_id
    FOR UPDATE OF pg, pe;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Pagamento % nao existe.', p_pagamento_id;
    END IF;
    IF v_status_pagamento <> 'PENDENTE' OR v_status_pedido <> 'ABERTO' THEN
        RAISE EXCEPTION 'Pagamento e pedido precisam estar pendente e aberto.';
    END IF;
    SELECT COUNT(*) INTO v_qtd_itens FROM item_pedido WHERE pedido_id = v_pedido_id;
    IF v_qtd_itens = 0 THEN
        RAISE EXCEPTION 'Pedido sem itens nao pode ser pago.';
    END IF;
    IF v_valor <> v_total OR v_valor <> (
        SELECT COALESCE(SUM(preco_unitario), 0)
        FROM item_pedido WHERE pedido_id = v_pedido_id
    ) THEN
        RAISE EXCEPTION 'Valor do pagamento diverge dos itens do pedido.';
    END IF;

    UPDATE pagamento SET status = 'APROVADO', atualizado_em = now()
    WHERE id = p_pagamento_id;
    UPDATE pedido SET status = 'PAGO', atualizado_em = now()
    WHERE id = v_pedido_id;
    -- As triggers registram auditoria e liberam os jogos na biblioteca.
END;
$$;

CREATE OR REPLACE PROCEDURE sp_cancelar_pedido(IN p_pedido_id BIGINT)
LANGUAGE plpgsql
SECURITY DEFINER
SET search_path = public, pg_temp
AS $$
DECLARE v_status VARCHAR(15);
BEGIN
    SELECT status INTO v_status FROM pedido
    WHERE id = p_pedido_id FOR UPDATE;
    IF NOT FOUND THEN
        RAISE EXCEPTION 'Pedido % nao existe.', p_pedido_id;
    END IF;
    IF v_status <> 'ABERTO' THEN
        RAISE EXCEPTION 'Apenas pedidos abertos podem ser cancelados.';
    END IF;

    UPDATE pedido SET status = 'CANCELADO', atualizado_em = now()
    WHERE id = p_pedido_id;
    UPDATE pagamento SET status = 'CANCELADO', atualizado_em = now()
    WHERE pedido_id = p_pedido_id AND status = 'PENDENTE';
END;
$$;

-- A seguranca depende de REVOGAR UPDATE direto sobre pedidos/pagamentos,
-- configurado em 07_permissoes.sql, e de revisar tambem permissao de INSERT.
