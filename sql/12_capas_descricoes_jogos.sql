-- KODA | Atualizacao editorial dos seis jogos ficticios
-- Executar no DBeaver conectado ao banco "koda" como usuario com UPDATE em jogo.
-- Idempotente: pode ser executado novamente sem duplicar registros.
-- Nao altera IDs, precos, compras, categorias relacionais ou contas.
BEGIN;

UPDATE public.jogo
SET descricao = 'Explore os confins de uma galáxia desconhecida, pilote naves futuristas e descubra os segredos escondidos entre estrelas e nebulosas. Enfrente perigos cósmicos, explore planetas misteriosos e embarque em uma aventura onde cada descoberta pode mudar o destino do universo.',
    imagem_url = '/capas/nebula_drift.jpeg'
WHERE slug = 'nebula-drift';

UPDATE public.jogo
SET descricao = 'Em um reino dominado pelo gelo e por antigas lendas, um guerreiro precisa enfrentar criaturas poderosas e desvendar os mistérios de uma civilização esquecida. Forje armas lendárias, explore fortalezas congeladas e escreva sua própria história nas terras implacáveis do Norte.',
    imagem_url = '/capas/forja_do_norte.jpeg'
WHERE slug = 'forja-do-norte';

UPDATE public.jogo
SET descricao = 'Prepare-se para corridas eletrizantes em cidades futuristas iluminadas por neon. Assuma o controle de veículos de alta tecnologia, enfrente pilotos habilidosos e desafie os limites da velocidade em circuitos repletos de adrenalina. Aqui, cada milésimo de segundo pode decidir a vitória.',
    imagem_url = '/capas/chrono_circuit.jpeg'
WHERE slug = 'chrono-circuit';

UPDATE public.jogo
SET descricao = 'Uma ilha isolada, um farol abandonado e acontecimentos que ninguém consegue explicar. Durante uma noite de tempestade, você precisará investigar desaparecimentos misteriosos, encontrar pistas e sobreviver aos segredos que se escondem na escuridão. Mas cuidado: talvez você não esteja sozinho.',
    imagem_url = '/capas/noite_no_farol.jpeg'
WHERE slug = 'noite-no-farol';

UPDATE public.jogo
SET descricao = 'Deixe a correria para trás e comece uma nova vida em um vale cheio de possibilidades. Construa sua casa, cultive plantações, cuide dos animais e transforme um pequeno terreno em uma comunidade próspera. Explore paisagens encantadoras e crie seu próprio paraíso, bloco por bloco.',
    imagem_url = '/capas/pixel_valley.jpeg'
WHERE slug = 'pixel-valley';

UPDATE public.jogo
SET descricao = 'Quando um eclipse ancestral mergulha o reino em uma escuridão misteriosa, antigas forças despertam e ameaçam destruir o equilíbrio do mundo. Explore terras esquecidas, enfrente criaturas lendárias e descubra o poder de uma magia perdida. O destino do reino está em suas mãos.',
    imagem_url = '/capas/lendas_do_eclipse.jpeg'
WHERE slug = 'lendas-do-eclipse';
COMMIT;

-- Conferencia apos executar:
SELECT titulo, slug, descricao, imagem_url
FROM public.jogo
WHERE slug IN ('nebula-drift', 'forja-do-norte', 'chrono-circuit', 'noite-no-farol', 'pixel-valley', 'lendas-do-eclipse')
ORDER BY titulo;
