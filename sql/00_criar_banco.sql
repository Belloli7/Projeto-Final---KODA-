-- Executar UMA VEZ conectado ao banco 'postgres', nao a 'koda'.
-- Ex.: psql -U postgres -d postgres -f sql/00_criar_banco.sql
-- A criacao da base nao usa IF NOT EXISTS; se ja existir, ignore este passo.
CREATE DATABASE koda WITH ENCODING 'UTF8';
