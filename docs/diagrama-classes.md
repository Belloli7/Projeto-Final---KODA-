# Diagrama de classes — KODA

**Critério 5 de Engenharia de Software I.** O diagrama apresenta as classes Java e os principais controllers, services e repositories implementados para jogos, pedidos, cancelamento, pagamento simulado e biblioteca. O desenho documenta a arquitetura sem alterar o código.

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

O SVG e o PlantUML representam as operações de gestão ADMIN por `AdminJogoController`, `JogoService` e `JogoRepository`, além de cancelamento de pedidos por `PedidoController`, `PedidoService` e `PedidoRepository`. Os métodos de edição de jogos também estão representados. O diagrama **não lista todas as classes, atributos ou métodos** e omite auxiliares como `UsuarioController`; algumas assinaturas são abreviadas. Nome e nickname persistem em `usuario` e não exigem nova entidade Java. A avaliação final cabe ao professor.

**Controle de progresso:** consultar exclusivamente a [matriz de avaliação](matriz-avaliacao.md). Este arquivo descreve o artefato, não mantém um segundo checklist.

**Integração com a interface:** o React inclui cadastro/login, carrinho, pedidos, boleto e PIX demonstrativos, cancelamento de pedidos abertos, biblioteca, histórico, **Meu perfil** e gestão ADMIN. Essas telas utilizam controllers e serviços Java, mas não representam classes de modelo do backend. Nome e apelido são atualizados por `UsuarioController` → `UsuarioService` → `UsuarioRepository` no PostgreSQL. Boleto e PIX são recursos visuais demonstrativos, sem gateway bancário. RF09 representa a autorização ADMIN; RF14, a gestão de jogos; RF13, o cancelamento de pedidos. RF10 corresponde a relatórios SQL, sem endpoint web. Consulte os [requisitos](requisitos.md).
