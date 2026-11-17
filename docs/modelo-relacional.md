# Modelo lógico relacional — KODA

**Modelo lógico do PostgreSQL, revisado contra o SQL de criação.** O diagrama atualizado apresenta as 9 relações e suas 48 colunas, incluindo `usuario.apelido` opcional. Para ver tamanhos, nulidade, padrões e regras por campo, consulte o [dicionário de dados](dicionario-de-dados.md).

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
        varchar apelido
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


**Legenda do diagrama:** `PK` = chave primária; `FK` = chave estrangeira; `UK` = atributo único. `||` significa exatamente um no lado indicado; `o{` significa zero ou muitos; `o|` significa zero ou um. O diagrama indica a cardinalidade efetivamente imposta pelo esquema (não a cardinalidade ideal de uma compra concluída).

## Mapeamento das 9 chaves estrangeiras

| Coluna FK (origem) | Coluna referenciada (destino) |
|---|---|
| `jogo_categoria.jogo_id` | `jogo.id` |
| `jogo_categoria.categoria_id` | `categoria.id` |
| `pedido.usuario_id` | `usuario.id` |
| `item_pedido.pedido_id` | `pedido.id` |
| `item_pedido.jogo_id` | `jogo.id` |
| `pagamento.pedido_id` | `pedido.id` |
| `biblioteca.usuario_id` | `usuario.id` |
| `biblioteca.jogo_id` | `jogo.id` |
| `auditoria_pagamento.pagamento_id` | `pagamento.id` |

Todas as FKs acima são `NOT NULL` e utilizam `ON DELETE RESTRICT`, conforme `sql/01_tabelas.sql`. Assim, cada linha filha precisa referenciar uma linha pai, e a exclusão do pai é impedida enquanto houver filhos.

## Cardinalidades e chaves alternativas

| Associação | Cardinalidade implementada | Observação |
|---|---|---|
| `usuario` → `pedido` | 1 para 0..N | Pedido possui um usuário obrigatório |
| `usuario` → `biblioteca` | 1 para 0..N | A aquisição aponta para um usuário |
| `jogo` → `biblioteca` | 1 para 0..N | Um jogo pode estar na biblioteca de vários usuários |
| `pedido` → `item_pedido` | 1 para 0..N | Pedido **aberto pode ter zero itens**; a confirmação impede pagar sem itens |
| `jogo` → `item_pedido` | 1 para 0..N | Um jogo pode constar de vários pedidos |
| `pedido` → `pagamento` | 1 para 0..1 | `pagamento.pedido_id` é obrigatório e `UNIQUE` |
| `pagamento` → `auditoria_pagamento` | 1 para 0..N | Cada auditoria pertence a um pagamento |
| `jogo` → `jogo_categoria` | 1 para 0..N | Associação N:N com `categoria` |
| `categoria` → `jogo_categoria` | 1 para 0..N | Associação N:N com `jogo` |

**Chaves primárias:** as 9 tabelas têm PK. O relacionamento `jogo_categoria` usa a **PK composta** `(jogo_id, categoria_id)`; as outras oito tabelas usam `id BIGINT GENERATED ALWAYS AS IDENTITY`.

**Sete restrições UNIQUE além das PKs:** `usuario(email)`, `jogo(slug)`, `categoria(nome)`, `categoria(slug)`, `item_pedido(pedido_id, jogo_id)`, `pagamento(pedido_id)` e `biblioteca(usuario_id, jogo_id)`. Quando uma unicidade envolve duas colunas, a combinação é única, **não cada coluna individualmente**. Por isso, as unicidades compostas são detalhadas aqui em vez de marcar cada coluna como `UK` no desenho.

**Dez restrições CHECK:** validam nome/perfil de usuário, preço de jogo, status/total de pedido, preço de item, modalidade/valor/status de pagamento e operação de auditoria. Veja as expressões integrais em [01_tabelas.sql](../sql/01_tabelas.sql).

## Justificativa da normalização

**Primeira Forma Normal (1FN):** os atributos armazenam valores únicos por coluna; listas de categorias e de itens não ficam dentro da tabela `jogo` ou `pedido`. Cada combinação jogo/categoria e cada item de pedido é uma linha específica.

**Segunda Forma Normal (2FN):** `jogo_categoria`, que tem PK composta, não possui atributos não-chave que dependam somente de `jogo_id` ou somente de `categoria_id`. As outras tabelas têm PK simples; nas tabelas com unicidade composta alternativa, `preco_unitario` descreve a combinação de pedido e jogo, e `adquirido_em` descreve a aquisição de um jogo por usuário.

**Terceira Forma Normal (3FN):** informações descritivas de `usuario`, `jogo` e `categoria` ficam em suas próprias relações. O pedido armazena a FK `usuario_id`, sem copiar nome e e-mail; os itens referenciam jogos sem copiar títulos; pagamentos e auditorias ficam em relações separadas. Essas separações evitam dependências transitivas usuais e reduzem anomalias de atualização.

### Dados históricos, derivados e decisões explícitas

- `item_pedido.preco_unitario` **não é cópia indevida** de `jogo.preco`: representa o preço praticado na transação, que deve permanecer histórico.
- `pedido.valor_total` e `pagamento.valor` são valores consolidados armazenados por conveniência de operação e auditoria. Há redundância **entre tabelas**; a procedure `sp_confirmar_pagamento` compara os dois valores com a soma dos itens antes da aprovação. As restrições de coluna isoladas não garantem essa igualdade em todas as alterações possíveis.
- `biblioteca` materializa os direitos de acesso; a trigger `tg_liberar_biblioteca` inclui os jogos quando o pedido passa para `PAGO`.
- A separação entre `pedido` e `pagamento` preserva o fluxo de estados do pagamento simulado e permite auditoria de suas alterações.

**Limites das garantias atuais:** a modelagem e os CHECKs não impõem sozinhos todas as regras do aplicativo. Por exemplo, a proibição de vender jogo inativo, a consulta apenas dos próprios pedidos e a consistência entre totais durante a criação do pedido dependem da lógica da aplicação/fluxo de operações e dos privilégios. Isso é distinto do requisito acadêmico de desenhar e justificar a estrutura relacional.

## Evolução de perfil (09/11/2026)

A tabela `usuario` ganhou a coluna opcional `apelido VARCHAR(32)`, totalizando agora **48 colunas em 9 tabelas**. O nome original (`usuario.nome`) permanece inalterado. A validação de tamanho e caracteres é feita pelo serviço Java; a coluna não acrescenta PK, FK, UNIQUE nem CHECK. Para bases já criadas, execute [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) antes de iniciar o backend atualizado. Conferimos no banco local o modelo atualizado com **9 tabelas e 48 colunas** após a inclusão de `usuario.apelido`. O [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql) está atualizado para o novo esquema; os nove resultados detalhados apresentados abaixo são históricos, anteriores à migração.

## Resultado da conferência

Na revisão estática de **20/10/2026**, foi feita uma comparação cruzada entre **[01_tabelas.sql](../sql/01_tabelas.sql), este diagrama e o [dicionário de dados](dicionario-de-dados.md)**. As três representações possuem as mesmas **9 tabelas e 47 colunas**, e os **47 campos do dicionário correspondem em nome, tipo e nulidade aos campos do SQL**. Conferidos também as **9 FKs, 9 PKs, 7 UNIQUE, 10 CHECKs**, as cardinalidades e a justificativa da normalização.

**Validação física detalhada que realizamos no DBeaver, em 20/10/2026:** além das contagens de **9 tabelas, 47 colunas, 9 PK, 9 FK, 7 UNIQUE e 10 CHECK**, foram executados os **9 testes somente de leitura de [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql)** contra o banco `koda`. Os testes 1–3 e 5–8 retornaram **zero divergências**; o teste 4 retornou **OK** para os quatro tipos de restrição; o teste 9 listou **10 CHECKs**, comparados ao SQL de criação sem diferenças identificadas.

**Nota:** as contagens de **47 colunas** registradas acima são resultados históricos de 20/10/2026, antes da inclusão de `apelido`. O esquema vigente após a migração tem **48 colunas, conferidas no PostgreSQL local**. Os resultados anteriores de 47 colunas não comprovam por si só essa alteração; a contagem atual foi confirmada em uma conferência posterior da equipe.

**Conclusão da conferência:** o diagrama, o dicionário, o script SQL e as propriedades físicas verificadas coincidem no cenário testado. As consultas não alteraram os dados. A justificativa de normalização está documentada acima e continua sujeita à apreciação acadêmica do professor. Realizamos a execução no PostgreSQL local; a revisão documental não corresponde a uma nova execução dos testes do banco. Ver [registro detalhado dos nove testes](plano-testes.md#complemento-de-validação-física-do-modelo--20102026).

**Outras referências:** [Dicionário de dados](dicionario-de-dados.md) · [Índices](../sql/02_indices.sql) · [Procedures](../sql/06_procedures.sql) · [Triggers](../sql/05_triggers.sql) · [Plano de testes](plano-testes.md).

