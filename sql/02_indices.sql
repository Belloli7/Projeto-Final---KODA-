-- Indices complementares: chaves primarias e UNIQUE ja possuem indice.
CREATE INDEX IF NOT EXISTS idx_jogo_ativo_titulo ON jogo (titulo) WHERE ativo = TRUE;
CREATE INDEX IF NOT EXISTS idx_pedido_usuario_data ON pedido (usuario_id, criado_em DESC);
CREATE INDEX IF NOT EXISTS idx_pedido_status_data ON pedido (status, criado_em DESC);
CREATE INDEX IF NOT EXISTS idx_item_pedido_jogo ON item_pedido (jogo_id);
CREATE INDEX IF NOT EXISTS idx_jogo_categoria_categoria ON jogo_categoria (categoria_id);
CREATE INDEX IF NOT EXISTS idx_biblioteca_usuario ON biblioteca (usuario_id);
CREATE INDEX IF NOT EXISTS idx_auditoria_pagamento_data
    ON auditoria_pagamento (pagamento_id, alterado_em DESC);
