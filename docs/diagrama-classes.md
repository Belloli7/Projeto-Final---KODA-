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

As classes, atributos e dependências principais foram comparados com os arquivos Java publicados no GitHub na revisão original de 28/10/2026. O diagrama em SVG e PlantUML continua descrevendo o **modelo de domínio principal** e não foi redesenhado para incluir os novos endpoints; as novas operações estão documentadas nos requisitos, nos casos de uso e no código Java. A edição de perfil adicionou métodos em classes de serviço/repositório, sem criar uma nova entidade de domínio; uma futura revisão que queira apresentar **todas as operações de serviço** poderá ampliar o desenho. A aceitação acadêmica final e eventual revisão de aderência à integração frontend continuam sendo assuntos de avaliação docente.

**Controle de progresso:** consultar exclusivamente a [matriz de avaliação](matriz-avaliacao.md). Este arquivo descreve o artefato, não mantém um segundo checklist.

**Integração com a versão atual (10/11/2026):** o React já possui telas de cadastro/login, carrinho/pedidos, boleto e PIX demonstrativos, cancelamento de pedidos abertos, biblioteca, histórico, **Meu perfil** e gestão de jogos ADMIN. Essas telas consomem as classes e serviços Java reais, mas não são classes de modelo e, por isso, **não entram neste diagrama do backend**. A edição do nome e do nickname é feita por `UsuarioController` → `UsuarioService` → `UsuarioRepository`, persistindo `usuario.nome` e `usuario.apelido` no PostgreSQL; o atributo opcional de banco `apelido` **não foi acrescentado artificialmente ao modelo Java abstrato `Usuario`**. Boleto é apenas uma apresentação React. O QR PIX demonstrativo escaneável é gerado por `PixDemonstrativoController`/`PixDemonstrativoService` no backend com a biblioteca ZXing e confirma o mesmo `PagamentoService`, sem gateway bancário; **não existe classe de boleto bancário ou gateway de pagamento real**. RF09 mantém a verificação de autorização ADMIN, enquanto o novo RF14 implementa cadastro/desativação lógica de jogos no `AdminJogoController` → `JogoService` → `JogoRepository`; RF13 adiciona cancelamento de pedido pelo `PedidoController` → `PedidoService` → `PedidoRepository`. O desenho mostra apenas as entidades principais, sem todas essas operações. RF10 permanece SQL gerencial, sem endpoint web de relatórios. O desenho mostra as entidades principais do backend, não todas as classes auxiliares nem todas as telas. [Requisitos](requisitos.md).
