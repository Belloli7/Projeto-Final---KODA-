# Programação II — Critério 6: evidências das funcionalidades extras do KODA

**Projeto:** KODA — trabalho final integrado (Programação II, Engenharia de Software I e Banco de Dados II).  
**Escopo:** backend Java/Spring Boot. Não depende de telas do frontend.  
**Data dos testes manuais registrados pela equipe:** 27/10/2026.  
**Situação deste registro:** resultados e capturas antigas **identificados**; os arquivos PNG **ainda não foram anexados a este diretório**, pois o acesso aos arquivos históricos nesta etapa não disponibilizou os bytes originais para envio ao GitHub.

> Este documento registra testes locais já realizados e verificados pela equipe durante a conversa de acompanhamento. Não indica que um novo teste ponta a ponta tenha sido executado na criação desta documentação. Os códigos de status e os resultados abaixo devem ser reapresentados no ambiente da entrega, se necessário.

## 1. Funcionalidades demonstradas

| Funcionalidade extra | Cenário testado | Resultado registrado | Implementação no backend |
|---|---|---|---|
| Autenticação JWT | `POST /api/usuarios/login`, seguido de `GET /api/usuarios/me` com JWT do cliente | Login fornece token; consulta autenticada identifica o cliente | `config/JwtConfig.java`, `service/JwtService.java`, `controller/UsuarioController.java` |
| Proteção por autenticação | `GET /api/usuarios/me` **sem** token | HTTP **401 Unauthorized** | `config/SecurityConfig.java` |
| Autorização por perfil CLIENTE/ADMIN | CLIENTE chama `GET /api/admin/status` | HTTP **403 Forbidden** | `config/SecurityConfig.java`, `controller/AdminController.java` |
| Autorização por perfil CLIENTE/ADMIN | ADMIN chama `GET /api/admin/status` | HTTP **200**, mensagem de acesso administrativo autorizado | `config/SecurityConfig.java`, `controller/AdminController.java` |
| Pagamento simulado | CLIENTE chama `POST /api/pedidos/4/pagamento` | Pagamento ID 4 **APROVADO**; pedido 4 **PAGO**, valor **R$ 129,80** | `service/PagamentoService.java`, `controller/PagamentoController.java` |
| Persistência e auditoria da compra | Consulta SQL ao pedido 4 e pagamento 4 | Registro de pagamento persistido; auditoria registra INSERT de PENDENTE e UPDATE para APROVADO | `repository/PagamentoRepository.java`, scripts SQL de triggers |
| Biblioteca digital | `GET /api/biblioteca` com perfil CLIENTE, após compra | Biblioteca do cliente ID 2 contém **Nebula Drift** e **Pixel Valley** | `controller/BibliotecaController.java`, `service/BibliotecaService.java`, `repository/BibliotecaRepository.java` |
| Proteção da biblioteca | Consulta sem token / com perfil ADMIN | Respectivamente HTTP **401** / **403**, conforme testes manuais relatados | `config/SecurityConfig.java`, `controller/BibliotecaController.java` |
| Regra de negócio do pagamento | Repetir `POST /api/pedidos/4/pagamento` depois da aprovação | HTTP **400 Bad Request**; pagamento duplicado recusado | `service/PagamentoService.java` |

## 2. Capturas antigas localizadas no histórico da conversa

A tabela identifica os **nomes originais** e o que está visível nos prints. A coluna de tratamento indica quais imagens contêm comandos com senhas de contas de teste e **não devem ser publicadas integralmente**. A identificação desses arquivos não significa que já estejam anexados ao repositório.

| Captura original | Conteúdo observado | Tratamento antes de anexar |
|---|---|---|
| `image(20261027-192004).png` | `/api/usuarios/me` sem token, HTTP 401 no navegador | Pode ser anexada |
| `image(20261027-193554).png` | CLIENTE em `/api/admin/status`: HTTP 403 | **Ocultar senha de teste exibida no comando** |
| `image(20261027-194625).png` | ADMIN em `/api/admin/status`: acesso autorizado | **Ocultar senha de teste exibida no comando** |
| `image(20261027-202647).png` | `POST /api/pedidos/4/pagamento`: resposta APROVADO | **Ocultar senha de teste exibida no comando** |
| `image(20261027-202727).png` | PostgreSQL: pedido 4 PAGO, R$ 129,80 | Pode ser anexada |
| `image(20261027-202814).png` | PostgreSQL: biblioteca do cliente 2 com Nebula Drift e Pixel Valley | Pode ser anexada |
| `image(20261027-202856).png` | PostgreSQL: auditoria do pagamento 4, INSERT e UPDATE | Pode ser anexada |
| `image(20261027-202955).png` | Nova tentativa de pagar o pedido 4: HTTP 400 | **Ocultar senha de teste exibida no comando** |
| `image(20261027-222614).png` | `GET /api/pedidos` sem token: HTTP 401 | Pode ser anexada como evidência adicional de proteção |

**Outros resultados registrados na conversa, sem arquivo específico identificado nesta seleção:** login JWT do cliente com acesso autenticado a `/api/usuarios/me`; `GET /api/biblioteca` respondendo com dois jogos; HTTP 401 sem token e HTTP 403 para ADMIN nesse endpoint. As capturas correspondentes deverão ser conferidas antes de publicar, sem supor que um print de SQL comprova por si só o retorno do endpoint REST.

## 3. Organização sugerida para publicação dos PNGs sanitizados

Quando os arquivos originais estiverem disponíveis, anexá-los aqui com nomes descritivos, preservando apenas as partes relevantes da saída:

- `PII06-01-jwt-sem-token-401.png`
- `PII06-02-cliente-admin-403.png`
- `PII06-03-admin-acesso-autorizado.png`
- `PII06-04-pagamento-aprovado.png`
- `PII06-05-pedido-pago-postgresql.png`
- `PII06-06-biblioteca-digital-postgresql.png`
- `PII06-07-auditoria-pagamento.png`
- `PII06-08-pagamento-duplicado-400.png`

**Cuidados obrigatórios:** não publicar tokens JWT, senhas (mesmo de teste), valores de `JWT_SECRET`, credenciais de banco ou dados pessoais reais. Nenhum print deverá ser recriado artificialmente como se fosse evidência de uma execução.

## 4. Referências de implementação

- [Revisão dos critérios 4 e 6](../../programacao-ii-criterios-4-e-6.md)
- [Pacote config](../../../backend/src/main/java/br/edu/unoesc/koda/config/)
- [Controllers](../../../backend/src/main/java/br/edu/unoesc/koda/controller/)
- [Services](../../../backend/src/main/java/br/edu/unoesc/koda/service/)
- [Repositories](../../../backend/src/main/java/br/edu/unoesc/koda/repository/)

**Estado da entrega de evidências:** catálogo e roteiro documentados; **prints PNG ainda pendentes de anexação no GitHub**.
