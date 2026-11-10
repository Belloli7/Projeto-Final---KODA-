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

As classes, atributos e dependências principais foram comparados com os arquivos Java publicados no GitHub na revisão original de 28/10/2026. O diagrama em SVG e PlantUML continua descrevendo o **modelo de domínio principal** e não foi redesenhado nesta atualização textual. A edição de perfil adicionou métodos em classes de serviço/repositório, sem criar uma nova entidade de domínio; uma futura revisão que queira apresentar **todas as operações de serviço** poderá ampliar o desenho. A aceitação acadêmica final e eventual revisão de aderência à integração frontend continuam sendo assuntos de avaliação docente.

**Controle de progresso:** consultar exclusivamente a [matriz de avaliação](matriz-avaliacao.md). Este arquivo descreve o artefato, não mantém um segundo checklist.

**Integração com a versão atual (09/11/2026):** o React já possui telas de cadastro/login, carrinho/pedidos, boleto demonstrativo, biblioteca, histórico e **Meu perfil**. Essas telas consomem as classes e serviços Java reais, mas não são classes de modelo e, por isso, **não entram neste diagrama do backend**. A edição do nome e do nickname é feita por `UsuarioController` → `UsuarioService` → `UsuarioRepository`, persistindo `usuario.nome` e `usuario.apelido` no PostgreSQL; o atributo opcional de banco `apelido` **não foi acrescentado artificialmente ao modelo Java abstrato `Usuario`**. Boleto e QR PIX são representações fictícias feitas apenas na apresentação React e seu botão chama o pagamento simulado já existente; **não existe classe de boleto bancário ou gateway de pagamento real**. RF09 permanece verificação de autorização ADMIN, sem CRUD de jogos; RF10 permanece SQL gerencial, sem endpoint web de relatórios. O desenho mostra as entidades principais do backend, não todas as classes auxiliares nem todas as telas. [Requisitos](requisitos.md).
