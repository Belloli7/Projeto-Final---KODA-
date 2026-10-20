-- KODA | 03_dados_exemplo.sql
-- Execute no PostgreSQL pelo DBeaver, conectado ao banco "koda".
-- Ctrl+Enter executa o comando do cursor; Alt+X executa o script inteiro.
-- Cada comando termina com ponto e virgula (;).
-- ON CONFLICT evita inserir registros duplicados.
-- Jogos e categorias sao ficticios; nao contem dados pessoais ou senhas.

-- PASSO 1: jogo inicial, inserido separadamente e confirmado pela equipe.
INSERT INTO jogo (titulo, slug, descricao, preco)
VALUES (
    'Nebula Drift', 'nebula-drift',
    'Jogo de aventura espacial.', 79.90
)
ON CONFLICT (slug) DO NOTHING;

-- PASSO 2: os outros cinco jogos (comando confirmado pela equipe).
INSERT INTO jogo (titulo, slug, descricao, preco)
VALUES
    ('Forja do Norte', 'forja-do-norte',
     'Jogo de RPG em um reino de gelo.', 119.90),
    ('Chrono Circuit', 'chrono-circuit',
     'Jogo de corrida futurista.', 59.90),
    ('Noite no Farol', 'noite-no-farol',
     'Jogo de terror e investigação.', 39.90),
    ('Pixel Valley', 'pixel-valley',
     'Jogo de simulação e construção.', 49.90),
    ('Lendas do Eclipse', 'lendas-do-eclipse',
     'Jogo de RPG e aventura.', 99.90)
ON CONFLICT (slug) DO NOTHING;

-- PASSO 3: as seis categorias (confirmadas pela equipe).
INSERT INTO categoria (nome, slug)
VALUES
    ('Aventura', 'aventura'),
    ('RPG', 'rpg'),
    ('Ação', 'acao'),
    ('Estratégia', 'estrategia'),
    ('Terror', 'terror'),
    ('Simulação', 'simulacao')
ON CONFLICT (slug) DO NOTHING;

SELECT * FROM categoria ORDER BY id;

-- PASSO 4: sete relacionamentos entre jogos e categorias (confirmados).
INSERT INTO jogo_categoria (jogo_id, categoria_id)
SELECT j.id, c.id
FROM (VALUES
    ('nebula-drift', 'aventura'),
    ('forja-do-norte', 'rpg'),
    ('chrono-circuit', 'acao'),
    ('noite-no-farol', 'terror'),
    ('pixel-valley', 'simulacao'),
    ('lendas-do-eclipse', 'rpg'),
    ('lendas-do-eclipse', 'aventura')
) AS rel(jogo_slug, categoria_slug)
JOIN jogo j ON j.slug = rel.jogo_slug
JOIN categoria c ON c.slug = rel.categoria_slug
ON CONFLICT DO NOTHING;

-- PASSO 5: conferir os jogos e as categorias associadas (JOIN).
SELECT j.titulo AS jogo, c.nome AS categoria
FROM jogo_categoria jc
JOIN jogo j ON j.id = jc.jogo_id
JOIN categoria c ON c.id = jc.categoria_id
ORDER BY j.titulo;

-- Em um banco novo, espera-se 6 jogos, 6 categorias e 7 relacionamentos.
SELECT (SELECT COUNT(*) FROM jogo) AS total_jogos,
       (SELECT COUNT(*) FROM categoria) AS total_categorias,
       (SELECT COUNT(*) FROM jogo_categoria) AS total_vinculos;
