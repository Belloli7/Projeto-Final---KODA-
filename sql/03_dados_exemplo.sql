-- Dados ilustrativos, sem marcas comerciais e sem credenciais de acesso.
INSERT INTO categoria (nome, slug) VALUES
 ('Aventura', 'aventura'), ('RPG', 'rpg'), ('Ação', 'acao'),
 ('Estratégia', 'estrategia'), ('Terror', 'terror'), ('Simulação', 'simulacao')
ON CONFLICT (slug) DO NOTHING;

INSERT INTO jogo (titulo, slug, descricao, preco) VALUES
 ('Nebula Drift', 'nebula-drift', 'Explore rotas entre estrelas e descubra novos mundos.', 79.90),
 ('Forja do Norte', 'forja-do-norte', 'Construa sua lenda em um reino de gelo e aço.', 119.90),
 ('Chrono Circuit', 'chrono-circuit', 'Desafie o tempo em corridas de alta tecnologia.', 59.90),
 ('Noite no Farol', 'noite-no-farol', 'Investigue acontecimentos misteriosos em uma ilha isolada.', 39.90),
 ('Pixel Valley', 'pixel-valley', 'Crie, plante e explore uma pequena comunidade.', 49.90),
 ('Lendas do Eclipse', 'lendas-do-eclipse', 'Enfrente inimigos e escolha o destino do reino.', 99.90)
ON CONFLICT (slug) DO NOTHING;

INSERT INTO jogo_categoria(jogo_id, categoria_id)
SELECT j.id, c.id
FROM (VALUES
    ('nebula-drift','aventura'),
    ('forja-do-norte','rpg'),
    ('chrono-circuit','acao'),
    ('noite-no-farol','terror'),
    ('pixel-valley','simulacao'),
    ('lendas-do-eclipse','rpg'),
    ('lendas-do-eclipse','aventura')
) AS rel(jogo_slug, categoria_slug)
JOIN jogo j ON j.slug = rel.jogo_slug
JOIN categoria c ON c.slug = rel.categoria_slug
ON CONFLICT DO NOTHING;

-- Nao ha usuarios de exemplo com senhas inseguras. Cadastro sera implementado.
