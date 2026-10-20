# Modelo lógico relacional — KODA

Modelo do banco PostgreSQL usado no projeto acadêmico. O diagrama abaixo representa as **9 tabelas** de `sql/01_tabelas.sql`; tipos detalhados, nulidade e valores padrão estão no [dicionário de dados](dicionario-de-dados.md).

```mermaid
erDiagram
    USUARIO ||--o{ PEDIDO : realiza
    USUARIO ||--o{ BIBLIOTECA : possui
    JOGO ||--o{ BIBLIOTECA : integra
    PEDIDO ||--o{ ITEM_PEDIDO : contem
    JOGO ||--o{ ITEM_PEDIDO : vendido_em
    PEDIDO ||--o| PAGAMENTO : recebe
    PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : gera
    JOGO ||--o{ JOGO_CATEGORIA : classifica
    CATEGORIA ||--o{ JOGO_CATEGORIA : agrupa

    USUARIO {
        bigint id PK
        varchar nome
        varchar email UK
        varchar senha_hash
        varchar perfil
        timestamptz criado_em
    }
    JOGO {
        bigint id PK
        varchar titulo
        varchar slug UK
        text descricao
        numeric preco
        text imagem_url
        boolean ativo
        timestamptz criado_em
    }
    CATEGORIA {
        bigint id PK
        varchar nome UK
        varchar slug UK
    }
    JOGO_CATEGORIA {
        bigint jogo_id PK,FK
        bigint categoria_id PK,FK
    }
    PEDIDO {
        bigint id PK
        bigint usuario_id FK
        varchar status
        numeric valor_total
        timestamptz criado_em
        timestamptz atualizado_em
    }
    ITEM_PEDIDO {
        bigint id PK
        bigint pedido_id FK
        bigint jogo_id FK
        numeric preco_unitario
    }
    PAGAMENTO {
        bigint id PK
        bigint pedido_id FK,UK
        varchar forma_pagamento
        numeric valor
        varchar status
        timestamptz criado_em
        timestamptz atualizado_em
    }
    BIBLIOTECA {
        bigint id PK
        bigint usuario_id FK
        bigint jogo_id FK
        timestamptz adquirido_em
    }
    AUDITORIA_PAGAMENTO {
        bigint id PK
        bigint pagamento_id FK
        varchar operacao
        varchar status_anterior
        varchar status_novo
        text usuario_banco
        timestamptz alterado_em
    }
```

**Legenda:** PK = chave primária; FK = chave estrangeira; UK = valor único. `||` significa um registro obrigatório no lado indicado; `o{` indica zero ou muitos; `o|` indica zero ou um.

## Relacionamentos e integridade

- Cada `pedido` pertence a um `usuario`, e cada `item_pedido` associa um pedido a um jogo. `UNIQUE (pedido_id, jogo_id)` evita repetir o mesmo jogo no pedido.
- `jogo_categoria` implementa o relacionamento muitos-para-muitos entre jogos e categorias usando **chave primária composta**.
- Um pedido possui no máximo um `pagamento` no modelo atual, graças ao `UNIQUE` de `pagamento.pedido_id`.
- A tabela `biblioteca` registra quais jogos estão disponíveis para cada usuário. `UNIQUE (usuario_id, jogo_id)` impede duplicar a mesma aquisição.
- `auditoria_pagamento` guarda os registros de inserção/alteração do status de cada pagamento.

**Observação importante:** a cardinalidade entre `pedido` e `item_pedido` no diagrama permite inicialmente **zero itens**, pois o esquema não impõe um mínimo por FK. A procedure de confirmação impede pagar um pedido sem itens; isso é uma **regra de negócio**, não uma restrição da tabela.

## Justificativa de normalização

- **1ª Forma Normal (1FN):** cada coluna mantém um valor simples; as categorias não são armazenadas como lista em `jogo`, e os itens do pedido ocupam linhas separadas.
- **2ª Forma Normal (2FN):** a tabela de associação `jogo_categoria` possui PK composta e nenhum atributo não chave dependente de apenas uma parte da chave. As demais tabelas utilizam identificadores como chave primária.
- **3ª Forma Normal (3FN):** os dados descritivos de usuários, jogos e categorias ficam nas suas respectivas tabelas, e os demais registros os referenciam por FK. Por exemplo, `pedido` guarda `usuario_id`, e não uma cópia de nome e e-mail; `item_pedido` guarda `jogo_id`, e não o título.

### Valores mantidos por regra de negócio

- `item_pedido.preco_unitario` registra o **preço histórico da venda**, mesmo que `jogo.preco` mude depois.
- `pedido.valor_total` e `pagamento.valor` guardam valores consolidados da operação. Há uma **redundância controlada**: os valores precisam corresponder à soma dos itens, e a procedure `sp_confirmar_pagamento` valida essa igualdade antes de aprovar.
- `biblioteca` materializa o direito de acesso após a compra; a trigger `tg_liberar_biblioteca` realiza a liberação quando o pedido muda para `PAGO`.

A estrutura segue uma organização relacional normalizada, com dados operacionais derivados armazenados intencionalmente. A revisão documental não substitui a validação do professor nem um teste completo de todas as invariantes.

**Fontes do projeto:** [criação das tabelas](../sql/01_tabelas.sql) · [Stored Procedures](../sql/06_procedures.sql) · [Triggers](../sql/05_triggers.sql) · [Dicionário completo](dicionario-de-dados.md).
