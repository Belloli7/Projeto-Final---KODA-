# Dicionário de dados — KODA

Referência do esquema PostgreSQL definido em [sql/01_tabelas.sql](../sql/01_tabelas.sql). São **9 tabelas e 48 colunas** após a adição de `usuario.apelido` (migração [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) para bancos existentes). A coluna **Nulo?** indica se o valor `NULL` é permitido.

## 1. `usuario`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; `GENERATED ALWAYS AS IDENTITY` |
| `nome` | `VARCHAR(120)` | Não | `CHECK (length(trim(nome)) >= 2)` |
| `apelido` | `VARCHAR(32)` | Sim | Nome de exibição opcional; validado pela API (3 a 32 caracteres, letras/números, `_`, `-`, `.`) |
| `email` | `VARCHAR(180)` | Não | `UNIQUE` |
| `senha_hash` | `VARCHAR(255)` | Não | Campo obrigatório para hash de senha |
| `perfil` | `VARCHAR(15)` | Não | Padrão `CLIENTE`; `CHECK IN ('CLIENTE','ADMIN')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 2. `jogo`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `titulo` | `VARCHAR(140)` | Não | Título do jogo |
| `slug` | `VARCHAR(150)` | Não | `UNIQUE` |
| `descricao` | `TEXT` | Não | Descrição |
| `preco` | `NUMERIC(10,2)` | Não | `CHECK (preco >= 0)` |
| `imagem_url` | `TEXT` | Sim | URL da imagem |
| `ativo` | `BOOLEAN` | Não | Padrão `TRUE` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 3. `categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `nome` | `VARCHAR(70)` | Não | `UNIQUE` |
| `slug` | `VARCHAR(80)` | Não | `UNIQUE` |

## 4. `jogo_categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `jogo_id` | `BIGINT` | Não | PK composta; FK para `jogo(id)` |
| `categoria_id` | `BIGINT` | Não | PK composta; FK para `categoria(id)` |

**PK composta:** `(jogo_id, categoria_id)`.

## 5. `pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `status` | `VARCHAR(15)` | Não | Padrão `ABERTO`; `CHECK IN ('ABERTO','PAGO','CANCELADO')` |
| `valor_total` | `NUMERIC(12,2)` | Não | Padrão `0`; `CHECK (valor_total >= 0)` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 6. `item_pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `preco_unitario` | `NUMERIC(10,2)` | Não | Valor histórico; `CHECK (preco_unitario >= 0)` |

**Unicidade:** `UNIQUE (pedido_id, jogo_id)`.

## 7. `pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` e `UNIQUE` |
| `forma_pagamento` | `VARCHAR(25)` | Não | Padrão `SIMULADO`; `CHECK (forma_pagamento = 'SIMULADO')` |
| `valor` | `NUMERIC(12,2)` | Não | `CHECK (valor >= 0)` |
| `status` | `VARCHAR(15)` | Não | Padrão `PENDENTE`; `CHECK IN ('PENDENTE','APROVADO','RECUSADO','CANCELADO')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 8. `biblioteca`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `adquirido_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

**Unicidade:** `UNIQUE (usuario_id, jogo_id)`.

## 9. `auditoria_pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pagamento_id` | `BIGINT` | Não | FK para `pagamento(id)` |
| `operacao` | `VARCHAR(8)` | Não | `CHECK IN ('INSERT','UPDATE')` |
| `status_anterior` | `VARCHAR(15)` | Sim | Nulo na inserção inicial |
| `status_novo` | `VARCHAR(15)` | Não | Estado registrado na auditoria |
| `usuario_banco` | `TEXT` | Não | Usuário da sessão do PostgreSQL |
| `alterado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## Observações de integridade

- As FKs definidas no script usam `ON DELETE RESTRICT`: registros referenciados não podem ser removidos enquanto houver dependentes.
- Os estados válidos são limitados por `CHECK`, enquanto **transições** de negócio (aprovar/cancelar) são controladas pelas procedures.
- O preço de `item_pedido` é histórico; `pedido.valor_total` e `pagamento.valor` são validados contra os itens na confirmação.
- Campos `atualizado_em` recebem `now()` **por padrão na inserção**. Suas alterações posteriores são feitas pelos comandos que implementam a regra de negócio; o padrão sozinho não atualiza a coluna automaticamente.
- O arquivo de criação usa `BIGINT GENERATED ALWAYS AS IDENTITY` em todos os IDs simples. A associação `jogo_categoria` usa PK composta.

**Conferência da estrutura no PostgreSQL:** [10_validar_modelo.sql](../sql/10_validar_modelo.sql) (somente consultas, sem alterar dados).

**Modelo relacional:** [diagrama e justificativa de normalização](modelo-relacional.md). **SQL de referência:** [01_tabelas.sql](../sql/01_tabelas.sql).
