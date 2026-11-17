# Programação II — revisão dos critérios 4 e 6 (backend KODA)

**Escopo:** backend Java/Spring Boot do repositório KODA, sem avaliar o frontend nesta etapa. Revisão estática do código publicado na branch `main` em 27/10/2026. **A nota e a aceitação final pertencem à professora.**

## Critério 4 — Clareza, legibilidade, organização e convenções Java

**Resultado da revisão estática:** organização adequada para apresentação, com melhorias não bloqueantes recomendadas.

- **Separação de responsabilidades por pacotes:** `model` representa entidades; `repository` concentra consultas e persistência SQL/JDBC; `service` reúne validações e regras de negócio; `controller` disponibiliza endpoints REST; `config` reúne segurança e configuração JWT.
- **Encapsulamento e nomes:** entidades como `Usuario`, `Jogo`, `Pedido`, `Pagamento` e `ItemPedido` utilizam atributos privados e métodos de acesso; classes e métodos têm nomes que indicam responsabilidades, como `criarPedido`, `realizarPagamento`, `listarPorUsuario` e `gerarToken`.
- **Injeção de dependências:** controllers, services e repositories recebem colaboradores pelos construtores, em vez de instanciá-los dentro dos métodos de negócio.
- **Regras e persistência:** métodos em `PedidoService` e `PagamentoService` usam `@Transactional`; acesso aos dados utiliza `JdbcTemplate` e SQL parametrizado.
- **Documentação:** JavaDoc gerado em [`backend/docs/javadoc/index.html`](../backend/docs/javadoc/index.html), com comentários de classes, construtores e operações. A geração inicial registrada no Eclipse e os três testes de `UsuarioPooTest` foram concluídos. Posteriormente, o JavaDoc foi regenerado e publicado em 11/11/2026 com `BUILD SUCCESS` e **100 avisos** de documentação; a suíte Maven foi reexecutada em **16/11/2026, com 24 testes aprovados, sem falhas ou erros**. O JavaDoc atualizado também retornou **`BUILD SUCCESS` no Eclipse às 12h26 de 16/11**, e os novos arquivos HTML foram publicados no GitHub em 16/11/2026, no commit `f851e97`. Os resultados e avisos de 11/11 permanecem históricos.

**Arquivos de referência:** [model](../backend/src/main/java/br/edu/unoesc/koda/model/), [repository](../backend/src/main/java/br/edu/unoesc/koda/repository/), [service](../backend/src/main/java/br/edu/unoesc/koda/service/), [controller](../backend/src/main/java/br/edu/unoesc/koda/controller/) e [config](../backend/src/main/java/br/edu/unoesc/koda/config/).

### Melhorias de manutenção possíveis, sem necessidade de modificar a lógica para esta entrega

1. Concentrar respostas de erro HTTP repetidas em um `@RestControllerAdvice`, futuramente.
2. Avaliar a divisão de controllers mais extensos (como `UsuarioController`) caso o projeto cresça.
3. Padronizar a acentuação e a apresentação textual dos comentários JavaDoc numa revisão editorial posterior.

Essas observações são de **manutenibilidade**, não falhas de compilação identificadas nesta análise. Nesta revisão documental, não realizamos uma análise automatizada de estilo nem uma nova compilação limpa do Maven.

## Critério 6 — Outros recursos/funcionalidades ao sistema

**Funcionalidades extras implementadas e presentes no código:**

| Recurso | Implementação | Como demonstrar |
|---|---|---|
| Autenticação com JWT (HS256) | [`JwtConfig`](../backend/src/main/java/br/edu/unoesc/koda/config/JwtConfig.java), [`JwtService`](../backend/src/main/java/br/edu/unoesc/koda/service/JwtService.java), [`UsuarioController`](../backend/src/main/java/br/edu/unoesc/koda/controller/UsuarioController.java) | `POST /api/usuarios/login` obtém token; `GET /api/usuarios/me` exige token válido |
| Perfis e controle de acesso | [`SecurityConfig`](../backend/src/main/java/br/edu/unoesc/koda/config/SecurityConfig.java), [`AdminController`](../backend/src/main/java/br/edu/unoesc/koda/controller/AdminController.java) | Comparar comportamento de CLIENTE e ADMIN e respostas HTTP 401/403 |
| Senhas com BCrypt | [`UsuarioService`](../backend/src/main/java/br/edu/unoesc/koda/service/UsuarioService.java) | Cadastro armazena hash; login valida senha com BCrypt, sem devolver hash na resposta |
| Compra e pagamento simulados | [`PedidoService`](../backend/src/main/java/br/edu/unoesc/koda/service/PedidoService.java), [`PagamentoService`](../backend/src/main/java/br/edu/unoesc/koda/service/PagamentoService.java), [`PagamentoController`](../backend/src/main/java/br/edu/unoesc/koda/controller/PagamentoController.java) | Criar pedido, pagar por `POST /api/pedidos/{pedidoId}/pagamento` e verificar impedimento de pagamento duplicado |
| Biblioteca digital vinculada a compras | [`BibliotecaService`](../backend/src/main/java/br/edu/unoesc/koda/service/BibliotecaService.java), [`BibliotecaController`](../backend/src/main/java/br/edu/unoesc/koda/controller/BibliotecaController.java) | Após pagamento aprovado, listar os jogos adquiridos por `GET /api/biblioteca` com perfil CLIENTE |

### Roteiro curto de demonstração

1. Cadastrar ou autenticar um CLIENTE e obter o token JWT.
2. Mostrar que `/api/usuarios/me` identifica o usuário e que uma requisição protegida sem token não é autorizada.
3. Demonstrar diferença de permissão entre CLIENTE e ADMIN, especialmente `/api/admin/status`.
4. Criar um pedido com jogos disponíveis, realizar o pagamento simulado e observar o estado do pedido.
5. Mostrar os jogos adquiridos na biblioteca do cliente, consultando também as tabelas correspondentes no PostgreSQL.
6. Demonstrar que um pagamento duplicado é recusado.

**Estado das evidências (28/10/2026):** ✅ as [10 capturas reais do critério 6](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) foram publicadas e verificadas no GitHub, após ocultação das linhas contendo senhas de teste. As capturas registram HTTP 401/403, acesso ADMIN autorizado, pagamento simulado, recusa de duplicidade, pedido pago, persistência e biblioteca no PostgreSQL. O critério foi marcado como concluído no acompanhamento interno, sujeito à avaliação docente. Nenhum teste ponta a ponta foi executado novamente nesta revisão.

## Limites e próximos passos

- O **frontend esteve intencionalmente fora da revisão estática original (27/10)**. Posteriormente, demonstramos o catálogo React integrado ao backend e ao PostgreSQL e registramos a orientação docente de que **uma interface simples é suficiente**, desde que o backend seja avaliado. RF09 é a verificação de autorização ADMIN. A extensão RF14 começou com cadastro/desativação lógica e foi ampliada em 16/11/2026 com **edição de título, descrição, preço, categoria e imagem**, sem exclusão física. Os testes novos ainda exigem execução local; a revisão estática de 27/10 permanece histórica. RF10 corresponde aos relatórios SQL, sem endpoints de relatórios na API. Consulte [requisitos revisados](requisitos.md); isso não invalida as dez evidências do critério 6.
- A revisão do critério 4 é **estática**, baseada nas classes publicadas; organização adequada não equivale a nota garantida.
- O critério 6 tem **implementação verificável no código e dez evidências PNG publicadas**; a apresentação pode utilizar as capturas existentes.
- Em 27/10/2026 registramos **5 testes aprovados**, e em **11/11/2026**, **20 testes aprovados**. A execução mais recente, em **16/11/2026**, terminou com **24 testes, 0 falhas, 0 erros e `BUILD SUCCESS`**. Os resultados foram apresentados pela equipe a partir do Eclipse; não constituem execução independente.
