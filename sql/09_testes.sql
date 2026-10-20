-- KODA | 09_testes.sql | PostgreSQL
-- Verificacoes executadas pela equipe em 20/10/2026 e organizadas para entrega.
-- ATENCAO: nenhum INSERT de pedido/pagamento ou CALL historico e executado
-- automaticamente neste arquivo. Os passos de criacao estao comentados no fim.
-- As consultas abaixo sao feitas para a massa de testes ja criada no banco koda:
-- pedido 1 = Nebula Drift, PAGO (R$ 79,90);
-- pedido 2 = Pixel Valley, CANCELADO (R$ 49,90).
-- Os testes DO esperam que os registros ja existam e tratam erros esperados.
-- No DBeaver, executar com Ctrl+Enter (uma instrucao) ou Alt+X (arquivo).
-- Executar na base original 'koda', nao na base de restauracao de teste.
-- Nao se trata de testes Java ou de login efetivo com cada role.

-- T09-00: conferir onde o editor esta conectado.
SELECT current_database() AS banco;

-- T03: contagem geral de registros (consultas de verificacao).
SELECT
    (SELECT COUNT(*) FROM usuario) AS usuarios,
    (SELECT COUNT(*) FROM pedido) AS pedidos,
    (SELECT COUNT(*) FROM pagamento) AS pagamentos;

-- T04: confirmar os status observados apos os dois cenarios.
-- Esperado nesta massa: pedido 1 PAGO/APROVADO; pedido 2 CANCELADO/CANCELADO.
SELECT
    p.id AS pedido,
    p.status AS status_pedido,
    pg.status AS status_pagamento,
    pg.valor
FROM pedido p
JOIN pagamento pg ON pg.pedido_id = p.id
WHERE p.id IN (1, 2)
ORDER BY p.id;

-- T05: visualizar o historico dos dois pagamentos.
-- Esperado no pagamento 1: INSERT PENDENTE e UPDATE APROVADO.
-- Esperado no pagamento 2: INSERT PENDENTE e UPDATE CANCELADO.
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

-- T04/T05: verificar biblioteca apos a compra e o cancelamento.
-- Esperado: Nebula Drift presente; Pixel Valley ausente.
SELECT
    u.nome AS cliente,
    j.titulo AS jogo,
    b.adquirido_em AS data_compra
FROM biblioteca b
JOIN usuario u ON u.id = b.usuario_id
JOIN jogo j ON j.id = b.jogo_id
WHERE u.email = 'cliente.teste@koda.invalid'
ORDER BY j.titulo;

-- T07: mostrar restricoes da tabela pedido.
SELECT
    conname AS restricao,
    contype AS tipo
FROM pg_constraint
WHERE conrelid = 'pedido'::regclass
ORDER BY conname;

-- T07-A: CHECK deve bloquear valor_total negativo.
-- O bloco interno reverte a tentativa invalida e emite NOTICE.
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

-- T07-B: UNIQUE impede dois pagamentos no pedido 1.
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

-- T07-C: FK impede item associado a pedido inexistente.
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

-- T08-A: role de consulta pode ver jogos, nao pedidos.
SELECT
    has_table_privilege(
        'koda_leitor', 'public.jogo', 'SELECT'
    ) AS pode_ver_jogos,
    has_table_privilege(
        'koda_leitor', 'public.pedido', 'SELECT'
    ) AS pode_ver_pedidos;

-- T08-B: role de auditoria pode ler, nao alterar a auditoria.
SELECT
    has_table_privilege(
        'koda_auditor', 'public.auditoria_pagamento', 'SELECT'
    ) AS pode_ver_auditoria,
    has_table_privilege(
        'koda_auditor', 'public.auditoria_pagamento', 'UPDATE'
    ) AS pode_alterar_auditoria;

-- T08-C: so a operacao possui EXECUTE nas duas procedures.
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

-- IMPORTANTE: testes de catalogo de privilegios nao substituem login real.
-- As views e os JOINs de relatorio executaveis estao em 08_relatorios.sql.

-- T04-D: procedure deve recusar identificador de pagamento inexistente.
-- Teste confirmado pela equipe em 20/10/2026: NOTICE de aprovacao.
-- A tentativa gera erro esperado, que e capturado sem modificar os dados.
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

-- T04-E: cancelar pedido que nao existe deve falhar.
-- Confirmado pela equipe em 20/10/2026 com NOTICE de aprovacao.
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

-- ================================================================
-- HISTORICO DOS TESTES COM ESCRITA - NAO REEXECUTAR
-- ================================================================
-- Bloco exclusivamente documental. O banco original JA possui os
-- pedidos 1 e 2 e JA teve as procedures chamadas com sucesso.
-- Se descomentar e executar, pode gerar pedidos/pagamentos duplicados,
-- erros de status ou outras mudancas indesejadas.
-- Os IDs 1 e 2 valem apenas para o ambiente de testes relatado.
-- Um trecho solto iniciado por "AND p.status = 'ABERTO'" no texto recebido
-- estava incompleto e foi omitido, sem adivinhar seu SQL anterior.
/*
-- 1. Cadastrar o usuario ficticio.
INSERT INTO usuario (nome, email, senha_hash, perfil)
VALUES (
    'Cliente Teste KODA',
    'cliente.teste@koda.invalid',
    'USUARIO_FICTICIO_SEM_LOGIN',
    'CLIENTE'
)
ON CONFLICT (email) DO NOTHING
RETURNING id, nome, email;

-- 2. Criar o pedido de Nebula Drift (historico do pedido 1).
INSERT INTO pedido (usuario_id, valor_total)
SELECT u.id, j.preco
FROM usuario u
CROSS JOIN jogo j
WHERE u.email = 'cliente.teste@koda.invalid'
  AND j.slug = 'nebula-drift'
RETURNING id, usuario_id, valor_total, status;

-- 3. Inserir Nebula Drift no pedido 1.
-- Adaptacao de documentacao: a instrucao de item_pedido no texto
-- colado estava separada de seu possivel filtro final.
INSERT INTO item_pedido (pedido_id, jogo_id, preco_unitario)
SELECT p.id, j.id, j.preco
FROM pedido p
JOIN usuario u ON u.id = p.usuario_id
JOIN jogo j ON j.slug = 'nebula-drift'
WHERE u.email = 'cliente.teste@koda.invalid'
  AND p.id = 1
  AND p.status = 'ABERTO'
ON CONFLICT (pedido_id, jogo_id) DO NOTHING
RETURNING id, pedido_id, jogo_id, preco_unitario;

-- 4. Criar pagamento do pedido 1.
INSERT INTO pagamento (pedido_id, valor)
SELECT p.id, p.valor_total
FROM pedido p
WHERE p.id = 1
  AND p.status = 'ABERTO'
  AND EXISTS (
      SELECT 1 FROM item_pedido ip WHERE ip.pedido_id = p.id
  )
ON CONFLICT (pedido_id) DO NOTHING
RETURNING id, pedido_id, valor, status;

-- 5. Executado uma vez no teste da equipe; NAO repetir.
CALL sp_confirmar_pagamento(1);

-- 6. Criar pedido e item de Pixel Valley (historico do pedido 2).
INSERT INTO pedido (usuario_id, valor_total)
SELECT u.id, j.preco
FROM usuario u
CROSS JOIN jogo j
WHERE u.email = 'cliente.teste@koda.invalid'
  AND j.titulo = 'Pixel Valley'
RETURNING id, valor_total, status;

INSERT INTO item_pedido (pedido_id, jogo_id, preco_unitario)
SELECT p.id, j.id, j.preco
FROM pedido p
JOIN jogo j ON j.titulo = 'Pixel Valley'
WHERE p.id = 2
  AND p.status = 'ABERTO'
ON CONFLICT (pedido_id, jogo_id) DO NOTHING
RETURNING pedido_id, jogo_id, preco_unitario;

-- 7. Criar pagamento do pedido 2.
INSERT INTO pagamento (pedido_id, valor)
SELECT p.id, p.valor_total
FROM pedido p
WHERE p.id = 2
  AND p.status = 'ABERTO'
  AND EXISTS (
      SELECT 1 FROM item_pedido ip WHERE ip.pedido_id = p.id
  )
ON CONFLICT (pedido_id) DO NOTHING
RETURNING id, pedido_id, valor, status;

-- 8. Executado uma vez no teste da equipe; NAO repetir.
CALL sp_cancelar_pedido(2);
*/
