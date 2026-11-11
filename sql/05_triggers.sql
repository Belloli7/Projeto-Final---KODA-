-- KODA | 05_triggers.sql
-- Codigo das duas funcoes e triggers confirmado pela equipe no DBeaver.
-- Para executar individualmente: selecione UM comando completo e pressione Ctrl+Enter.
-- Para executar todo o arquivo: Alt+X.
-- Os DROP TRIGGER IF EXISTS permitem executar este script novamente sem erro de duplicidade.

-- TRIGGER 1: historico de INSERT/UPDATE do pagamento.
-- SECURITY DEFINER + search_path restrito: a API nao recebe INSERT na auditoria.
-- Em base ja instalada, executar somente sql/14_auditoria_privilegios.sql.
CREATE OR REPLACE FUNCTION public.fn_auditar_pagamento()
RETURNS TRIGGER
LANGUAGE plpgsql
SECURITY DEFINER
SET search_path = pg_catalog, pg_temp
AS $auditoria$
BEGIN
    INSERT INTO public.auditoria_pagamento
        (pagamento_id, operacao,
         status_anterior, status_novo, usuario_banco)
    VALUES
        (NEW.id, TG_OP,
         CASE
             WHEN TG_OP = 'UPDATE'
             THEN OLD.status
             ELSE NULL
         END,
         NEW.status, session_user);

    RETURN NEW;
END;
$auditoria$;

DROP TRIGGER IF EXISTS tg_auditar_pagamento ON pagamento;

CREATE TRIGGER tg_auditar_pagamento
AFTER INSERT OR UPDATE OF status
ON pagamento
FOR EACH ROW
EXECUTE FUNCTION public.fn_auditar_pagamento();

-- Acesso direto revogado: apenas a trigger registra auditoria com seu dono confiavel.
REVOKE ALL ON FUNCTION public.fn_auditar_pagamento() FROM PUBLIC;

-- Conferir a primeira trigger.
SELECT
    tgname AS nome_trigger
FROM pg_trigger
WHERE tgname = 'tg_auditar_pagamento'
  AND NOT tgisinternal;

-- TRIGGER 2: liberar jogos quando pedido mudar para PAGO.
CREATE OR REPLACE FUNCTION fn_liberar_jogos_biblioteca()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    IF NEW.status = 'PAGO'
       AND OLD.status IS DISTINCT FROM 'PAGO' THEN

        INSERT INTO biblioteca (usuario_id, jogo_id)
        SELECT NEW.usuario_id, ip.jogo_id
        FROM item_pedido ip
        WHERE ip.pedido_id = NEW.id
        ON CONFLICT (usuario_id, jogo_id) DO NOTHING;

    END IF;

    RETURN NEW;
END;
$$;

-- Conferir a segunda funcao.
SELECT to_regprocedure(
    'public.fn_liberar_jogos_biblioteca()'
) AS funcao;

DROP TRIGGER IF EXISTS tg_liberar_biblioteca ON pedido;

CREATE TRIGGER tg_liberar_biblioteca
AFTER UPDATE OF status
ON pedido
FOR EACH ROW
EXECUTE FUNCTION fn_liberar_jogos_biblioteca();

-- Conferir as duas triggers.
SELECT
    tgname AS nome_trigger
FROM pg_trigger
WHERE tgname IN (
    'tg_auditar_pagamento',
    'tg_liberar_biblioteca'
)
AND NOT tgisinternal
ORDER BY tgname;

-- Criacao e testes de comportamento registrados no DBeaver (outubro/2026).
-- Conferidos eventos de INSERT/UPDATE na auditoria e liberacao de jogos apos pedido PAGO.
-- Em 11/11/2026, a auditoria tambem foi validada com pagamento via koda_api apos a migracao 14.
-- Resultados e capturas: docs/plano-testes.md e docs/evidencias/BDII/README.md.
-- Alteracoes de estado devem ocorrer por procedures autorizadas,
-- nao por UPDATE direto de perfis operacionais.
