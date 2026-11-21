# Programação II — revisão dos critérios 4 e 6 (backend KODA)

**Escopo:** revisão estática do backend Java/Spring Boot versionado na branch `main`, com foco nos critérios 4 e 6. Esta análise de código não corresponde a uma avaliação docente nem substitui testes de execução.

## Critério 4 — Clareza, legibilidade, organização e convenções Java

**Resultado da revisão estática:** organização adequada para apresentação, com melhorias não bloqueantes recomendadas.

- **Separação de responsabilidades por pacotes:** `model` representa entidades; `repository` concentra consultas e persistência SQL/JDBC; `service` reúne validações e regras de negócio; `controller` disponibiliza endpoints REST; `config` reúne segurança e configuração JWT.
- **Encapsulamento e nomes:** entidades como `Usuario`, `Jogo`, `Pedido`, `Pagamento` e `ItemPedido` utilizam atributos privados e métodos de acesso; classes e métodos têm nomes que indicam responsabilidades, como `criarPedido`, `realizarPagamento`, `listarPorUsuario` e `gerarToken`.
- **Injeção de dependências:** controllers, services e repositories recebem colaboradores pelos construtores, em vez de instanciá-los dentro dos métodos de negócio.
- **Regras e persistência:** métodos em `PedidoService` e `PagamentoService` usam `@Transactional`; acesso aos dados utiliza `JdbcTemplate` e SQL parametrizado.
- **Documentação:** JavaDoc das classes, construtores e operações em [`backend/docs/javadoc/index.html`](../backend/docs/javadoc/index.html), incluindo a edição ADMIN. A geração publicada retornou `BUILD SUCCESS`; os resultados das suítes Maven, incluindo **24 testes aprovados sem falhas nem erros**, estão no [plano de testes](plano-testes.md).

**Arquivos de referência:** [model](../backend/src/main/java/br/edu/unoesc/koda/model/), [repository](../backend/src/main/java/br/edu/unoesc/koda/repository/), [service](../backend/src/main/java/br/edu/unoesc/koda/service/), [controller](../backend/src/main/java/br/edu/unoesc/koda/controller/) e [config](../backend/src/main/java/br/edu/unoesc/koda/config/).

### Melhorias de manutenção possíveis, sem necessidade de modificar a lógica para esta entrega

1. Concentrar respostas de erro HTTP repetidas em um `@RestControllerAdvice`, futuramente.
2. Avaliar a divisão de controllers mais extensos (como `UsuarioController`) caso o projeto cresça.
3. Padronizar a acentuação e a apresentação textual dos comentários JavaDoc numa revisão editorial posterior.

Essas observações tratam de **manutenibilidade**, não de falhas comprovadas de compilação. A revisão estática não substitui uma análise automatizada de estilo nem uma compilação limpa.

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

- A revisão estática do critério 4 concentra-se no backend. O frontend React integra catálogo, contas, pedidos e demais fluxos à API. RF09 verifica autorização ADMIN; RF14 inclui cadastro, edição e desativação lógica de jogos, sem exclusão física. RF10 permanece implementado por relatórios SQL, sem endpoints web. Consulte os [requisitos](requisitos.md).
- A revisão do critério 4 é **estática**, baseada nas classes publicadas; organização adequada não equivale a nota garantida.
- O critério 6 tem **implementação verificável no código e dez evidências PNG publicadas**; a apresentação pode utilizar as capturas existentes.
- **Execução Maven documentada:** **24 testes, zero falhas, zero erros e `BUILD SUCCESS`**, conforme resultados apresentados a partir do Eclipse e registrados no [plano de testes](plano-testes.md). Não se trata de execução independente desta revisão.
