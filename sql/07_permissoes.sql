-- KODA | 07_permissoes.sql
-- Grupos, usuarios e grants; comandos confirmados pela equipe no DBeaver.
-- Executar como administrador do PostgreSQL no banco koda.
-- Nenhuma senha e armazenada no GitHub.
-- As consultas SELECT entre os comandos permitem conferir cada etapa.

-- 1. Conferir usuario conectado e permissoes administrativas.
SELECT
    current_database() AS banco,
    current_user AS usuario,
    rolsuper AS superusuario,
    rolcreaterole AS pode_criar_roles
FROM pg_roles
WHERE rolname = current_user;

-- 2. Criar os tres grupos sem LOGIN.
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_consulta'
    ) THEN
        CREATE ROLE koda_consulta NOLOGIN;
    END IF;

    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_operacao'
    ) THEN
        CREATE ROLE koda_operacao NOLOGIN;
    END IF;

    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_auditoria'
    ) THEN
        CREATE ROLE koda_auditoria NOLOGIN;
    END IF;
END;
$$;

SELECT rolname AS grupo
FROM pg_roles
WHERE rolname IN (
    'koda_consulta',
    'koda_operacao',
    'koda_auditoria'
)
ORDER BY rolname;

-- 3. Criar usuarios com LOGIN (sem senhas versionadas).
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_leitor'
    ) THEN
        CREATE ROLE koda_leitor LOGIN;
    END IF;

    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_api'
    ) THEN
        CREATE ROLE koda_api LOGIN;
    END IF;

    IF NOT EXISTS (
        SELECT 1 FROM pg_roles
        WHERE rolname = 'koda_auditor'
    ) THEN
        CREATE ROLE koda_auditor LOGIN;
    END IF;
END;
$$;

SELECT
    rolname AS usuario,
    rolcanlogin AS permite_login
FROM pg_roles
WHERE rolname IN (
    'koda_leitor',
    'koda_api',
    'koda_auditor'
)
ORDER BY rolname;

-- 4. Vincular usuarios aos respectivos grupos.
GRANT koda_consulta TO koda_leitor;

GRANT koda_operacao TO koda_api;

GRANT koda_auditoria TO koda_auditor;

SELECT
    'koda_leitor' AS usuario,
    'koda_consulta' AS grupo,
    pg_has_role(
        'koda_leitor',
        'koda_consulta',
        'member'
    ) AS associado

UNION ALL

SELECT
    'koda_api',
    'koda_operacao',
    pg_has_role(
        'koda_api',
        'koda_operacao',
        'member'
    )

UNION ALL

SELECT
    'koda_auditor',
    'koda_auditoria',
    pg_has_role(
        'koda_auditor',
        'koda_auditoria',
        'member'
    );

-- 5. Conceder leitura de catalogo ao grupo consulta.
GRANT USAGE ON SCHEMA public
TO koda_consulta;

GRANT SELECT
ON jogo, categoria, jogo_categoria
TO koda_consulta;

SELECT
    has_table_privilege(
        'koda_leitor',
        'public.jogo',
        'SELECT'
    ) AS pode_consultar_jogos,

    has_table_privilege(
        'koda_leitor',
        'public.categoria',
        'SELECT'
    ) AS pode_consultar_categorias,

    has_table_privilege(
        'koda_leitor',
        'public.pedido',
        'SELECT'
    ) AS pode_consultar_pedidos;

-- 6. Conceder as permissoes de operacao usadas pela aplicacao Java.
GRANT USAGE ON SCHEMA public
TO koda_operacao;

GRANT SELECT
ON usuario, jogo, categoria, jogo_categoria,
   pedido, item_pedido, pagamento, biblioteca
TO koda_operacao;

GRANT INSERT
ON usuario, pedido, item_pedido, pagamento
TO koda_operacao;

-- PedidoRepository atualiza o total depois de inserir os itens.
-- Nao concede UPDATE de status nem de outros campos de pedido.
GRANT UPDATE (valor_total) ON pedido TO koda_operacao;

GRANT UPDATE (nome, email, senha_hash, apelido)
ON usuario
TO koda_operacao;

GRANT USAGE, SELECT
ON ALL SEQUENCES IN SCHEMA public
TO koda_operacao;

SELECT
    has_table_privilege(
        'koda_api',
        'public.jogo',
        'SELECT'
    ) AS consultar_jogos,

    has_table_privilege(
        'koda_api',
        'public.pedido',
        'INSERT'
    ) AS criar_pedidos,

    has_column_privilege('koda_api', 'public.pedido', 'valor_total', 'UPDATE') AS atualizar_valor_total,
    has_column_privilege('koda_api', 'public.pedido', 'status', 'UPDATE') AS alterar_status_diretamente;

-- 7. Conceder acesso as views e auditoria.
GRANT USAGE ON SCHEMA public
TO koda_auditoria;

GRANT SELECT
ON vw_vendas_detalhadas,
   vw_faturamento_mensal,
   vw_jogos_mais_vendidos
TO koda_operacao, koda_auditoria;

GRANT SELECT
ON auditoria_pagamento
TO koda_auditoria;

-- Intencional: koda_api nao recebe INSERT em auditoria_pagamento.
-- A trigger usa SECURITY DEFINER (05, ou migracao 14 em banco existente).
-- Nao conceder escrita direta no historico para koda_operacao.

SELECT
    has_table_privilege(
        'koda_auditor',
        'public.auditoria_pagamento',
        'SELECT'
    ) AS consultar_auditoria,

    has_table_privilege(
        'koda_auditor',
        'public.vw_vendas_detalhadas',
        'SELECT'
    ) AS consultar_relatorios,

    has_table_privilege(
        'koda_auditor',
        'public.pagamento',
        'UPDATE'
    ) AS alterar_pagamentos;

-- 8. Restringir EXECUTE publico e permitir somente operacao.
REVOKE EXECUTE
ON PROCEDURE sp_confirmar_pagamento(BIGINT)
FROM PUBLIC;

REVOKE EXECUTE
ON PROCEDURE sp_cancelar_pedido(BIGINT)
FROM PUBLIC;

GRANT EXECUTE
ON PROCEDURE sp_confirmar_pagamento(BIGINT)
TO koda_operacao;

GRANT EXECUTE
ON PROCEDURE sp_cancelar_pedido(BIGINT)
TO koda_operacao;

SELECT
    has_function_privilege(
        'koda_api',
        'public.sp_confirmar_pagamento(bigint)',
        'EXECUTE'
    ) AS api_confirma_pagamento,

    has_function_privilege(
        'koda_api',
        'public.sp_cancelar_pedido(bigint)',
        'EXECUTE'
    ) AS api_cancela_pedido,

    has_function_privilege(
        'koda_leitor',
        'public.sp_confirmar_pagamento(bigint)',
        'EXECUTE'
    ) AS leitor_confirma_pagamento;

-- Observacoes para instalacao do KODA:
-- Os usuarios LOGIN foram criados sem senha no script. Configurar senhas
-- separadamente e nunca armazenar credenciais nos arquivos do Git.
-- Exemplo com psql interativo (nao executar estas linhas no DBeaver):
-- \password koda_leitor
-- \password koda_api
-- \password koda_auditor
--
-- Este script documenta a configuracao academica inicial.
-- Antes de uso real, testar acesso por login com esses papeis,
-- limitar acesso por usuario aos registros e rever os privilegios da API.
