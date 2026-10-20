-- Executar por administrador do PostgreSQL, depois de views e procedures.
-- Senhas NAO sao definidas por scripts versionados.
DO $$
BEGIN
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_consulta') THEN
        CREATE ROLE koda_consulta NOLOGIN;
    END IF;
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_operacao') THEN
        CREATE ROLE koda_operacao NOLOGIN;
    END IF;
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_auditoria') THEN
        CREATE ROLE koda_auditoria NOLOGIN;
    END IF;
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_leitor') THEN
        CREATE ROLE koda_leitor LOGIN;
    END IF;
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_api') THEN
        CREATE ROLE koda_api LOGIN;
    END IF;
    IF NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'koda_auditor') THEN
        CREATE ROLE koda_auditor LOGIN;
    END IF;
END
$$;

GRANT koda_consulta TO koda_leitor;
GRANT koda_operacao TO koda_api;
GRANT koda_auditoria TO koda_auditor;
GRANT USAGE ON SCHEMA public TO koda_consulta, koda_operacao, koda_auditoria;

GRANT SELECT ON jogo, categoria, jogo_categoria TO koda_consulta;
GRANT SELECT ON usuario, jogo, categoria, jogo_categoria, pedido,
    item_pedido, pagamento, biblioteca TO koda_operacao;
GRANT INSERT ON usuario, pedido, item_pedido, pagamento TO koda_operacao;
GRANT UPDATE (nome, email, senha_hash) ON usuario TO koda_operacao;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO koda_operacao;

GRANT SELECT ON vw_vendas_detalhadas, vw_faturamento_mensal,
    vw_jogos_mais_vendidos TO koda_operacao, koda_auditoria;
GRANT SELECT ON auditoria_pagamento TO koda_auditoria;

REVOKE EXECUTE ON PROCEDURE sp_confirmar_pagamento(BIGINT) FROM PUBLIC;
REVOKE EXECUTE ON PROCEDURE sp_cancelar_pedido(BIGINT) FROM PUBLIC;
GRANT EXECUTE ON PROCEDURE sp_confirmar_pagamento(BIGINT) TO koda_operacao;
GRANT EXECUTE ON PROCEDURE sp_cancelar_pedido(BIGINT) TO koda_operacao;

-- Fora do Git, via psql interativo, configurar:
-- \password koda_leitor
-- \password koda_api
-- \password koda_auditor
--
-- Projeto didatico: antes de implantar login/checkout e necessario reforcar
-- autorizacao por proprietario de registro, validar hashes e isolar o usuario
-- da API dos scripts administrativos. Nao usar esta configuracao em producao.
