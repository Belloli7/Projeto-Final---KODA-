# Modelo relacional proposto — KODA

> Primeira versão do modelo. Normalização, chaves e regras precisam de revisão e testes.

```mermaid
erDiagram
 USUARIO ||--o{ PEDIDO : compra
 USUARIO ||--o{ BIBLIOTECA : acessa
 JOGO ||--o{ BIBLIOTECA : integra
 PEDIDO ||--|{ ITEM_PEDIDO : contem
 JOGO ||--o{ ITEM_PEDIDO : vendido
 PEDIDO ||--o| PAGAMENTO : tem
 PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : audita
 JOGO ||--o{ JOGO_CATEGORIA : classificado
 CATEGORIA ||--o{ JOGO_CATEGORIA : organiza
 USUARIO { bigint id PK
  varchar nome
  varchar email UK
  varchar senha_hash
  varchar perfil }
 JOGO { bigint id PK
  varchar titulo
  varchar slug UK
  text descricao
  numeric preco
  boolean ativo }
 CATEGORIA { bigint id PK
  varchar nome UK
  varchar slug UK }
 JOGO_CATEGORIA { bigint jogo_id PK,FK
  bigint categoria_id PK,FK }
 PEDIDO { bigint id PK
  bigint usuario_id FK
  varchar status
  numeric valor_total }
 ITEM_PEDIDO { bigint id PK
  bigint pedido_id FK
  bigint jogo_id FK
  numeric preco_unitario }
 PAGAMENTO { bigint id PK
  bigint pedido_id FK,UK
  numeric valor
  varchar status }
 BIBLIOTECA { bigint id PK
  bigint usuario_id FK
  bigint jogo_id FK }
 AUDITORIA_PAGAMENTO { bigint id PK
  bigint pagamento_id FK
  varchar operacao
  varchar status_novo }
```

## Normalização
- **1FN:** colunas atômicas; gêneros/categorias não armazenados como lista em `jogo`.
- **2FN:** a associação N:N `jogo_categoria` possui chave composta, sem atributos parcialmente dependentes.
- **3FN:** dados de usuários, jogos, pedidos, pagamentos e categorias em relações independentes, evitando duplicar dados descritivos.
- **Exceções intencionais:** `item_pedido.preco_unitario` é fotografia histórica do preço; `pedido.valor_total` é valor consolidado para conferência; ambos exigem verificação transacional.
- A liberação de biblioteca depende do pedido pago. Confirmar invariantes em testes.

Fonte executável do esquema: [01_tabelas.sql](../sql/01_tabelas.sql).
