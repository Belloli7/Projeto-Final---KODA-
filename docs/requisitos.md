# Requisitos do Sistema — KODA

## 1. Descrição do sistema

O KODA é uma plataforma acadêmica para catálogo e compra simulada de jogos digitais. A interface React disponibiliza catálogo, pesquisa, filtros, detalhes dos jogos, cadastro e login, carrinho, pedidos, boleto e PIX estritamente demonstrativos, pagamento simulado, cancelamento de pedidos abertos, histórico, biblioteca, edição do próprio nome/nickname e gestão de jogos por ADMIN. Essas telas consomem os endpoints do backend Java; testamos localmente o funcionamento atual do site, inclusive o fluxo de compra. A documentação mantém os testes anteriores e não presume evidências específicas que ainda não foram anexadas. O backend em Java e Spring Boot oferece cadastro de usuários, autenticação, criação de pedidos, pagamento simulado e consulta à biblioteca digital. O PostgreSQL armazena os dados do sistema e executa consultas, relatórios e rotinas de integridade.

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

## 5. Correspondência entre requisitos e frontend (10/11/2026)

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

**Validação histórica (até 11/11/2026):** executamos a interface, conferimos as capas/descrições e testamos o fluxo de compras, pagamento simulado e biblioteca com a API/PostgreSQL locais. Em 10/11/2026, uma captura dos nossos testes mostrou a área ADMIN carregada com seis jogos ativos e a mensagem `Acesso administrativo autorizado.` após o teste de permissão. Os registros visuais mais recentes da interface podem ser consultados em [evidências da interface](evidencias/koda-interface-2026-11-11/README.md); essa captura específica não foi identificada como um arquivo separado. Em testes posteriores, confirmamos o funcionamento local da simulação de PIX, do cancelamento e dos botões ADMIN para adicionar e remover jogos. A [galeria atual](evidencias/koda-interface-2026-11-11/README.md) documenta as telas de PIX e ADMIN, mas não comprova isoladamente as respostas das operações de cadastro/desativação ou a preservação da biblioteca de compradores anteriores. Esses detalhes podem ser reforçados com logs específicos, se necessário. Os registros de teste não substituem logs, capturas atuais ou a avaliação dos professores; se necessário, registrar novas evidências no [plano de testes](plano-testes.md).

**Conferência cruzada de 11/11/2026 (anterior à edição do RF14 de 16/11):** encontramos correspondência dos 14 requisitos funcionais, 11 não funcionais e 13 regras de negócio com seus fluxos documentados em React, Java, PostgreSQL e UML. Confirmamos localmente login ADMIN/CLIENTE, compra `PAGO`, jogos na Biblioteca e auditoria do pagamento 15 por `koda_api`. A tela Meus pedidos exibe valores/status e a Biblioteca exibe jogos adquiridos; o cancelamento só deve funcionar quando o pedido está `ABERTO`. Já realizamos testes de autorização e rejeição registrados no plano de testes e publicamos [oito capturas atualizadas da interface](evidencias/koda-interface-2026-11-11/README.md). Logs específicos de cenários negativos integrados adicionais podem complementar a documentação, se exigidos.

**Fonte dos dados visuais (16/11/2026):** removemos as substituições fixas dos seis jogos iniciais em `frontend koda/src/catalogoVisual.ts`. Agora título, descrição, preço, categoria e imagem vêm do PostgreSQL pela API, inclusive após edição pelo ADMIN. Bancos antigos precisam de `sql/12_capas_descricoes_jogos.sql` para exibir as capas originais.

## 6. Personalização opcional de perfil

Como ampliação do perfil autenticado (RF02), **qualquer conta cadastrada** pode editar o próprio **nome de cadastro** e **apelido (nickname)** na tela **Meu perfil**. Exemplo: nome **João**, apelido **PedrinhoMatadordePorco**. A rota protegida `PATCH /api/usuarios/me` recebe `{"nome":"João","apelido":"PedrinhoMatadordePorco"}`, identifica o usuário exclusivamente pelo JWT e atualiza apenas seus dados. `GET /api/usuarios/me` retorna nome, e-mail, perfil e apelido, sem senha. São permitidos nomes de 2 a 120 caracteres e apelidos de 3 a 32 caracteres (letras, números, `_`, `-`, `.`); apelido vazio desativa o nickname. O nome e o apelido são persistidos no PostgreSQL, sem modificar e-mail, ID, senha ou permissões. O endpoint mantém compatibilidade com requisições antigas que mandam apenas o apelido.

**Banco existente:** executar [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) no banco `koda` e reiniciar o Spring Boot atualizado. Mesmo se a coluna já tiver sido adicionada manualmente, reexecutar o script garante os privilégios de `UPDATE (nome, apelido)` para `koda_operacao`, quando esse grupo existe. **Não há configuração manual por novo usuário.** Essa extensão não substitui os 12 requisitos funcionais originalmente documentados.

## 7. Melhorias de pagamento e administração (10/11/2026)

As extensões RF13 e RF14 são posteriores aos doze requisitos acadêmicos originais; não alteram a numeração RF01–RF12. O painel ADMIN oferece **cadastro, consulta, edição e desativação lógica** de jogos, com categorias já existentes e sem upload de imagem pelo navegador. Não há exclusão física: DELETE apenas define `jogo.ativo = FALSE`. A edição é feita por `PUT /api/admin/jogos/{id}`, exige JWT ADMIN e foi adicionada em 16/11/2026. Após aplicar `sql/16_edicao_jogos.sql` no banco local, a equipe confirmou os **seis privilégios como `true`** e conseguiu **salvar uma alteração de preço** pelo painel ADMIN em 16/11/2026. Os quatro testes JUnit novos ainda precisam de execução Maven e os demais cenários integrados não estão comprovados individualmente.

O PIX exibe um QR Code decorativo não escaneável e a simulação é realizada por botão, sem operação bancária. O cancelamento utiliza a procedure SQL já documentada, mas agora também é acessível pelo endpoint autenticado do cliente. Os scripts [`sql/13_admin_catalogo.sql`](../sql/13_admin_catalogo.sql) e [`sql/16_edicao_jogos.sql`](../sql/16_edicao_jogos.sql) concedem as permissões necessárias para cadastrar, editar e desativar jogos e substituir vínculos de categoria, sem UPDATE direto de status de pedidos ou pagamentos. **Testamos localmente o PIX demonstrativo, o cancelamento e a criação/desativação de jogos pelo ADMIN. Já publicamos [capturas atuais da interface](evidencias/koda-interface-2026-11-11/README.md) e [evidências de autorização HTTP](evidencias/evidencias%20-%20funcionalidades%20extras/README.md). Registros específicos de algumas operações negativas e da preservação de compras anteriores podem complementar as evidências, sem indicar que os fluxos básicos estão pendentes.**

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
