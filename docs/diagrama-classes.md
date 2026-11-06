# Diagrama de classes — KODA

**Critério 5 de Engenharia de Software I.** Revisado em **28/10/2026** conforme as classes Java existentes na branch `main`. O diagrama anterior apresentava entidades de compra como planejadas; essa informação foi corrigida. A revisão é documental: não altera as classes nem o frontend.

![KODA — Diagrama de Classes Atualizado](imagens/koda-diagrama-de-classes.svg)

**Artefatos:** [SVG atualizado](imagens/koda-diagrama-de-classes.svg) · [fonte PlantUML editável](uml/classes.puml) · [classes de modelo Java](../backend/src/main/java/br/edu/unoesc/koda/model/) · [requisitos](requisitos.md) · [modelo relacional](modelo-relacional.md).

## Classes de modelo realmente implementadas

- **`Usuario`** é abstrata, possui `id`, `nome` e `email`, atributos encapsulados e método abstrato `getPerfil()`.
- **`Cliente`** e **`Administrador`** estendem `Usuario` e sobrescrevem `getPerfil()`; demonstram herança e polimorfismo.
- **`Jogo`** representa um título do catálogo e seu preço, descrição, imagem e categorias.
- **`Pedido`** possui `id`, `usuarioId`, `status` e `valorTotal`.
- **`ItemPedido`** possui `id`, `pedidoId`, `jogoId` e `precoUnitario`.
- **`Pagamento`** possui `id`, `pedidoId`, `formaPagamento`, `valor` e `status`.

**Importante:** `Pedido`, `ItemPedido` e `Pagamento` já possuem classes Java reais, portanto **não** devem aparecer como `<<planejado>>`.

## Serviços e persistência

- **`PedidoService`** utiliza `PedidoRepository`, com criação e listagem de pedidos.
- **`PagamentoService`** utiliza `PagamentoRepository` e `PedidoRepository`, inclusive na validação do pagamento simulado.
- **`BibliotecaService`** utiliza `BibliotecaRepository`, que consulta jogos associados ao usuário por meio do PostgreSQL.

**Não existe classe `model/Biblioteca.java` no backend atual.** A biblioteca é modelada por tabela no PostgreSQL e acessada por classes de serviço/repositório. Portanto, ela não aparece como classe de modelo no diagrama revisado.

As ligações entre cliente, pedidos, itens, jogos e pagamentos são **conceituais, via campos identificadores e relações do banco de dados**; não significam que os atributos Java armazenem referências diretas a objetos dessas outras classes.

## Revisão e limites

As classes, atributos e dependências principais foram comparados com os arquivos Java publicados no GitHub. O diagrama foi atualizado tanto em SVG quanto em PlantUML. O material do critério 5 permanece produzido e agora está alinhado às entidades efetivamente implementadas. A aceitação acadêmica final e eventual revisão de aderência à integração frontend continuam sendo assuntos de avaliação docente.

**Controle de progresso:** consultar exclusivamente a [matriz de avaliação](matriz-avaliacao.md). Este arquivo descreve o artefato, não mantém um segundo checklist.

**Escopo de API conferido em 05/11/2026:** o diagrama representa as classes e dependências Java realmente existentes; isso não implica CRUD de jogos por ADMIN (RF09), endpoint de relatórios (RF10) ou telas React de compra/biblioteca. Esses limites estão em [requisitos.md](requisitos.md). A revisão documental não altera a modelagem de classes já conferida.
