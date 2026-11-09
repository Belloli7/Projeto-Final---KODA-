-- KODA | Verificação somente de leitura do modelo relacional no banco koda.
-- Testes 1-3 e 5-8: resultado vazio significa sem divergências; teste 4 exibe totais.
-- Teste 9 exibe as expressões CHECK para comparação com 01_tabelas.sql.

-- Teste 1: conferir as nove tabelas esperadas.
WITH esperado(tabela) AS (
    VALUES
    ('usuario'),
    ('jogo'),
    ('categoria'),
    ('jogo_categoria'),
    ('pedido'),
    ('item_pedido'),
    ('pagamento'),
    ('biblioteca'),
    ('auditoria_pagamento')
),
atual(tabela) AS (
    SELECT c.relname::TEXT
    FROM pg_class c
    JOIN pg_namespace n ON n.oid = c.relnamespace
    WHERE n.nspname = 'public'
      AND c.relkind IN ('r', 'p')
)
SELECT 'TABELA AUSENTE' AS situacao, tabela
FROM (SELECT tabela FROM esperado EXCEPT SELECT tabela FROM atual) e
UNION ALL
SELECT 'TABELA EXTRA', tabela
FROM (SELECT tabela FROM atual EXCEPT SELECT tabela FROM esperado) a
ORDER BY situacao, tabela;

-- Teste 2: conferir nomes, tipos, nulidade e identidade das 48 colunas (apos 11_apelido_usuario.sql).
WITH esperado(tabela, coluna, tipo, obrigatorio, identidade) AS (
    VALUES
    ('usuario', 'id', 'bigint', TRUE, TRUE),
    ('usuario', 'nome', 'character varying(120)', TRUE, FALSE),
    ('usuario', 'apelido', 'character varying(32)', FALSE, FALSE),
    ('usuario', 'email', 'character varying(180)', TRUE, FALSE),
    ('usuario', 'senha_hash', 'character varying(255)', TRUE, FALSE),
    ('usuario', 'perfil', 'character varying(15)', TRUE, FALSE),
    ('usuario', 'criado_em', 'timestamp with time zone', TRUE, FALSE),
    ('jogo', 'id', 'bigint', TRUE, TRUE),
    ('jogo', 'titulo', 'character varying(140)', TRUE, FALSE),
    ('jogo', 'slug', 'character varying(150)', TRUE, FALSE),
    ('jogo', 'descricao', 'text', TRUE, FALSE),
    ('jogo', 'preco', 'numeric(10,2)', TRUE, FALSE),
    ('jogo', 'imagem_url', 'text', FALSE, FALSE),
    ('jogo', 'ativo', 'boolean', TRUE, FALSE),
    ('jogo', 'criado_em', 'timestamp with time zone', TRUE, FALSE),
    ('categoria', 'id', 'bigint', TRUE, TRUE),
    ('categoria', 'nome', 'character varying(70)', TRUE, FALSE),
    ('categoria', 'slug', 'character varying(80)', TRUE, FALSE),
    ('jogo_categoria', 'jogo_id', 'bigint', TRUE, FALSE),
    ('jogo_categoria', 'categoria_id', 'bigint', TRUE, FALSE),
    ('pedido', 'id', 'bigint', TRUE, TRUE),
    ('pedido', 'usuario_id', 'bigint', TRUE, FALSE),
    ('pedido', 'status', 'character varying(15)', TRUE, FALSE),
    ('pedido', 'valor_total', 'numeric(12,2)', TRUE, FALSE),
    ('pedido', 'criado_em', 'timestamp with time zone', TRUE, FALSE),
    ('pedido', 'atualizado_em', 'timestamp with time zone', TRUE, FALSE),
    ('item_pedido', 'id', 'bigint', TRUE, TRUE),
    ('item_pedido', 'pedido_id', 'bigint', TRUE, FALSE),
    ('item_pedido', 'jogo_id', 'bigint', TRUE, FALSE),
    ('item_pedido', 'preco_unitario', 'numeric(10,2)', TRUE, FALSE),
    ('pagamento', 'id', 'bigint', TRUE, TRUE),
    ('pagamento', 'pedido_id', 'bigint', TRUE, FALSE),
    ('pagamento', 'forma_pagamento', 'character varying(25)', TRUE, FALSE),
    ('pagamento', 'valor', 'numeric(12,2)', TRUE, FALSE),
    ('pagamento', 'status', 'character varying(15)', TRUE, FALSE),
    ('pagamento', 'criado_em', 'timestamp with time zone', TRUE, FALSE),
    ('pagamento', 'atualizado_em', 'timestamp with time zone', TRUE, FALSE),
    ('biblioteca', 'id', 'bigint', TRUE, TRUE),
    ('biblioteca', 'usuario_id', 'bigint', TRUE, FALSE),
    ('biblioteca', 'jogo_id', 'bigint', TRUE, FALSE),
    ('biblioteca', 'adquirido_em', 'timestamp with time zone', TRUE, FALSE),
    ('auditoria_pagamento', 'id', 'bigint', TRUE, TRUE),
    ('auditoria_pagamento', 'pagamento_id', 'bigint', TRUE, FALSE),
    ('auditoria_pagamento', 'operacao', 'character varying(8)', TRUE, FALSE),
    ('auditoria_pagamento', 'status_anterior', 'character varying(15)', FALSE, FALSE),
    ('auditoria_pagamento', 'status_novo', 'character varying(15)', TRUE, FALSE),
    ('auditoria_pagamento', 'usuario_banco', 'text', TRUE, FALSE),
    ('auditoria_pagamento', 'alterado_em', 'timestamp with time zone', TRUE, FALSE)
),
atual AS (
    SELECT c.relname::TEXT AS tabela,
           a.attname::TEXT AS coluna,
           format_type(a.atttypid, a.atttypmod)::TEXT AS tipo,
           a.attnotnull AS obrigatorio,
           (a.attidentity = 'a') AS identidade
    FROM pg_attribute a
    JOIN pg_class c ON c.oid = a.attrelid
    JOIN pg_namespace n ON n.oid = c.relnamespace
    WHERE n.nspname = 'public'
      AND c.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria', 'pedido', 'item_pedido', 'pagamento', 'biblioteca', 'auditoria_pagamento')
      AND c.relkind IN ('r', 'p')
      AND a.attnum > 0
      AND NOT a.attisdropped
),
comparacao AS (
    SELECT COALESCE(e.tabela, a.tabela) AS tabela,
           COALESCE(e.coluna, a.coluna) AS coluna,
           e.tipo AS tipo_esperado,
           a.tipo AS tipo_encontrado,
           e.obrigatorio AS not_null_esperado,
           a.obrigatorio AS not_null_encontrado,
           e.identidade AS identity_esperada,
           a.identidade AS identity_encontrada,
           CASE
               WHEN e.tabela IS NULL THEN 'COLUNA EXTRA'
               WHEN a.tabela IS NULL THEN 'COLUNA AUSENTE'
               ELSE 'DIFERENCA DE DEFINICAO'
           END AS situacao
    FROM esperado e
    FULL JOIN atual a USING (tabela, coluna)
    WHERE e.tabela IS NULL OR a.tabela IS NULL
       OR e.tipo IS DISTINCT FROM a.tipo
       OR e.obrigatorio IS DISTINCT FROM a.obrigatorio
       OR e.identidade IS DISTINCT FROM a.identidade
)
SELECT * FROM comparacao
ORDER BY tabela, coluna;

-- Teste 3: conferir o destino de cada uma das nove chaves estrangeiras.
WITH esperado(tabela_filha, coluna_fk, tabela_pai, coluna_pk) AS (
    VALUES
    ('jogo_categoria', 'jogo_id', 'jogo', 'id'),
    ('jogo_categoria', 'categoria_id', 'categoria', 'id'),
    ('pedido', 'usuario_id', 'usuario', 'id'),
    ('item_pedido', 'pedido_id', 'pedido', 'id'),
    ('item_pedido', 'jogo_id', 'jogo', 'id'),
    ('pagamento', 'pedido_id', 'pedido', 'id'),
    ('biblioteca', 'usuario_id', 'usuario', 'id'),
    ('biblioteca', 'jogo_id', 'jogo', 'id'),
    ('auditoria_pagamento', 'pagamento_id', 'pagamento', 'id')
),
atual AS (
    SELECT filho.relname::TEXT AS tabela_filha,
           a.attname::TEXT AS coluna_fk,
           pai.relname::TEXT AS tabela_pai,
           b.attname::TEXT AS coluna_pk
    FROM pg_constraint co
    JOIN pg_class filho ON filho.oid = co.conrelid
    JOIN pg_class pai ON pai.oid = co.confrelid
    JOIN pg_namespace ns ON ns.oid = filho.relnamespace
    JOIN pg_attribute a ON a.attrelid = co.conrelid AND a.attnum = co.conkey[1]
    JOIN pg_attribute b ON b.attrelid = co.confrelid AND b.attnum = co.confkey[1]
    WHERE co.contype = 'f'
      AND ns.nspname = 'public'
      AND filho.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria', 'pedido', 'item_pedido', 'pagamento', 'biblioteca', 'auditoria_pagamento')
)
SELECT 'FK AUSENTE' AS situacao, *
FROM (SELECT * FROM esperado EXCEPT SELECT * FROM atual) e
UNION ALL
SELECT 'FK EXTRA', *
FROM (SELECT * FROM atual EXCEPT SELECT * FROM esperado) a
ORDER BY tabela_filha, coluna_fk, situacao;

-- Teste 4: comparar as quantidades de PK, FK, UNIQUE e CHECK.
WITH esperado(tipo, quantidade) AS (
    VALUES ('p', 9), ('f', 9), ('u', 7), ('c', 10)
),
atual AS (
    SELECT con.contype::TEXT AS tipo, COUNT(*)::INT AS quantidade
    FROM pg_constraint con
    JOIN pg_class t ON t.oid = con.conrelid
    JOIN pg_namespace n ON n.oid = t.relnamespace
    WHERE n.nspname = 'public'
      AND t.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria', 'pedido', 'item_pedido', 'pagamento', 'biblioteca', 'auditoria_pagamento')
      AND con.contype IN ('p', 'f', 'u', 'c')
    GROUP BY con.contype
)
SELECT e.tipo,
       CASE e.tipo WHEN 'p' THEN 'PRIMARY KEY'
                   WHEN 'f' THEN 'FOREIGN KEY'
                   WHEN 'u' THEN 'UNIQUE'
                   WHEN 'c' THEN 'CHECK' END AS restricao,
       e.quantidade AS esperado,
       COALESCE(a.quantidade, 0) AS encontrado,
       CASE WHEN e.quantidade = COALESCE(a.quantidade, 0)
            THEN 'OK' ELSE 'VERIFICAR' END AS resultado
FROM esperado e
LEFT JOIN atual a USING (tipo)
ORDER BY e.tipo;

-- Teste 5: comparar as colunas das 9 PRIMARY KEY e 7 UNIQUE.
WITH esperado(tabela, tipo, colunas) AS (
    VALUES
    ('usuario', 'p', ARRAY['id']::TEXT[]),
    ('jogo', 'p', ARRAY['id']::TEXT[]),
    ('categoria', 'p', ARRAY['id']::TEXT[]),
    ('jogo_categoria', 'p', ARRAY['jogo_id', 'categoria_id']::TEXT[]),
    ('pedido', 'p', ARRAY['id']::TEXT[]),
    ('item_pedido', 'p', ARRAY['id']::TEXT[]),
    ('pagamento', 'p', ARRAY['id']::TEXT[]),
    ('biblioteca', 'p', ARRAY['id']::TEXT[]),
    ('auditoria_pagamento', 'p', ARRAY['id']::TEXT[]),
    ('usuario', 'u', ARRAY['email']::TEXT[]),
    ('jogo', 'u', ARRAY['slug']::TEXT[]),
    ('categoria', 'u', ARRAY['nome']::TEXT[]),
    ('categoria', 'u', ARRAY['slug']::TEXT[]),
    ('item_pedido', 'u', ARRAY['pedido_id', 'jogo_id']::TEXT[]),
    ('pagamento', 'u', ARRAY['pedido_id']::TEXT[]),
    ('biblioteca', 'u', ARRAY['usuario_id', 'jogo_id']::TEXT[])
),
atual AS (
    SELECT rel.relname::TEXT AS tabela,
           con.contype::TEXT AS tipo,
           ARRAY(
               SELECT att.attname::TEXT
               FROM unnest(con.conkey) WITH ORDINALITY AS campo(numero, ordem)
               JOIN pg_attribute att
                 ON att.attrelid = con.conrelid
                AND att.attnum = campo.numero
               ORDER BY campo.ordem
           ) AS colunas
    FROM pg_constraint con
    JOIN pg_class rel ON rel.oid = con.conrelid
    JOIN pg_namespace ns ON ns.oid = rel.relnamespace
    WHERE ns.nspname = 'public'
      AND rel.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria',
                          'pedido', 'item_pedido', 'pagamento', 'biblioteca',
                          'auditoria_pagamento')
      AND con.contype IN ('p', 'u')
)
SELECT 'CHAVE AUSENTE' AS situacao, tabela, tipo, colunas
FROM (SELECT * FROM esperado EXCEPT SELECT * FROM atual) faltantes
UNION ALL
SELECT 'CHAVE EXTRA', tabela, tipo, colunas
FROM (SELECT * FROM atual EXCEPT SELECT * FROM esperado) excedentes
ORDER BY tabela, tipo, situacao;

-- Teste 6: conferir ON DELETE RESTRICT, ON UPDATE NO ACTION e validação das FKs.
SELECT rel.relname::TEXT AS tabela,
       con.conname::TEXT AS chave,
       pg_get_constraintdef(con.oid) AS definicao
FROM pg_constraint con
JOIN pg_class rel ON rel.oid = con.conrelid
JOIN pg_namespace ns ON ns.oid = rel.relnamespace
WHERE ns.nspname = 'public'
  AND rel.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria',
                      'pedido', 'item_pedido', 'pagamento', 'biblioteca',
                      'auditoria_pagamento')
  AND con.contype = 'f'
  AND (con.confdeltype <> 'r' OR con.confupdtype <> 'a'
       OR NOT con.convalidated)
ORDER BY tabela, chave;

-- Teste 7: conferir a quantidade de CHECK por tabela.
WITH esperado(tabela, quantidade) AS (
    VALUES ('usuario', 2), ('jogo', 1), ('categoria', 0),
           ('jogo_categoria', 0), ('pedido', 2), ('item_pedido', 1),
           ('pagamento', 3), ('biblioteca', 0),
           ('auditoria_pagamento', 1)
),
atual AS (
    SELECT rel.relname::TEXT AS tabela, COUNT(*)::INT AS quantidade
    FROM pg_constraint con
    JOIN pg_class rel ON rel.oid = con.conrelid
    JOIN pg_namespace ns ON ns.oid = rel.relnamespace
    WHERE ns.nspname = 'public' AND con.contype = 'c'
    GROUP BY rel.relname
)
SELECT e.tabela,
       e.quantidade AS esperado,
       COALESCE(a.quantidade, 0) AS encontrado
FROM esperado e
LEFT JOIN atual a USING (tabela)
WHERE e.quantidade <> COALESCE(a.quantidade, 0)
ORDER BY e.tabela;

-- Teste 8: conferir quais colunas possuem DEFAULT no esquema.
WITH esperado(tabela, coluna) AS (
    VALUES
    ('usuario', 'perfil'),
    ('usuario', 'criado_em'),
    ('jogo', 'ativo'),
    ('jogo', 'criado_em'),
    ('pedido', 'status'),
    ('pedido', 'valor_total'),
    ('pedido', 'criado_em'),
    ('pedido', 'atualizado_em'),
    ('pagamento', 'forma_pagamento'),
    ('pagamento', 'status'),
    ('pagamento', 'criado_em'),
    ('pagamento', 'atualizado_em'),
    ('biblioteca', 'adquirido_em'),
    ('auditoria_pagamento', 'alterado_em')
),
atual AS (
    SELECT rel.relname::TEXT AS tabela, att.attname::TEXT AS coluna
    FROM pg_attrdef def
    JOIN pg_attribute att
      ON att.attrelid = def.adrelid AND att.attnum = def.adnum
    JOIN pg_class rel ON rel.oid = def.adrelid
    JOIN pg_namespace ns ON ns.oid = rel.relnamespace
    WHERE ns.nspname = 'public'
      AND rel.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria',
                          'pedido', 'item_pedido', 'pagamento', 'biblioteca',
                          'auditoria_pagamento')
)
SELECT 'DEFAULT AUSENTE' AS situacao, tabela, coluna
FROM (SELECT * FROM esperado EXCEPT SELECT * FROM atual) faltantes
UNION ALL
SELECT 'DEFAULT EXTRA', tabela, coluna
FROM (SELECT * FROM atual EXCEPT SELECT * FROM esperado) excedentes
ORDER BY tabela, coluna, situacao;

-- Teste 9: listar as expressões CHECK para revisão do conteúdo.
SELECT rel.relname::TEXT AS tabela,
       con.conname::TEXT AS restricao,
       pg_get_constraintdef(con.oid) AS expressao
FROM pg_constraint con
JOIN pg_class rel ON rel.oid = con.conrelid
JOIN pg_namespace ns ON ns.oid = rel.relnamespace
WHERE ns.nspname = 'public'
  AND rel.relname IN ('usuario', 'jogo', 'categoria', 'jogo_categoria',
                      'pedido', 'item_pedido', 'pagamento', 'biblioteca',
                      'auditoria_pagamento')
  AND con.contype = 'c'
ORDER BY tabela, restricao;
