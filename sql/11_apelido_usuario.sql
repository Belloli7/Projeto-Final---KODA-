-- KODA | 11_apelido_usuario.sql
-- Execute uma unica vez (ou repita com seguranca) no banco existente "koda".
-- Execute como usuario administrador; preserva os usuarios e os pedidos.
-- A coluna apelido deve existir antes de iniciar o backend.
BEGIN;

ALTER TABLE usuario
    ADD COLUMN IF NOT EXISTS apelido VARCHAR(32);

-- Se a API usa o role koda_operacao, concede alteracao dos campos de perfil.
-- Reexecutar esta migracao eh seguro mesmo para quem ja criou a coluna manualmente.
DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'koda_operacao') THEN
        GRANT UPDATE (nome, apelido) ON usuario TO koda_operacao;
    END IF;
END;
$$;

COMMIT;

-- Confira a nova coluna sem alterar registros.
SELECT column_name, data_type, character_maximum_length, is_nullable
FROM information_schema.columns
WHERE table_schema = 'public' AND table_name = 'usuario' AND column_name = 'apelido';
