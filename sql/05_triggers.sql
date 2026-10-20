-- Trigger 1: trilha de auditoria de pagamentos.
CREATE OR REPLACE FUNCTION fn_auditar_pagamento()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    INSERT INTO auditoria_pagamento
        (pagamento_id, operacao, status_anterior, status_novo, usuario_banco)
    VALUES
        (NEW.id, TG_OP,
         CASE WHEN TG_OP = 'UPDATE' THEN OLD.status ELSE NULL END,
         NEW.status, session_user);
    RETURN NEW;
END;
$$;

DROP TRIGGER IF EXISTS tg_auditar_pagamento ON pagamento;
CREATE TRIGGER tg_auditar_pagamento
AFTER INSERT OR UPDATE OF status ON pagamento
FOR EACH ROW EXECUTE FUNCTION fn_auditar_pagamento();

-- Trigger 2: registra jogos na biblioteca quando o pedido passa a PAGO.
CREATE OR REPLACE FUNCTION fn_liberar_jogos_biblioteca()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    IF NEW.status = 'PAGO' AND OLD.status IS DISTINCT FROM 'PAGO' THEN
        INSERT INTO biblioteca (usuario_id, jogo_id)
        SELECT NEW.usuario_id, ip.jogo_id
        FROM item_pedido ip
        WHERE ip.pedido_id = NEW.id
        ON CONFLICT (usuario_id, jogo_id) DO NOTHING;
    END IF;
    RETURN NEW;
END;
$$;

DROP TRIGGER IF EXISTS tg_liberar_biblioteca ON pedido;
CREATE TRIGGER tg_liberar_biblioteca
AFTER UPDATE OF status ON pedido
FOR EACH ROW EXECUTE FUNCTION fn_liberar_jogos_biblioteca();

-- As transicoes de estado devem ocorrer pelas procedures autorizadas,
-- nao por UPDATE direto de perfis operacionais.
