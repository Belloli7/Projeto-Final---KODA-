# Dicionário de dados inicial

| Tabela | Papel | PK | FKs / principais restrições |
|---|---|---|---|
| `usuario` | Contas, perfis CLIENTE/ADMIN | `id` | `email` UNIQUE; `senha_hash` obrigatória |
| `jogo` | Produtos do catálogo | `id` | `slug` UNIQUE; `preco >= 0` |
| `categoria` | Classificação de jogos | `id` | `nome`, `slug` UNIQUE |
| `jogo_categoria` | N:N jogo/categoria | (`jogo_id`, `categoria_id`) | FKs para jogo e categoria |
| `pedido` | Pedido de usuário | `id` | `usuario_id` FK; status ABERTO/PAGO/CANCELADO |
| `item_pedido` | Jogos e valores históricos do pedido | `id` | FKs pedido e jogo; UNIQUE (pedido_id,jogo_id) |
| `pagamento` | Uma tentativa de pagamento simulada por pedido | `id` | `pedido_id` UNIQUE FK; status controlado |
| `biblioteca` | Direitos de acesso dos clientes | `id` | UNIQUE (usuario_id,jogo_id); duas FKs |
| `auditoria_pagamento` | Histórico de alteração do pagamento | `id` | `pagamento_id` FK e campos de estado/usuário/data |

**Tipos:** IDs `BIGINT IDENTITY`; valores monetários `NUMERIC(10,2)` ou `NUMERIC(12,2)`; momentos `TIMESTAMPTZ`; estados `VARCHAR` com `CHECK`.

**Campos detalhados, tamanhos e defaults:** documentados no arquivo-fonte [01_tabelas.sql](../sql/01_tabelas.sql). Este dicionário deve ser expandido com cada coluna, nulidade e exemplos antes da entrega final.
