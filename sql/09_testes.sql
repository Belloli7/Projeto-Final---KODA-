-- KODA | Testes do PostgreSQL (banco koda).
-- Usa os pedidos fictícios 1 (pago) e 2 (cancelado) já existentes.
-- Não recria compras nem executa novamente os pagamentos/cancelamentos.

-- Teste 1: Conferir o banco conectado.
SELECT current_database() AS banco;

-- Teste 2: Contar usuários, pedidos e pagamentos.
SELECT
    (SELECT COUNT(*) FROM usuario) AS usuarios,
    (SELECT COUNT(*) FROM pedido) AS pedidos,
    (SELECT COUNT(*) FROM pagamento) AS pagamentos;

-- Teste 3: Verificar status dos pedidos e pagamentos.
SELECT
    p.id AS pedido,
    p.status AS status_pedido,
    pg.status AS status_pagamento,
    pg.valor
FROM pedido p
JOIN pagamento pg ON pg.pedido_id = p.id
WHERE p.id IN (1, 2)
ORDER BY p.id;

-- Teste 4: Consultar a auditoria dos pagamentos.
SELECT
    pg.pedido_id AS pedido,
    pg.id AS pagamento_id,
    a.operacao,
    a.status_anterior,
    a.status_novo
FROM auditoria_pagamento a
JOIN pagamento pg ON pg.id = a.pagamento_id
WHERE pg.pedido_id IN (1, 2)
ORDER BY pg.pedido_id, a.id;

-- Teste 5: Conferir a biblioteca após compra e cancelamento.
SELECT
    u.nome AS cliente,
    j.titulo AS jogo,
    b.adquirido_em AS data_compra
FROM biblioteca b
JOIN usuario u ON u.id = b.usuario_id
JOIN jogo j ON j.id = b.jogo_id
WHERE u.email = 'cliente.teste@koda.invalid'
ORDER BY j.titulo;

-- Teste 6: Listar restrições da tabela pedido.
SELECT
    conname AS restricao,
    contype AS tipo
FROM pg_constraint
WHERE conrelid = 'pedido'::regclass
ORDER BY conname;

-- Teste 7: CHECK: bloquear pedido com valor negativo.
DO $$
BEGIN
    BEGIN
        INSERT INTO pedido (usuario_id, valor_total)
        SELECT id, -10.00
        FROM usuario
        WHERE email = 'cliente.teste@koda.invalid';

        RAISE EXCEPTION 'FALHA: o banco aceitou valor negativo!';
    EXCEPTION
        WHEN check_violation THEN
            RAISE NOTICE 'TESTE APROVADO: valor negativo bloqueado!';
    END;
END;
$$;

-- Teste 8: UNIQUE: bloquear pagamento duplicado.
DO $$
BEGIN
    BEGIN
        INSERT INTO pagamento (pedido_id, valor)
        VALUES (1, 79.90);

        RAISE EXCEPTION 'FALHA: pagamento duplicado foi aceito!';
    EXCEPTION
        WHEN unique_violation THEN
            RAISE NOTICE 'TESTE APROVADO: pagamento duplicado bloqueado!';
    END;
END;
$$;

-- Teste 9: FOREIGN KEY: bloquear item de pedido inexistente.
DO $$
BEGIN
    BEGIN
        INSERT INTO item_pedido (pedido_id, jogo_id, preco_unitario)
        VALUES (-9999, 1, 79.90);

        RAISE EXCEPTION 'FALHA: pedido inexistente foi aceito!';
    EXCEPTION
        WHEN foreign_key_violation THEN
            RAISE NOTICE 'TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!';
    END;
END;
$$;

-- Teste 10: Conferir privilégios do usuário leitor.
SELECT
    has_table_privilege(
        'koda_leitor', 'public.jogo', 'SELECT'
    ) AS pode_ver_jogos,
    has_table_privilege(
        'koda_leitor', 'public.pedido', 'SELECT'
    ) AS pode_ver_pedidos;

-- Teste 11: Conferir privilégios do usuário auditor.
SELECT
    has_table_privilege(
        'koda_auditor', 'public.auditoria_pagamento', 'SELECT'
    ) AS pode_ver_auditoria,
    has_table_privilege(
        'koda_auditor', 'public.auditoria_pagamento', 'UPDATE'
    ) AS pode_alterar_auditoria;

-- Teste 12: Conferir EXECUTE das Stored Procedures.
SELECT
    has_function_privilege(
        'koda_api', 'public.sp_confirmar_pagamento(bigint)', 'EXECUTE'
    ) AS api_pode_confirmar,
    has_function_privilege(
        'koda_api', 'public.sp_cancelar_pedido(bigint)', 'EXECUTE'
    ) AS api_pode_cancelar,
    has_function_privilege(
        'koda_leitor', 'public.sp_confirmar_pagamento(bigint)', 'EXECUTE'
    ) AS leitor_pode_confirmar;

-- Teste 13: Rejeitar confirmação de pagamento inexistente.
DO $$
DECLARE
    mensagem TEXT;
BEGIN
    BEGIN
        CALL sp_confirmar_pagamento(-9999);

        RAISE EXCEPTION
            'FALHA: pagamento inexistente foi aceito!';

    EXCEPTION
        WHEN OTHERS THEN
            GET STACKED DIAGNOSTICS
                mensagem = MESSAGE_TEXT;

            IF mensagem = 'Pagamento -9999 nao existe.' THEN
                RAISE NOTICE
                    'TESTE APROVADO: pagamento inexistente bloqueado!';
            ELSE
                RAISE;
            END IF;
    END;
END;
$$;

-- Teste 14: Rejeitar cancelamento de pedido inexistente.
DO $$
DECLARE
    mensagem TEXT;
BEGIN
    BEGIN
        CALL sp_cancelar_pedido(-9999);

        RAISE EXCEPTION
            'FALHA: pedido inexistente foi aceito!';

    EXCEPTION
        WHEN OTHERS THEN
            GET STACKED DIAGNOSTICS
                mensagem = MESSAGE_TEXT;

            IF mensagem = 'Pedido -9999 nao existe.' THEN
                RAISE NOTICE
                    'TESTE APROVADO: pedido inexistente bloqueado!';
            ELSE
                RAISE;
            END IF;
    END;
END;
$$;

-- Teste 15: Impedir cancelamento de pedido ja pago.
DO $$
DECLARE
    mensagem TEXT;
BEGIN
    BEGIN
        CALL sp_cancelar_pedido(1);

        RAISE EXCEPTION
            'FALHA: pedido pago foi cancelado!';

    EXCEPTION
        WHEN OTHERS THEN
            GET STACKED DIAGNOSTICS
                mensagem = MESSAGE_TEXT;

            IF mensagem = 'Apenas pedidos abertos podem ser cancelados.' THEN
                RAISE NOTICE
                    'TESTE APROVADO: cancelamento de pedido pago bloqueado!';
            ELSE
                RAISE;
            END IF;
    END;
END;
$$;

-- Teste 16: Impedir confirmacao repetida de pagamento aprovado.
DO $$
DECLARE
    mensagem TEXT;
BEGIN
    BEGIN
        CALL sp_confirmar_pagamento(1);

        RAISE EXCEPTION
            'FALHA: pagamento duplicado foi aprovado!';

    EXCEPTION
        WHEN OTHERS THEN
            GET STACKED DIAGNOSTICS
                mensagem = MESSAGE_TEXT;

            IF mensagem = 'Pagamento e pedido precisam estar pendente e aberto.' THEN
                RAISE NOTICE
                    'TESTE APROVADO: confirmação repetida bloqueada!';
            ELSE
                RAISE;
            END IF;
    END;
END;
$$;

-- Teste 17: Verificar permissoes de escrita do usuario da aplicacao.
SELECT
    has_table_privilege(
        'koda_api', 'public.pedido', 'INSERT'
    ) AS pode_criar_pedido,
    has_table_privilege(
        'koda_api', 'public.pedido', 'UPDATE'
    ) AS pode_alterar_pedido,
    has_table_privilege(
        'koda_api', 'public.pagamento', 'UPDATE'
    ) AS pode_alterar_pagamento;

-- Teste 18: Conferir login habilitado e permissão CONNECT dos usuários.
SELECT
    rolname AS usuario,
    rolcanlogin AS permite_login,
    has_database_privilege(
        rolname, 'koda', 'CONNECT'
    ) AS pode_conectar
FROM pg_roles
WHERE rolname IN (
    'koda_leitor',
    'koda_api',
    'koda_auditor'
)
ORDER BY rolname;

-- Teste 19: Conferir a quantidade de tabelas do modelo.
SELECT current_database() AS banco,
       COUNT(*) AS total_tabelas
FROM information_schema.tables
WHERE table_schema = 'public'
  AND table_type = 'BASE TABLE';

-- Teste 20: Conferir a quantidade de colunas do modelo.
SELECT COUNT(*) AS total_colunas
FROM information_schema.columns c
JOIN information_schema.tables t
  ON t.table_schema = c.table_schema
 AND t.table_name = c.table_name
WHERE t.table_schema = 'public'
  AND t.table_type = 'BASE TABLE';

-- Teste 21: Conferir a quantidade de chaves estrangeiras.
SELECT COUNT(*) AS total_fks
FROM pg_constraint
WHERE contype = 'f'
  AND connamespace = 'public'::regnamespace;

-- Teste 22: Conferir totais de PK, FK, UNIQUE e CHECK.
SELECT
    CASE contype
        WHEN 'p' THEN 'PRIMARY KEY'
        WHEN 'f' THEN 'FOREIGN KEY'
        WHEN 'u' THEN 'UNIQUE'
        WHEN 'c' THEN 'CHECK'
    END AS tipo,
    COUNT(*) AS quantidade
FROM pg_constraint
WHERE connamespace = 'public'::regnamespace
  AND contype IN ('p', 'f', 'u', 'c')
GROUP BY contype
ORDER BY tipo;
