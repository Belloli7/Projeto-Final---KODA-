-- KODA | Modelo logico relacional inicial | PostgreSQL 14+
-- Executar no banco koda. As migracoes para bases ja existentes estao nos scripts 11 a 15.
-- Para instalacoes novas, este esquema ja inclui usuario.apelido; confira a ordem no README.
BEGIN;

CREATE TABLE IF NOT EXISTS usuario (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(120) NOT NULL CHECK (length(trim(nome)) >= 2),
    apelido VARCHAR(32),
    email VARCHAR(180) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    perfil VARCHAR(15) NOT NULL DEFAULT 'CLIENTE'
        CHECK (perfil IN ('CLIENTE', 'ADMIN')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS jogo (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo VARCHAR(140) NOT NULL,
    slug VARCHAR(150) NOT NULL UNIQUE,
    descricao TEXT NOT NULL,
    preco NUMERIC(10,2) NOT NULL CHECK (preco >= 0),
    imagem_url TEXT,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS categoria (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(70) NOT NULL UNIQUE,
    slug VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS jogo_categoria (
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    categoria_id BIGINT NOT NULL REFERENCES categoria(id) ON DELETE RESTRICT,
    PRIMARY KEY (jogo_id, categoria_id)
);

CREATE TABLE IF NOT EXISTS pedido (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE RESTRICT,
    status VARCHAR(15) NOT NULL DEFAULT 'ABERTO'
        CHECK (status IN ('ABERTO', 'PAGO', 'CANCELADO')),
    valor_total NUMERIC(12,2) NOT NULL DEFAULT 0 CHECK (valor_total >= 0),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    atualizado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS item_pedido (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id BIGINT NOT NULL REFERENCES pedido(id) ON DELETE RESTRICT,
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    preco_unitario NUMERIC(10,2) NOT NULL CHECK (preco_unitario >= 0),
    UNIQUE (pedido_id, jogo_id)
);

CREATE TABLE IF NOT EXISTS pagamento (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id BIGINT NOT NULL UNIQUE REFERENCES pedido(id) ON DELETE RESTRICT,
    forma_pagamento VARCHAR(25) NOT NULL DEFAULT 'SIMULADO'
        CHECK (forma_pagamento = 'SIMULADO'),
    valor NUMERIC(12,2) NOT NULL CHECK (valor >= 0),
    status VARCHAR(15) NOT NULL DEFAULT 'PENDENTE'
        CHECK (status IN ('PENDENTE', 'APROVADO', 'RECUSADO', 'CANCELADO')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    atualizado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS biblioteca (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE RESTRICT,
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    adquirido_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (usuario_id, jogo_id)
);

CREATE TABLE IF NOT EXISTS auditoria_pagamento (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pagamento_id BIGINT NOT NULL REFERENCES pagamento(id) ON DELETE RESTRICT,
    operacao VARCHAR(8) NOT NULL CHECK (operacao IN ('INSERT', 'UPDATE')),
    status_anterior VARCHAR(15),
    status_novo VARCHAR(15) NOT NULL,
    usuario_banco TEXT NOT NULL,
    alterado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

COMMIT;
