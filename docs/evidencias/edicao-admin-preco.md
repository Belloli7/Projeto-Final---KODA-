# Evidência da edição de preço pelo ADMIN — KODA

**Data da execução:** 20/11/2026  
**Ambiente:** aplicação local (localhost:8080) e banco PostgreSQL koda  
**Registro:** teste positivo de edição do preço de um jogo com histórico de pedidos.

## Objetivo

Comprovar que a operação administrativa atualiza o preço corrente do catálogo sem reescrever os preços históricos já registrados em item_pedido.

## Registro inicial

Jogo selecionado: **Noite no Farol** (jogo.id = 4), categoria **Terror** (categoria.id = 5).

Antes da edição:

- jogo.preco = 39.90;
- item de pedido 8: preco_unitario = 39.90;
- item de pedido 26: preco_unitario = 39.90;
- item de pedido 62: preco_unitario = 39.90.

O jogo tinha três itens em pedidos. A operação foi escolhida justamente para verificar a preservação dos valores históricos.

## Evidência HTTP

Pelo painel ADMIN, foi enviada a seguinte operação:

- **Método:** PUT;
- **Endpoint:** http://localhost:8080/api/admin/jogos/4;
- **Status HTTP:** 200 OK;
- **Preço enviado no payload:** 40.9 (R$ 40,90);
- **Jogo:** Noite no Farol;
- **Categoria enviada:** categoriaId = 5 (Terror).

A resposta da API retornou o jogo de ID 4, título Noite no Farol, preço 40.90 e categoria Terror.

As capturas de Headers, Payload e Response foram apresentadas durante a validação em 20/11/2026. Elas ainda não estão anexadas como arquivos versionados neste repositório.

## Evidência SQL após a edição

A consulta de conferência retornou:

| Jogo | Preço atual em jogo | Item de pedido | Preço histórico em item_pedido |
|---|---:|---:|---:|
| Noite no Farol (4) | R$ 40,90 | 8 | R$ 39,90 |
| Noite no Farol (4) | R$ 40,90 | 26 | R$ 39,90 |
| Noite no Farol (4) | R$ 40,90 | 62 | R$ 39,90 |

Isso confirma que o preço do catálogo foi atualizado no PostgreSQL e que os três preços históricos permaneceram inalterados.

## Restauração do dado de teste

Após a conferência, o preço original foi restaurado pelo painel ADMIN para **R$ 39,90**.

A consulta SQL final, executada às **18:53:14 (-03:00)**, retornou:

| Jogo | Preço atual em jogo | Item de pedido | Preço histórico em item_pedido |
|---|---:|---:|---:|
| Noite no Farol (4) | R$ 39,90 | 8 | R$ 39,90 |
| Noite no Farol (4) | R$ 39,90 | 26 | R$ 39,90 |
| Noite no Farol (4) | R$ 39,90 | 62 | R$ 39,90 |

Portanto, o dado de catálogo foi devolvido ao valor original e os registros históricos permaneceram preservados.

A captura da consulta final foi apresentada durante a validação. A chamada HTTP específica da restauração não teve captura própria preservada.

## Consulta utilizada para conferir a persistência

~~~sql
SELECT
    j.id,
    j.titulo,
    j.preco AS preco_atual,
    ip.id AS item_pedido_id,
    ip.preco_unitario AS preco_historico
FROM jogo j
LEFT JOIN item_pedido ip ON ip.jogo_id = j.id
WHERE j.id = 4
ORDER BY ip.id;
~~~

## Limites do teste

Este registro comprova um cenário positivo de edição de preço, resposta HTTP 200, persistência do preço atual no banco e preservação dos três preços históricos. Não comprova todos os campos editáveis, cenários negativos, permissões de todos os perfis ou a cobertura completa do endpoint.

Para anexar as capturas ao repositório, devem ser adicionadas imagens de Headers, Payload, Response, resultado SQL após a alteração e resultado SQL após a restauração.
