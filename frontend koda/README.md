# KODA — Frontend React

Interface oficial do projeto acadêmico KODA, desenvolvida com React 19, TypeScript e Vite 8.

## Funcionalidades

- Catálogo de jogos com pesquisa, filtros por categoria e capas locais.
- Detalhes de jogos obtidos por identificador da API.
- Cadastro, login e edição do **nome e apelido** em **Meu perfil**, com autenticação JWT validada pelo backend. No cabeçalho, o perfil aparece como **`cliente: Nome`** (ou `admin: Nome`), exibindo o apelido configurado quando houver.
- Carrinho de compras sem jogos repetidos, acessível por **ícone no canto superior direito**, com contador visível somente quando houver jogos (1, 2, ...); a API calcula o valor real do pedido.
- Criação de pedidos, **boleto imprimível ou PIX visual fictício**, pagamento simulado, cancelamento de pedidos ABERTOS, histórico e biblioteca.
- Área ADMIN com cadastro, edição e desativação de jogos, protegida por JWT e regras do backend.
- Verificação de acesso administrativo para contas com perfil ADMIN e consulta de categorias existentes.

O frontend implementa telas para os **RF01 a RF09**, e as extensões **RF13 e RF14**. Os **RF10 a RF12** são requisitos técnicos de PostgreSQL (relatórios SQL, auditoria e backup/restore), sem endpoints web próprios. Não há processamento de pagamentos reais nem formulários de cartão.

## Como executar

1. Inicie o PostgreSQL e o backend Spring Boot na porta **8080**.
2. No terminal, entre na pasta `frontend koda`.
3. Instale as dependências a partir de `package-lock.json`: `npm.cmd ci` (PowerShell do Windows) ou `npm ci`.
4. Inicie: `npm.cmd run dev` (PowerShell) ou `npm run dev`.
5. Abra **http://localhost:5500/**.

O Vite encaminha as chamadas relativas `/api` ao backend em `http://localhost:8080`. Para gerar o bundle, use `npm.cmd run build` ou `npm run build`. Para servir a interface compilada pelo próprio Spring Boot, consulte [o README principal](../README.md) e [o preparo para Eclipse](../docs/abrir-interface-pelo-eclipse.md).

## Boleto e PIX fictícios (RF06)

Após criar um pedido como CLIENTE, abra **Meus pedidos → Boleto demonstrativo**. O documento mostra o número e o valor do pedido, o nome do usuário, uma data de vencimento ilustrativa (3 dias a partir da visualização) e uma referência no formato `KODA-DEMO-000001`. Ele pode ser impresso pelo navegador. **Não é boleto bancário real, não possui linha digitável nem código de barras válido e não pode ser pago.** O botão “Simular pagamento do boleto” faz uma requisição ao endpoint genérico já existente de pagamento, que confirma a compra fictícia no PostgreSQL. Apenas ver ou imprimir o documento não registra um pagamento. O backend não armazena o meio de pagamento “boleto”. A opção **PIX simulado** apresenta um **QR Code apenas ilustrativo, não escaneável**, e não exige celular; o botão **Simular pagamento PIX** chama a mesma API genérica de pagamento fictício, sem chave PIX ou pagamento real.

## Cancelamento e administração do catálogo

Clientes autenticados podem cancelar seus pedidos **ABERTOS** em **Meus pedidos → Cancelar pedido**. A API `POST /api/pedidos/{id}/cancelar` verifica o dono do pedido usando JWT e chama a procedure `sp_cancelar_pedido`. Pedidos pagos ou de outra conta não podem ser cancelados; **não existe estorno financeiro**.

Contas com perfil **ADMIN** podem acessar o painel **Admin** para cadastrar, editar ou desativar jogos logicamente, preservando as compras anteriores. A edição aceita título, descrição, preço de **R$ 0,01 a R$ 99.999.999,99**, categoria existente e imagem opcional; **não há upload direto de imagens**. Os endpoints são `GET /api/admin/categorias`, `POST /api/admin/jogos`, `PUT /api/admin/jogos/{id}` e `DELETE /api/admin/jogos/{id}`. Para bancos existentes, confira as migrações [13](../sql/13_admin_catalogo.sql), [14](../sql/14_auditoria_privilegios.sql), [15](../sql/15_permissoes_api_pedidos.sql) e, para editar, execute a [16](../sql/16_edicao_jogos.sql) como administrador.

**Evidências de edição ADMIN:** a [migração 16](../sql/16_edicao_jogos.sql) foi aplicada e as seis verificações de privilégios retornaram `true`. Em 20/11/2026, `PUT /api/admin/jogos/4` retornou HTTP 200 e a consulta SQL confirmou o preço atualizado no catálogo, preservando os três preços históricos. O preço original foi restaurado ao final. O [registro detalhado](../docs/evidencias/edicao-admin-preco.md) descreve a execução e reúne as [seis capturas HTTP e SQL](../docs/evidencias/edicao-admin-preco/). O teste comprova um cenário positivo de edição de preço, não todos os campos nem cenários negativos.

**Como obter acesso ADMIN em ambiente de teste:** o cadastro normal cria somente contas `CLIENTE`. Um responsável autorizado pode promover uma conta fictícia de teste para `ADMIN` no PostgreSQL, conforme as [orientações do README principal](../README.md#instalação-e-execução). Após a alteração, é necessário sair e entrar novamente para atualizar o JWT. O perfil é armazenado no banco local.

## Meu perfil: alterar nome e nickname para todas as contas

Qualquer usuário que concluir o cadastro pode, após fazer login, acessar **Meu perfil**, editar **Nome de cadastro** e **Apelido (nickname)** e clicar em **Salvar alterações**. O nome pode ter 2 a 120 caracteres, e o apelido é opcional, com 3 a 32 caracteres (letras, números, `_`, `-`, `.`). Exemplo: **João Pedro** como nome e **JoaoDev** como apelido. Se o apelido ficar vazio, o sistema mostra o nome. O e-mail e as credenciais não mudam; os dados ficam no PostgreSQL e reaparecem no próximo login.

**Banco existente:** no DBeaver, conectado ao banco `koda` como administrador, execute o [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql), **mesmo que já tenha criado a coluna `apelido` manualmente**, para garantir o GRANT de atualização de `nome` e `apelido` quando aplicável. Para um banco recém-criado por `01_tabelas.sql`, a coluna já existe; o script 11 complementa as permissões. É seguro executar o script mais de uma vez; não é preciso mudar cada conta. Reinicie o backend Java após atualizar os arquivos com `git pull origin main`. A API responde ao `PATCH /api/usuarios/me` com o perfil atualizado. Se aparecer HTTP 403, verifique primeiro se o Spring Boot está rodando o código mais recente e se a conta tem perfil CLIENTE ou ADMIN.

## Autenticação e segurança

O JWT fica **somente em memória** durante o uso do site. Atualizar ou fechar a página encerra a sessão visual; faça login novamente. O backend é responsável por validar o token, a identidade do cliente, o perfil e todas as regras de negócio. O carrinho também é mantido apenas na memória e é limpo ao sair.

## Validação da interface

**Fluxos e evidências:** a interface permite cadastro, login, catálogo, carrinho, criação e cancelamento de pedidos abertos, boleto e PIX demonstrativos, pagamento fictício, biblioteca e gestão ADMIN. Consulte a [galeria de telas](../docs/evidencias/koda-interface-2026-11-11/README.md) e o [plano de testes](../docs/plano-testes.md) para resultados e limitações. As imagens demonstram estados visuais, mas não substituem logs das rotas ou do banco. A edição de preço pelo ADMIN possui comprovação específica por HTTP 200 e consulta SQL, incluindo a preservação dos preços históricos. As [seis capturas dessa execução](../docs/evidencias/edicao-admin-preco/) estão versionadas no repositório. A comprovação não se estende a todos os campos nem a cenários negativos. Para demonstrar o fluxo: cadastro → login → carrinho → criar pedido → boleto ou PIX fictício → simular pagamento → histórico e biblioteca.

Se `npm` apresentar erro de execução de `npm.ps1` no PowerShell, use `npm.cmd` como indicado acima, sem alterar a política de execução do sistema.

## Capas e descrições

As seis capas do catálogo são imagens em proporção 2:3 e **estão versionadas** no GitHub em `public/capas/`. O caminho de cada arquivo é armazenado em `jogo.imagem_url` no PostgreSQL e retornado pela API. O módulo [`src/catalogoVisual.ts`](src/catalogoVisual.ts) apenas expõe a imagem recebida no objeto do jogo; não substitui localmente títulos, descrições, categorias ou preços. O PostgreSQL é a fonte dos dados do catálogo, inclusive após edições realizadas pelo ADMIN.

| Jogo | Gênero exibido | Arquivo da capa |
|---|---|---|
| Nebula Drift | Aventura espacial | `public/capas/nebula_drift.jpeg` |
| Forja do Norte | RPG / Fantasia medieval | `public/capas/forja_do_norte.jpeg` |
| Chrono Circuit | Corrida futurista / Ação | `public/capas/chrono_circuit.jpeg` |
| Noite no Farol | Terror / Investigação | `public/capas/noite_no_farol.jpeg` |
| Pixel Valley | Simulação / Construção | `public/capas/pixel_valley.jpeg` |
| Lendas do Eclipse | RPG / Aventura | `public/capas/lendas_do_eclipse.jpeg` |

**Capas disponíveis:** os seis arquivos `.jpeg` estão versionados em `public/capas/`. Em outra instalação, basta atualizar o projeto e iniciar o frontend; não é necessário enviar manualmente as imagens.

**Capas e descrições no banco:** os caminhos `imagem_url` e as descrições ficam em `public.jogo`. Para bancos existentes sem esses dados, execute o [script SQL 12](../sql/12_capas_descricoes_jogos.sql), que não altera preços, identificadores ou categorias originais. O catálogo utiliza os valores persistidos no PostgreSQL, inclusive após edição pelo ADMIN.
