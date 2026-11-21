# Programação II — critérios 4 e 6 (backend KODA)

**Escopo:** organização e legibilidade do backend Java/Spring Boot e funcionalidades adicionais relacionadas aos critérios 4 e 6. Os resultados de execução estão registrados no [plano de testes](plano-testes.md); a avaliação final compete à professora.

## Critério 4 — Clareza, legibilidade, organização e convenções Java

**Organização do backend:** o código apresenta separação entre modelos, persistência, regras de negócio, endpoints REST e configuração de segurança.

- **Separação de responsabilidades por pacotes:** `model` representa entidades; `repository` concentra consultas e persistência SQL/JDBC; `service` reúne validações e regras de negócio; `controller` disponibiliza endpoints REST; `config` reúne segurança e configuração JWT.
- **Encapsulamento e nomes:** entidades como `Usuario`, `Jogo`, `Pedido`, `Pagamento` e `ItemPedido` utilizam atributos privados e métodos de acesso; classes e métodos têm nomes que indicam responsabilidades, como `criarPedido`, `realizarPagamento`, `listarPorUsuario` e `gerarToken`.
- **Injeção de dependências:** controllers, services e repositories recebem colaboradores pelos construtores, em vez de instanciá-los dentro dos métodos de negócio.
- **Regras e persistência:** métodos em `PedidoService` e `PagamentoService` usam `@Transactional`; acesso aos dados utiliza `JdbcTemplate` e SQL parametrizado.
- **Documentação:** JavaDoc das classes, construtores e operações em [`backend/docs/javadoc/index.html`](../backend/docs/javadoc/index.html), incluindo a edição ADMIN. A geração publicada retornou `BUILD SUCCESS`; os resultados das suítes Maven, incluindo **24 testes aprovados sem falhas nem erros**, estão no [plano de testes](plano-testes.md).

**Arquivos de referência:** [model](../backend/src/main/java/br/edu/unoesc/koda/model/), [repository](../backend/src/main/java/br/edu/unoesc/koda/repository/), [service](../backend/src/main/java/br/edu/unoesc/koda/service/), [controller](../backend/src/main/java/br/edu/unoesc/koda/controller/) e [config](../backend/src/main/java/br/edu/unoesc/koda/config/).

## Critério 6 — Outros recursos/funcionalidades ao sistema

**Funcionalidades extras implementadas e presentes no código:**

| Recurso | Implementação | Como demonstrar |
|---|---|---|
| Autenticação com JWT (HS256) | [`JwtConfig`](../backend/src/main/java/br/edu/unoesc/koda/config/JwtConfig.java), [`JwtService`](../backend/src/main/java/br/edu/unoesc/koda/service/JwtService.java), [`UsuarioController`](../backend/src/main/java/br/edu/unoesc/koda/controller/UsuarioController.java) | `POST /api/usuarios/login` obtém token; `GET /api/usuarios/me` exige token válido |
| Perfis e controle de acesso | [`SecurityConfig`](../backend/src/main/java/br/edu/unoesc/koda/config/SecurityConfig.java), [`AdminController`](../backend/src/main/java/br/edu/unoesc/koda/controller/AdminController.java) | Comparar comportamento de CLIENTE e ADMIN e respostas HTTP 401/403 |
| Senhas com BCrypt | [`UsuarioService`](../backend/src/main/java/br/edu/unoesc/koda/service/UsuarioService.java) | Cadastro armazena hash; login valida senha com BCrypt, sem devolver hash na resposta |
| Compra e pagamento simulados | [`PedidoService`](../backend/src/main/java/br/edu/unoesc/koda/service/PedidoService.java), [`PagamentoService`](../backend/src/main/java/br/edu/unoesc/koda/service/PagamentoService.java), [`PagamentoController`](../backend/src/main/java/br/edu/unoesc/koda/controller/PagamentoController.java) | Criar pedido, pagar por `POST /api/pedidos/{pedidoId}/pagamento` e verificar impedimento de pagamento duplicado |
| Biblioteca digital vinculada a compras | [`BibliotecaService`](../backend/src/main/java/br/edu/unoesc/koda/service/BibliotecaService.java), [`BibliotecaController`](../backend/src/main/java/br/edu/unoesc/koda/controller/BibliotecaController.java) | Após pagamento aprovado, listar os jogos adquiridos por `GET /api/biblioteca` com perfil CLIENTE |

### Sequência de demonstração para apresentação oral

1. Cadastrar ou autenticar um CLIENTE e obter o token JWT.
2. Mostrar que `/api/usuarios/me` identifica o usuário e que uma requisição protegida sem token não é autorizada.
3. Demonstrar diferença de permissão entre CLIENTE e ADMIN, especialmente `/api/admin/status`.
4. Criar um pedido com jogos disponíveis, realizar o pagamento simulado e observar o estado do pedido.
5. Mostrar os jogos adquiridos na biblioteca do cliente, consultando também as tabelas correspondentes no PostgreSQL.
6. Demonstrar que um pagamento duplicado é recusado.

**Evidências disponíveis:** as [10 capturas do critério 6](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) registram HTTP 401/403, autorização ADMIN, pagamento simulado, recusa de duplicidade, pedido pago, persistência e biblioteca no PostgreSQL. As capturas têm credenciais de teste ocultadas e permanecem sujeitas à avaliação docente; não representam nova execução ponta a ponta.

## Escopo e limites da comprovação

- O critério 4 é demonstrado pela organização e pelo código versionado do backend. O frontend React integra catálogo, contas, pedidos e demais fluxos à API. RF09 verifica autorização ADMIN; RF14 inclui cadastro, edição e desativação lógica de jogos, sem exclusão física. RF10 permanece implementado por relatórios SQL, sem endpoints web. Consulte os [requisitos](requisitos.md).
- A demonstração do critério 4 utiliza o código publicado; a atribuição da nota depende da avaliação docente.
- O critério 6 tem **implementação verificável no código e dez evidências PNG publicadas**; a apresentação pode utilizar as capturas existentes.
- **Execução Maven documentada:** **24 testes, zero falhas, zero erros e `BUILD SUCCESS`**, conforme resultados apresentados a partir do Eclipse e registrados no [plano de testes](plano-testes.md).
