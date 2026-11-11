-- KODA | 13_admin_catalogo.sql
-- Habilita insercao e desativacao logica de jogos pela API quando ela
-- conecta como koda_api (membro do grupo koda_operacao).
-- Executar UMA VEZ no banco koda, pelo DBeaver, com conta administradora.
-- Seguro para repetir. Nao altera jogos nem pedidos ja cadastrados.
--
-- A API usa categoria EXISTENTE no cadastro. Excluir jogo significa
-- UPDATE jogo.ativo = FALSE, preservando pedidos e bibliotecas.
-- Perfil ADMIN pertence a tabela usuario e e validado por JWT pelo Spring.
--
-- Se o grupo koda_operacao ainda nao existir, execute sql/07_permissoes.sql
-- antes deste script, pois esta migracao pressupoe a configuracao de papeis.

GRANT INSERT, UPDATE (ativo) ON TABLE public.jogo TO koda_operacao;
GRANT INSERT ON TABLE public.jogo_categoria TO koda_operacao;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO koda_operacao;

-- Conferencia do acesso ao catalogo e do UPDATE restrito a valor_total do pedido.
SELECT
    has_table_privilege('koda_api', 'public.jogo', 'INSERT') AS pode_inserir_jogos,
    has_column_privilege('koda_api', 'public.jogo', 'ativo', 'UPDATE') AS pode_desativar_jogos,
    has_table_privilege('koda_api', 'public.jogo_categoria', 'INSERT') AS pode_vincular_categoria,
    has_column_privilege('koda_api', 'public.pedido', 'valor_total', 'UPDATE') AS pode_atualizar_total_pedido,
    has_column_privilege('koda_api', 'public.pedido', 'status', 'UPDATE') AS pode_alterar_status_pedido;

-- Para testar a area ADMIN, promover apenas uma conta de teste propria e
-- autorizada com credenciais de administrador do banco. Nao versionar emails
-- pessoais nem senhas: nao ha promocao automatica neste script.
