-- KODA | 15_permissoes_api_pedidos.sql
-- Executar como postgres no banco koda (DBeaver: Alt+X).
-- Seguro para repetir: nao modifica dados nem recria tabelas ou triggers.
-- Permite UPDATE apenas da coluna valor_total usada por PedidoRepository.

BEGIN;
DO $validacao$
BEGIN
    IF current_database() <> 'koda' THEN
        RAISE EXCEPTION 'Execute apenas no banco koda.';
    END IF;
    IF NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'koda_operacao')
       OR NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'koda_api') THEN
        RAISE EXCEPTION 'Roles ausentes: confira sql/07_permissoes.sql.';
    END IF;
    IF NOT pg_has_role('koda_api', 'koda_operacao', 'member') THEN
        RAISE EXCEPTION 'koda_api nao pertence a koda_operacao.';
    END IF;
END;
$validacao$;

GRANT UPDATE (valor_total) ON TABLE public.pedido TO koda_operacao;
COMMIT;

-- Esperado: true, true, true, false, true, true nessa ordem.
SELECT
    has_table_privilege('koda_api', 'public.pedido', 'INSERT') AS criar_pedido,
    has_table_privilege('koda_api', 'public.item_pedido', 'INSERT') AS criar_item,
    has_column_privilege('koda_api', 'public.pedido', 'valor_total', 'UPDATE') AS atualizar_valor_total,
    has_column_privilege('koda_api', 'public.pedido', 'status', 'UPDATE') AS alterar_status_diretamente,
    has_table_privilege('koda_api', 'public.pagamento', 'INSERT') AS criar_pagamento,
    has_function_privilege('koda_api', 'public.sp_confirmar_pagamento(bigint)', 'EXECUTE') AS confirmar_pagamento;

-- Teste integrado realizado em 11/11/2026: conta CLIENTE criou e pagou
-- pedido simulado com koda_api; conferidos historico, biblioteca e auditoria
-- INSERT/UPDATE do pagamento 15 com usuario_banco=koda_api.
-- Consulte docs/plano-testes.md; este script nao executa a compra.
