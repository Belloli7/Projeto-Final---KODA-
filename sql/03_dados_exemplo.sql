-- KODA | 03_dados_exemplo.sql
-- PostgreSQL / DBeaver: conectado ao banco "koda".
-- Para executar TUDO no DBeaver: Alt+X (executar script SQL).
-- Para executar UM bloco por vez: posicione o cursor no INSERT e pressione Ctrl+Enter.
-- Cada comando termina em ponto e virgula (;).
-- ON CONFLICT evita duplicar registros quando o script for repetido.
-- Os seis jogos sao ficticios; Nenhum dado pessoal ou senha e inserido.

-- BLOCO 1: cadastrar os jogos (o primeiro ja pode existir no seu banco).
INSERT INTO jogo (titulo, slug, descricao, preco)
VALUES
    ('Nebula Drift', 'nebula-drift',
     'Jogo de aventura espacial.', 79.90),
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

-- BLOCO 2: cadastrar categorias (nao duplica se ja existirem).
INSERT INTO categoria (nome, slug)
VALUES
    ('Aventura', 'aventura'),
    ('RPG', 'rpg'),
    ('Ação', 'acao'),
    ('Estratégia', 'estrategia'),
    ('Terror', 'terror'),
    ('Simulação', 'simulacao')
ON CONFLICT (slug) DO NOTHING;

-- BLOCO 3: vincular jogos e categorias.
INSERT INTO jogo_categoria (jogo_id, categoria_id)
SELECT j.id, c.id
FROM (
    VALUES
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
ON CONFLICT (jogo_id, categoria_id) DO NOTHING;

-- BLOCO 4: conferência (executar apos os tres INSERTs).
SELECT id, titulo, preco, ativo
FROM jogo
ORDER BY id;

SELECT j.titulo, c.nome AS categoria
FROM jogo_categoria jc
JOIN jogo j ON j.id = jc.jogo_id
JOIN categoria c ON c.id = jc.categoria_id
ORDER BY j.titulo, c.nome;

-- No cadastro inicial esperado: 6 jogos, 6 categorias e 7 vinculos.
-- Se o resultado for diferente, verificar erros no painel de execucao.
