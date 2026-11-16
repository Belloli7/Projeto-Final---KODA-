# Diagrama de classes — KODA

**Critério 5 de Engenharia de Software I.** Atualizado em **16/11/2026** conforme as classes Java existentes na branch `main` e o SVG atualizado que publicamos. O diagrama representa os modelos de domínio e os principais controllers, services e repositories usados no cadastro/edição/desativação de jogos, pedidos, cancelamento, pagamento simulado e biblioteca. A atualização é documental: não altera o código Java ou React.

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

- **`PedidoController` → `PedidoService` → `PedidoRepository`** implementam criação, listagem e cancelamento de pedidos próprios ainda `ABERTO`.
- **`PagamentoService`** utiliza `PagamentoRepository` e `PedidoRepository`, inclusive na validação do pagamento simulado.
- **`BibliotecaService`** utiliza `BibliotecaRepository`, que consulta jogos associados ao usuário por meio do PostgreSQL.
- **`AdminJogoController` → `JogoService` → `JogoRepository`** implementam consulta de categorias, cadastro, **edição de título, descrição, preço, imagem e categoria**, e desativação lógica dos jogos do catálogo. A edição é transacional no `JogoService` e atualiza `jogo` e `jogo_categoria` sem modificar pedidos. O controle de acesso ADMIN é aplicado no Spring Security, não por uma relação direta entre a classe `Administrador` e o controller.

**Não existe classe `model/Biblioteca.java` no backend atual.** A biblioteca é modelada por tabela no PostgreSQL e acessada por classes de serviço/repositório. Portanto, ela não aparece como classe de modelo no diagrama revisado.

As ligações entre cliente, pedidos, itens, jogos e pagamentos são **conceituais, via campos identificadores e relações do banco de dados**; não significam que os atributos Java armazenem referências diretas a objetos dessas outras classes.

## Revisão e limites

O SVG e o PlantUML foram inicialmente conferidos em 10/11/2026, quando incluímos `AdminJogoController`, `JogoService`, `JogoRepository` e as operações de cancelamento em `PedidoController`, `PedidoService` e `PedidoRepository`. Em 16/11/2026, atualizamos os diagramas novamente para incorporar os métodos de **edição de jogos** nas classes administrativas existentes. O diagrama **não pretende listar todas as classes, atributos ou métodos**; omite controllers auxiliares como `UsuarioController` e conserva assinaturas abreviadas com `...` em algumas operações. A edição de nome/nickname persiste em `usuario` no PostgreSQL e não cria nova entidade Java de domínio. A avaliação final do artefato cabe ao professor.

**Controle de progresso:** consultar exclusivamente a [matriz de avaliação](matriz-avaliacao.md). Este arquivo descreve o artefato, não mantém um segundo checklist.

**Integração com a versão atual (16/11/2026):** o React já possui telas de cadastro/login, carrinho/pedidos, boleto e PIX demonstrativos, cancelamento de pedidos abertos, biblioteca, histórico, **Meu perfil** e gestão de jogos ADMIN. Essas telas consomem as classes e serviços Java reais, mas não são classes de modelo e, por isso, **não entram neste diagrama do backend**. A edição do nome e do nickname é feita por `UsuarioController` → `UsuarioService` → `UsuarioRepository`, persistindo `usuario.nome` e `usuario.apelido` no PostgreSQL; o atributo opcional de banco `apelido` **não foi acrescentado artificialmente ao modelo Java abstrato `Usuario`**. Boleto e PIX são opções demonstrativas feitas apenas no React; o PIX exibe QR Code decorativo não escaneável, e seus botões chamam o pagamento simulado já existente; **não existe classe de boleto bancário ou gateway de pagamento real**. RF09 mantém a verificação de autorização ADMIN, enquanto RF14 implementa cadastro, edição e desativação lógica de jogos no `AdminJogoController` → `JogoService` → `JogoRepository`; RF13 adiciona cancelamento de pedido pelo `PedidoController` → `PedidoService` → `PedidoRepository`. Essas operações agora estão representadas nos controllers, services e repositories principais do diagrama. RF10 permanece SQL gerencial, sem endpoint web de relatórios. O desenho não abrange todas as classes auxiliares ou telas. [Requisitos](requisitos.md).
