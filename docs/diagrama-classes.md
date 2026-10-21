# Diagrama de classes — KODA

**Critério 5 de Engenharia de Software I.** O diagrama apresenta as classes Java efetivamente existentes no repositório e separa, em outro pacote, entidades de compra **planejadas para futura implementação em Java**.

![KODA — Diagrama de Classes](imagens/koda-diagrama-de-classes.svg)

**Arquivos:** [SVG exportado pela equipe](imagens/koda-diagrama-de-classes.svg) · [PlantUML editável](uml/classes.puml) · [requisitos funcionais](requisitos.md) · [modelo relacional PostgreSQL](modelo-relacional.md).

## Modelo Java implementado

- **`Usuario`**: classe abstrata, com atributos privados `id`, `nome` e `email`; getters, setters e método abstrato `getPerfil()`.
- **`Cliente`** e **`Administrador`**: especializam `Usuario` e sobrescrevem `getPerfil()`, exemplificando herança e polimorfismo.
- **`Jogo`**: representa a entidade de consulta do catálogo, com identificador, título, descrição, preço, imagem e categorias.
- **`JogoController`**, **`JogoService`** e **`JogoRepository`**: camadas existentes de entrada HTTP, lógica de catálogo e consultas JDBC ao PostgreSQL, respectivamente. As dependências seguem `Controller → Service → Repository → Jogo`.

Essas classes e os métodos exibidos foram conferidos com os arquivos em `backend/src/main/java/br/edu/unoesc/koda/` antes da elaboração do diagrama.

## Domínio de compra planejado

- **`Pedido`**, **`ItemPedido`**, **`Pagamento`** e **`Biblioteca`** estão identificadas pelo estereótipo `<<planejado>>`.
- Os atributos mostrados nessas classes são **propostas de modelagem**, coerentes com as tabelas do PostgreSQL, e **não significam classes Java já criadas**.
- As associações e multiplicidades representam o modelo conceitual: um cliente pode ter vários pedidos, um pedido contém itens e pode ter pagamento, e a biblioteca associa cliente e jogos adquiridos.

## Notação UML e observações

O símbolo `-` representa visibilidade privada e `+` pública; a seta de generalização indica herança; dependências e associações mostram os vínculos entre classes. O diagrama reúne **o código implementado e a intenção de projeto**, distinguindo claramente essas duas condições.

**Situação do critério:** diagrama produzido no PlantUML Online, conferido visualmente pela equipe, exportado em SVG e sincronizado com o código PlantUML editável. A integração de compra no backend continua pendente; a avaliação acadêmica final cabe ao professor.
