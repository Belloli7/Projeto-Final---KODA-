-- KODA | 16_edicao_jogos.sql
-- Habilita a edicao de titulo, descricao, preco, imagem e categoria dos jogos
-- ativos pelo painel ADMIN (RF14). Execute como administrador no banco koda.
-- Seguro para repetir: apenas GRANTs; nao modifica jogos ou compras antigas.
-- Exige os grupos de sql/07_permissoes.sql e os INSERTs de sql/13_admin_catalogo.sql.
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

-- Mantem a atualizacao de jogo restrita aos campos editaveis (sem alterar id/ativo).
GRANT UPDATE (titulo, descricao, preco, imagem_url)
    ON TABLE public.jogo TO koda_operacao;

-- A edicao troca os vinculos atuais por UMA categoria existente.
-- O INSERT em jogo_categoria ja e concedido por sql/13_admin_catalogo.sql.
GRANT DELETE ON TABLE public.jogo_categoria TO koda_operacao;
COMMIT;

-- Conferir a autorizacao para koda_api (esperado: true para todos).
SELECT
    has_column_privilege('koda_api', 'public.jogo', 'titulo', 'UPDATE') AS editar_titulo,
    has_column_privilege('koda_api', 'public.jogo', 'descricao', 'UPDATE') AS editar_descricao,
    has_column_privilege('koda_api', 'public.jogo', 'preco', 'UPDATE') AS editar_preco,
    has_column_privilege('koda_api', 'public.jogo', 'imagem_url', 'UPDATE') AS editar_imagem,
    has_table_privilege('koda_api', 'public.jogo_categoria', 'DELETE') AS remover_vinculos_categoria,
    has_table_privilege('koda_api', 'public.jogo_categoria', 'INSERT') AS criar_vinculo_categoria;

-- A alteracao exige JWT ADMIN na API, validado pelo Spring Security.
-- Os registros em item_pedido, pedido, biblioteca e auditoria nao sao atualizados.
