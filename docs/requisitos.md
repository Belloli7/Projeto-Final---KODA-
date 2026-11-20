# Requisitos do Sistema — KODA

## 1. Descrição do sistema

O KODA é uma plataforma acadêmica para catálogo e compra simulada de jogos digitais. A interface React oferece catálogo, pesquisa, filtros, detalhes, cadastro/login, carrinho, pedidos, boleto e PIX demonstrativos, pagamento simulado, cancelamento de pedidos abertos, histórico, biblioteca, edição de nome/nickname e gestão de jogos por ADMIN. As telas utilizam a API Java/Spring Boot; o PostgreSQL persiste os dados e executa relatórios, regras e rotinas de integridade. Resultados e limites das verificações estão documentados no [plano de testes](plano-testes.md).

### Atores

- Visitante: consulta os jogos disponíveis e cadastra sua conta.
- Cliente: realiza login, cria e cancela pedidos abertos, simula pagamentos por boleto ou PIX visual e consulta seus pedidos e jogos adquiridos.
- Administrador: autentica-se com perfil ADMIN, verifica a autorização e cadastra, consulta, edita e desativa jogos do catálogo.
- Auditor técnico: consulta os registros de auditoria e os relatórios autorizados no PostgreSQL.
- Operador técnico: executa a configuração de acesso, backup e restauração da base de dados.

## 2. Requisitos funcionais

| Código | Requisito funcional | Descrição |
|:---:|---|---|
| RF01 | Cadastrar cliente | O sistema deve permitir o cadastro de clientes com nome, e-mail e senha, validando os dados e armazenando a senha protegida por BCrypt. |
| RF02 | Autenticar usuário | O sistema deve autenticar usuários por e-mail e senha, gerar token JWT e aplicar permissões de acordo com os perfis CLIENTE e ADMIN. |
| RF03 | Consultar catálogo de jogos | O sistema deve listar jogos ativos cadastrados no banco de dados e permitir pesquisa por texto e filtragem por categoria no catálogo React. |
| RF04 | Consultar dados de um jogo | O sistema deve disponibilizar a consulta de um jogo ativo pelo identificador, retornando título, descrição, preço, imagem e categorias. |
| RF05 | Registrar pedidos | O sistema deve permitir que o cliente autenticado crie pedidos com um ou mais jogos ativos, registrando os itens e calculando o valor total. |
| RF06 | Realizar pagamento simulado | O sistema deve validar o pedido e executar a confirmação de pagamento simulado, atualizando o estado do pagamento e do pedido. O React disponibiliza boleto ou PIX demonstrativos, ambos sem cobrança e com confirmação manual pela mesma API genérica. |
| RF07 | Consultar biblioteca digital | O sistema deve registrar os jogos de pedidos pagos na biblioteca do cliente e permitir a consulta dos títulos adquiridos. |
| RF08 | Consultar histórico de pedidos | O sistema deve disponibilizar ao cliente autenticado a lista de seus pedidos, contendo identificador, valor total e situação. |
| RF09 | Verificar acesso administrativo | O sistema deve disponibilizar uma rota de verificação de acesso exclusiva para usuários autenticados com perfil ADMIN. |
| RF10 | Consultar relatórios gerenciais | O banco de dados deve disponibilizar relatórios de vendas, faturamento e jogos mais vendidos por meio de consultas SQL com JOINs e VIEWs. |
| RF11 | Registrar auditoria de pagamentos | O banco de dados deve registrar eventos de inserção e alteração de status de pagamentos, incluindo operação, estados e usuário do banco. |
| RF12 | Realizar backup e restauração | O sistema deve contar com procedimentos documentados para gerar backup do PostgreSQL e restaurar os dados em uma base de teste. |
| RF13 | Cancelar pedido aberto | Um CLIENTE autenticado pode cancelar apenas um pedido próprio ABERTO usando a procedure de cancelamento; pagamentos já aprovados não são estornados. |
| RF14 | Gerenciar jogos do catálogo | Um ADMIN autenticado pode cadastrar, editar título, descrição, preço, imagem e categoria existente e desativar jogos do catálogo sem apagar compras anteriores. A edição preserva os valores históricos dos pedidos. |

## 3. Requisitos não funcionais

| Código | Categoria | Requisito não funcional |
|:---:|---|---|
| RNF01 | Programação orientada a objetos | Utilizar Java 17 ou superior, aplicando encapsulamento, herança e polimorfismo. |
| RNF02 | Organização do código | Organizar o backend em camadas e documentar as classes Java com JavaDoc. |
| RNF03 | Banco de dados | Utilizar PostgreSQL com modelo relacional normalizado, chaves primárias e estrangeiras, índices, constraints e VIEWs. |
| RNF04 | Integridade dos dados | Utilizar transações, triggers e stored procedures para apoiar as regras de negócio e a consistência dos dados. |
| RNF05 | Autenticação e segurança | Proteger senhas com BCrypt, utilizar JWT nas rotas autenticadas e manter credenciais fora do repositório. |
| RNF06 | Controle de acesso | Aplicar autorização por perfis na API e privilégios por usuários e grupos no PostgreSQL. |
| RNF07 | Interface | Disponibilizar catálogo em React com pesquisa, filtros por categoria, capas dos jogos e mensagens de carregamento e erro. |
| RNF08 | Recuperação de dados | Disponibilizar procedimentos de backup e restore do PostgreSQL, com restauração em ambiente de teste. |
| RNF09 | Versionamento | Manter o código-fonte e a documentação versionados no GitHub. |
| RNF10 | Testabilidade | Manter testes de programação orientada a objetos, scripts SQL de verificação e registros de testes da API e do banco. |
| RNF11 | Documentação técnica | Disponibilizar requisitos, casos de uso, diagramas UML, modelo relacional, dicionário de dados, scripts SQL e README. |

## 4. Regras de negócio

| Código | Regra de negócio |
|:---:|---|
| RN01 | Cada usuário deve possuir e-mail único e senha armazenada como hash BCrypt. |
| RN02 | Apenas jogos ativos podem ser apresentados no catálogo e incluídos em pedidos. |
| RN03 | Um pedido deve conter pelo menos um jogo e não pode repetir o mesmo jogo entre seus itens. |
| RN04 | O valor do pedido e do pagamento deve corresponder à soma dos preços registrados nos itens. |
| RN05 | Um pagamento só pode ser aprovado quando estiver PENDENTE e o pedido estiver ABERTO. |
| RN06 | A confirmação do pagamento deve alterar o pedido para PAGO e registrar os jogos na biblioteca do cliente sem duplicidade. |
| RN07 | O cancelamento de um pedido por stored procedure, inclusive pela API do titular, deve ser permitido apenas para pedidos ABERTOS. |
| RN08 | As consultas de pedidos e da biblioteca devem considerar a identidade do cliente autenticado. |
| RN09 | O acesso às rotas administrativas de verificação e gestão do catálogo deve ser autorizado somente para usuários com perfil ADMIN. |
| RN10 | Excluir um jogo do catálogo é uma desativação lógica (`jogo.ativo = FALSE`), preservando itens de pedidos e bibliotecas. |
| RN11 | O PIX é exclusivamente demonstrativo: exibe QR Code ornamental não escaneável, sem chave PIX, código de cobrança, confirmação financeira ou integração bancária. |
| RN12 | O cadastro pela interface cria sempre uma conta CLIENTE. O perfil ADMIN deve ser atribuído por responsável autorizado no PostgreSQL, apenas a uma conta de teste sob seu controle; o usuário deve sair e entrar novamente para receber JWT com o novo perfil. |
| RN13 | O cadastro e a edição de jogos pelo ADMIN exigem preço entre R$ 0,01 e R$ 99.999.999,99, com até duas casas decimais, para impedir pedidos de valor zero que não possam ser pagos pelo fluxo simulado atual. A API valida essa regra independentemente do navegador. |

## 5. Correspondência entre requisitos e frontend

| Requisito | Interface adicionada | Operação de backend |
|---|---|---|
| RF01 | Cadastro de cliente | `POST /api/usuarios` |
| RF02 | Login, sessão em memória e navegação por perfil | `POST /api/usuarios/login` |
| RF03 | Catálogo, busca e filtro de gêneros | `GET /api/jogos` |
| RF04 | Janela de detalhes do jogo | `GET /api/jogos/{id}` |
| RF05 | Carrinho sem repetição e criação de pedido | `POST /api/pedidos` |
| RF06 | Boleto demonstrativo imprimível ou PIX com QR ornamental não escaneável; cada opção confirma o pagamento fictício somente pelo respectivo botão | `POST /api/pedidos/{id}/pagamento` |
| RF07 | Biblioteca do cliente autenticado | `GET /api/biblioteca` |
| RF08 | Histórico de pedidos do cliente autenticado | `GET /api/pedidos` |
| RF09 | Verificação de autorização do administrador | `GET /api/admin/status` |
| RF10 | Sem tela web: relatórios técnicos executados no PostgreSQL | `sql/08_relatorios.sql`, `sql/04_views.sql` |
| RF11 | Sem tela web: trigger registra auditoria automaticamente | `sql/05_triggers.sql` |
| RF12 | Sem tela web: procedimento de backup/restore com ferramentas de administração | `docs/backup-restore.md`, `scripts/` |
| RF13 | Botão Cancelar pedido no histórico de pedidos ABERTOS | `POST /api/pedidos/{id}/cancelar` → `sp_cancelar_pedido` |
| RF14 | Formulário e lista de jogos para ADMIN | `GET /api/admin/categorias`, `POST /api/admin/jogos`, `PUT /api/admin/jogos/{id}`, `DELETE /api/admin/jogos/{id}` |

**Boleto de demonstração:** a interface mostra valor retornado pela API, pedido, pagador, vencimento ilustrativo e referência `KODA-DEMO-...`, com opção de impressão. Não existe linha digitável, código de barras bancário, cobrança financeira ou integração com instituições financeiras. A visualização não altera o status do pedido. Somente ao clicar em “Simular pagamento do boleto” a API de pagamento fictício existente é acionada. O backend registra o pagamento simulado genérico, **não** o meio bancário boleto.

**PIX de demonstração:** o QR Code é apenas um desenho ilustrativo não escaneável, sem leitura pelo celular. O usuário clica em **Simular pagamento PIX**, que aciona a mesma API de pagamento fictício do boleto, e o PostgreSQL registra apenas `SIMULADO`.

**Cancelamento:** o botão aparece apenas nos pedidos `ABERTO`. A API valida que o pedido pertence ao titular JWT, executa `sp_cancelar_pedido` e mantém `PAGO` intocável. Não há estorno bancário.

**Administração:** os formulários de cadastro e edição utilizam categorias já cadastradas, URL HTTPS opcional ou arquivo local existente e preço validado no Java (**mínimo R$ 0,01 e máximo R$ 99.999.999,99, até duas casas decimais**); a exclusão é lógica. O perfil ADMIN é verificado pelo Spring Security. A instalação com papel `koda_api` requer `sql/13_admin_catalogo.sql` para cadastro/desativação e [`sql/16_edicao_jogos.sql`](../sql/16_edicao_jogos.sql) para edição, além das permissões existentes. A edição escolhe uma categoria e substitui os vínculos anteriores; o preço histórico em `item_pedido.preco_unitario` não muda. Para conferir o painel, a conta de teste precisa ter `usuario.perfil = 'ADMIN'` no banco `koda`; o cadastro público gera somente `CLIENTE`. A alteração autorizada de perfil no banco requer novo login para emitir outro JWT; o formulário do site não promove contas.

**Segurança:** o frontend não cria permissões por conta própria; as requisições protegidas usam JWT e as autorizações são aplicadas no Spring Security. O pagamento é exclusivamente simulado, sem dados de cartão. Relatórios gerenciais, auditoria e backup não foram expostos como endpoints públicos.

**Evidências das funcionalidades:** a [galeria da interface](evidencias/koda-interface-2026-11-11/README.md) mostra catálogo, carrinho, pedidos, boleto e PIX demonstrativos, biblioteca e painel ADMIN. Os fluxos de compra e de operações administrativas têm resultados locais documentados no [plano de testes](plano-testes.md); capturas de telas não comprovam, isoladamente, as respostas de todos os endpoints. Cenários negativos e persistência podem exigir logs específicos adicionais.

**Rastreabilidade dos requisitos:** os 14 requisitos funcionais, 11 não funcionais e 13 regras de negócio têm correspondência com React, Java/Spring Boot, PostgreSQL e UML. Os registros de login, compra simulada, biblioteca, autorização e auditoria permanecem no [plano de testes](plano-testes.md) e nos índices de evidências. A documentação não substitui os resultados de execução nem a avaliação docente.

**Fonte dos dados visuais:** título, descrição, preço, categoria e imagem são obtidos do PostgreSQL pela API, inclusive após edições ADMIN. Bancos existentes podem precisar executar [`sql/12_capas_descricoes_jogos.sql`](../sql/12_capas_descricoes_jogos.sql) para disponibilizar capas e descrições.

## 6. Personalização opcional de perfil

Como ampliação do perfil autenticado (RF02), **qualquer conta cadastrada** pode editar o próprio **nome de cadastro** e **apelido (nickname)** na tela **Meu perfil**. Exemplo: nome **João**, apelido **JoaoDev**. A rota protegida `PATCH /api/usuarios/me` recebe `{"nome":"João","apelido":"JoaoDev"}`, identifica o usuário exclusivamente pelo JWT e atualiza apenas seus dados. `GET /api/usuarios/me` retorna nome, e-mail, perfil e apelido, sem senha. São permitidos nomes de 2 a 120 caracteres e apelidos de 3 a 32 caracteres (letras, números, `_`, `-`, `.`); apelido vazio desativa o nickname. O nome e o apelido são persistidos no PostgreSQL, sem modificar e-mail, ID, senha ou permissões. O endpoint mantém compatibilidade com requisições antigas que mandam apenas o apelido.

**Banco existente:** executar [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) no banco `koda` e reiniciar o Spring Boot atualizado. Mesmo se a coluna já tiver sido adicionada manualmente, reexecutar o script garante os privilégios de `UPDATE (nome, apelido)` para `koda_operacao`, quando esse grupo existe. **Não há configuração manual por novo usuário.** Essa extensão não substitui os 12 requisitos funcionais originalmente documentados.

## 7. Pagamento e administração

As extensões RF13 e RF14 complementam os doze requisitos acadêmicos originais, preservando a numeração RF01–RF12. O painel ADMIN oferece **cadastro, consulta, edição e desativação lógica** de jogos, com categorias existentes e sem upload de imagem pelo navegador. `DELETE` apenas define `jogo.ativo = FALSE`; a edição utiliza `PUT /api/admin/jogos/{id}` com JWT ADMIN. A migração `sql/16_edicao_jogos.sql` foi aplicada no banco local e as seis verificações de privilégios registradas retornaram `true`. Em 20/11/2026, a edição do preço de Noite no Farol (ID 4) foi comprovada por `PUT /api/admin/jogos/4`, com resposta HTTP 200 e retorno da API no valor de R$ 40,90. A consulta SQL confirmou a persistência em `jogo.preco` e a preservação dos preços históricos dos itens 8, 26 e 62 em R$ 39,90; depois, o preço do catálogo foi restaurado ao valor original. Os quatro testes JUnit de edição integram a suíte Maven de 24 testes aprovados. O [registro detalhado](evidencias/edicao-admin-preco.md) descreve o cenário e seus limites.

O PIX exibe um QR Code decorativo não escaneável e a simulação é realizada por botão, sem operação bancária. O cancelamento utiliza a procedure SQL já documentada e também está acessível pelo endpoint autenticado do cliente. Os scripts [`sql/13_admin_catalogo.sql`](../sql/13_admin_catalogo.sql) e [`sql/16_edicao_jogos.sql`](../sql/16_edicao_jogos.sql) concedem as permissões necessárias para cadastrar, editar e desativar jogos e substituir vínculos de categoria, sem UPDATE direto de status de pedidos ou pagamentos. Os testes locais documentados abrangem o PIX demonstrativo, o cancelamento e as operações de criação e desativação de jogos pelo ADMIN. A [galeria da interface](evidencias/koda-interface-2026-11-11/README.md) e as [evidências de autorização HTTP](evidencias/evidencias%20-%20funcionalidades%20extras/README.md) estão publicadas. A edição de preço possui registro específico de HTTP 200 e persistência SQL em [edicao-admin-preco.md](evidencias/edicao-admin-preco.md); as seis capturas HTTP e SQL dessa execução estão anexadas em [evidencias/edicao-admin-preco/](evidencias/edicao-admin-preco/). Cenários negativos adicionais e a preservação de biblioteca após desativação podem ampliar a cobertura, mas não devem ser apresentados como já comprovados.

## 8. Documentação relacionada

- [Backend Java e controladores REST](../backend/src/main/java/br/edu/unoesc/koda/controller/)
- [Interface React](../frontend%20koda/src/App.tsx)
- [Casos de uso](casos-de-uso.md)
- [Diagramas UML](uml/)
- [Modelo relacional](modelo-relacional.md)
- [Dicionário de dados](dicionario-de-dados.md)
- [Scripts SQL](../sql/)
- [Relatórios](relatorios.md)
- [Testes e evidências](plano-testes.md)
