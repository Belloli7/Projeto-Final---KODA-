-- KODA | 14_auditoria_privilegios.sql
-- Migracao idempotente para banco "koda" ja instalado.
-- Executar como administrador PostgreSQL, na conexao correta do DBeaver.
-- Nao recria triggers/tabelas; nao altera pagamentos, pedidos ou bibliotecas.

BEGIN;

DO $verificacao$
DECLARE
    dono TEXT;
BEGIN
    IF current_database() <> 'koda' THEN
        RAISE EXCEPTION 'Execute esta migracao apenas no database koda.';
    END IF;

    SELECT pg_get_userbyid(p.proowner)
    INTO dono
    FROM pg_proc p
    WHERE p.oid = to_regprocedure('public.fn_auditar_pagamento()');

    IF dono IS NULL THEN
        RAISE EXCEPTION 'Funcao de auditoria nao encontrada. Execute primeiro o script 05.';
    END IF;

    IF dono IN ('koda_api', 'koda_operacao', 'koda_leitor', 'koda_auditor') THEN
        RAISE EXCEPTION 'Funcao pertence a %, um usuario nao confiavel para SECURITY DEFINER.', dono;
    END IF;

    IF NOT has_table_privilege(dono, 'public.auditoria_pagamento', 'INSERT') THEN
        RAISE EXCEPTION 'O dono % nao pode inserir na auditoria. Verifique a propriedade da funcao.', dono;
    END IF;
END;
$verificacao$;

-- CREATE OR REPLACE mantem o proprietario e as triggers que ja existem.
-- session_user registra a identidade do usuario da conexao.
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
         CASE WHEN TG_OP = 'UPDATE' THEN OLD.status ELSE NULL END,
         NEW.status, session_user);
    RETURN NEW;
END;
$auditoria$;

-- Permanece proibido INSERT direto para koda_api.
REVOKE ALL ON FUNCTION public.fn_auditar_pagamento() FROM PUBLIC;

COMMIT;

-- CONFERENCIA (somente leitura). Valores esperados:
-- security_definer = true, search_path=pg_catalog, pg_temp,
-- api_insert_direto = false, trigger existente e habilitado.
SELECT current_database() AS banco,
       pg_get_userbyid(p.proowner) AS dono_funcao,
       p.prosecdef AS security_definer,
       p.proconfig AS configuracao_funcao,
       has_table_privilege('koda_api','public.auditoria_pagamento','INSERT') AS api_insert_direto
FROM pg_proc p
WHERE p.oid = to_regprocedure('public.fn_auditar_pagamento()');

SELECT t.tgname AS trigger_auditoria, t.tgenabled AS habilitado
FROM pg_trigger t
WHERE t.tgrelid = 'public.pagamento'::regclass
  AND t.tgname = 'tg_auditar_pagamento'
  AND NOT t.tgisinternal;

-- O teste de pagamento real com DB_USER=koda_api fica a cargo da equipe.
