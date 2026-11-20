# Programação II — Critério 6: evidências das funcionalidades extras do KODA

**Projeto:** KODA — trabalho final integrado (Programação II, Engenharia de Software I e Banco de Dados II).  
**Escopo:** backend Java/Spring Boot. Não depende de telas do frontend.  

**Situação deste registro:** ✅ **concluído no acompanhamento interno de Programação II**. As 10 capturas PNG selecionadas foram publicadas na branch `main` deste diretório e conferidas com os arquivos preparados anteriormente (conteúdo e hashes Git idênticos). A aprovação final do critério cabe à professora.

> Este índice apresenta resultados de testes locais documentados. A seleção das capturas não representa nova execução ponta a ponta; os cenários podem ser demonstrados novamente no ambiente de entrega, quando necessário.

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
| Proteção da biblioteca | Consulta sem token / com perfil ADMIN | Respectivamente HTTP **401** / **403**, conforme registros disponíveis | `config/SecurityConfig.java`, `controller/BibliotecaController.java` |
| Regra de negócio do pagamento | Repetir `POST /api/pedidos/4/pagamento` depois da aprovação | HTTP **400 Bad Request**; pagamento duplicado recusado | `service/PagamentoService.java` |

## 2. Seleção final das capturas reais

As **10 evidências reais** selecionadas para o critério 6 foram preparadas para publicação com as senhas de teste ocultadas, sem modificar os resultados observados.

**Situação dos arquivos:** ✅ **os 10 PNGs estão publicados neste diretório do GitHub**. Os links abaixo abrem as próprias imagens na branch `main`. O conteúdo de cada arquivo foi conferido com o PNG selecionado originalmente.

| Nome do arquivo selecionado | Evidência comprovada | Captura original |
|---|---|---|
| [`PII06-01-jwt-sem-token-401.png`](./PII06-01-jwt-sem-token-401.png) | `GET /api/usuarios/me` sem token: HTTP **401** | `Captura de origem` |
| [`PII06-02-cliente-admin-403.png`](./PII06-02-cliente-admin-403.png) | CLIENTE tenta `GET /api/admin/status`: HTTP **403** | `Captura de origem` |
| [`PII06-03-admin-acesso-autorizado.png`](./PII06-03-admin-acesso-autorizado.png) | ADMIN autenticado recebe mensagem de acesso administrativo autorizado | `Captura de origem` |
| [`PII06-04-pagamento-aprovado.png`](./PII06-04-pagamento-aprovado.png) | API aprova o pagamento simulado do pedido 4 | `Captura de origem` |
| [`PII06-05-pedido-pago-postgresql.png`](./PII06-05-pedido-pago-postgresql.png) | Consulta SQL mostra pedido 4 `PAGO` e total R$ 129,80 | `Captura de origem` |
| [`PII06-06-biblioteca-digital-postgresql.png`](./PII06-06-biblioteca-digital-postgresql.png) | Consulta SQL mostra Nebula Drift e Pixel Valley na biblioteca do cliente 2 | `Captura de origem` |
| [`PII06-07-auditoria-pagamento.png`](./PII06-07-auditoria-pagamento.png) | Auditoria SQL mostra INSERT PENDENTE e UPDATE APROVADO do pagamento 4 | `Captura de origem` |
| [`PII06-08-pagamento-duplicado-400.png`](./PII06-08-pagamento-duplicado-400.png) | Segunda tentativa de pagar o pedido 4: HTTP **400** | `Captura de origem` |
| [`PII06-09-pedido-sem-token-401.png`](./PII06-09-pedido-sem-token-401.png) | `GET /api/pedidos` sem token: HTTP **401** | `Captura de origem` |
| [`PII06-10-pedido-pago-api.png`](./PII06-10-pedido-pago-api.png) | `GET /api/pedidos` autenticado mostra pedido 4 com status `PAGO` | `Captura de origem` |

**Observações sobre a interpretação:** as capturas SQL demonstram persistência e biblioteca no banco, e não substituem isoladamente uma resposta HTTP de `GET /api/biblioteca`. A autorização JWT é evidenciada pelos resultados HTTP 401/403 e pelo acesso autorizado com o token armazenado em variável no PowerShell; o token em si não foi publicado.

## 3. Publicação verificada e conclusão

- [x] 141 capturas foram reunidas e analisadas; 10 foram selecionadas para Programação II, critério 6.
- [x] Imagens recortadas para não mostrar senhas utilizadas nos comandos de teste; respostas e resultados preservados.
- [x] Dez arquivos PNG enviados para esta pasta na branch `main`.
- [x] Nomes, quantidades, tamanhos e hashes Git conferidos com os dez PNGs preparados.
- [x] Evidências de JWT, autorização CLIENTE/ADMIN, pagamento simulado, recusa de pagamento duplicado e persistência da biblioteca documentadas.

**Critério 6: ✅ concluído no acompanhamento interno.** O material comprobatório está disponível no repositório. As capturas SQL da biblioteca evidenciam seu estado no PostgreSQL, sem serem apresentadas como um print de resposta HTTP de `GET /api/biblioteca`. Não houve nova execução de testes nesta conferência.

## 4. Referências de implementação

- [Revisão dos critérios 4 e 6](../../programacao-ii-criterios-4-e-6.md)
- [Pacote config](../../../backend/src/main/java/br/edu/unoesc/koda/config/)
- [Controllers](../../../backend/src/main/java/br/edu/unoesc/koda/controller/)
- [Services](../../../backend/src/main/java/br/edu/unoesc/koda/service/)
- [Repositories](../../../backend/src/main/java/br/edu/unoesc/koda/repository/)

**Estado da entrega de evidências:** ✅ 10/10 PNGs publicados e conferidos. Critério 6 concluído no acompanhamento técnico/documental interno; sujeito à avaliação da professora.
