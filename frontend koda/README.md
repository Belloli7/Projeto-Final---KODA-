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

Contas com perfil **ADMIN** podem entrar em **Admin**, cadastrar e **editar** jogos (título, descrição, preço entre **R$ 0,01 e R$ 99.999.999,99**, categoria existente e imagem opcional) ou desativá-los logicamente, sem apagar compras. O botão **Editar** abre o formulário preenchido e **Salvar alterações** envia PUT à API. A escolha de uma categoria na edição substitui as associações anteriores do jogo; compras antigas preservam o preço histórico. As rotas são `GET /api/admin/categorias`, `POST /api/admin/jogos`, `PUT /api/admin/jogos/{id}`, `DELETE /api/admin/jogos/{id}`; clientes não têm acesso. Para utilizar a API como `koda_api` em banco existente, confira as migrações de [catálogo ADMIN (13)](../sql/13_admin_catalogo.sql), [auditoria (14)](../sql/14_auditoria_privilegios.sql) e [permissões do pedido (15)](../sql/15_permissoes_api_pedidos.sql) e **[edição de jogos (16)](../sql/16_edicao_jogos.sql)**. Execute a migração 16 como administrador no banco existente antes de testar a edição. A equipe confirmou essas permissões e uma compra de teste em 11/11/2026. Imagens de novos jogos podem usar URL HTTPS ou arquivo já colocado na pasta pública `/capas/`. **Não há upload direto de imagens; a edição dos campos dos jogos pelo painel ADMIN está implementada.**

**Conferência local da edição (16/11/2026):** a equipe executou o [script 16](../sql/16_edicao_jogos.sql) no DBeaver e relatou **seis privilégios `true`**. A primeira tentativa de salvar uma alteração exibiu `Internal Server Error`; após a atualização das permissões, o **salvamento de uma alteração de preço funcionou** no painel ADMIN. Isso comprova o fluxo básico informado, não uma nova execução dos testes JUnit, nem a validação isolada de todos os campos ou da persistência após recarregar a página.

**Como obter acesso ADMIN em ambiente de teste:** o cadastro normal no site cria apenas `CLIENTE`. O responsável pelo banco pode alterar **somente uma conta de teste autorizada** para `ADMIN` na tabela `public.usuario` do banco `koda` (exemplo genérico no [README principal](../README.md#cancelamento-de-pedidos-e-gestão-admin-extensões-rf13rf14)). Após a alteração, saia da conta e entre novamente para que o JWT inclua o novo perfil. Em **Admin → Verificar autorização ADMIN**, a API deve confirmar o acesso. A mudança do perfil fica no PostgreSQL local, não no GitHub.

## Meu perfil: alterar nome e nickname para todas as contas

Qualquer usuário que concluir o cadastro pode, após fazer login, acessar **Meu perfil**, editar **Nome de cadastro** e **Apelido (nickname)** e clicar em **Salvar alterações**. O nome pode ter 2 a 120 caracteres, e o apelido é opcional, com 3 a 32 caracteres (letras, números, `_`, `-`, `.`). Exemplo: **João Pedro** como nome e **PedrinhoMatadordePorco** como apelido. Se o apelido ficar vazio, o sistema mostra o nome. O e-mail e as credenciais não mudam; os dados ficam no PostgreSQL e reaparecem no próximo login.

**Banco existente:** no DBeaver, conectado ao banco `koda` como administrador, execute o [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql), **mesmo que já tenha criado a coluna `apelido` manualmente**, para garantir o GRANT de atualização de `nome` e `apelido` quando aplicável. Para um banco recém-criado por `01_tabelas.sql`, a coluna já existe; o script 11 complementa as permissões. É seguro executar o script mais de uma vez; não é preciso mudar cada conta. Reinicie o backend Java após atualizar os arquivos com `git pull origin main`. A API responde ao `PATCH /api/usuarios/me` com o perfil atualizado. Se aparecer HTTP 403, verifique primeiro se o Spring Boot está rodando o código mais recente e se a conta tem perfil CLIENTE ou ADMIN.

## Autenticação e segurança

O JWT fica **somente em memória** durante o uso do site. Atualizar ou fechar a página encerra a sessão visual; faça login novamente. O backend é responsável por validar o token, a identidade do cliente, o perfil e todas as regras de negócio. O carrinho também é mantido apenas na memória e é limpo ao sair.

## Validação da interface

O conjunto anterior de telas foi publicado em 09/11/2026, e as novas operações PIX/cancelamento/ADMIN foram acrescentadas ao código em 10/11/2026. Registramos **testes locais positivos** do catálogo, compra, boleto demonstrativo, pagamento fictício e biblioteca com API/PostgreSQL; não realizamos uma nova execução independente desses testes nesta revisão. Posteriormente publicamos [oito capturas atuais da interface](../docs/evidencias/koda-interface-2026-11-11/README.md), incluindo carrinho, pedidos, PIX demonstrativo, pagamento, biblioteca e área ADMIN. Para reproduzir a demonstração anterior: cadastro → login → adicionar jogos → criar pedido → boleto fictício → simular pagamento → histórico e biblioteca. **Testes informados como bem-sucedidos:** PIX por botão, cancelamento de pedido ABERTO e adicionar/remover jogos pelo ADMIN. **Evidências e limites:** a galeria atual documenta as telas; testes de rejeição como o cancelamento de pedido pago já foram executados na procedure SQL e estão no [plano de testes](../docs/plano-testes.md). Para a API de cancelamento, outras rotas administrativas e a preservação da biblioteca após desativação de jogo, podem ser adicionados logs específicos se exigidos na entrega, sem tratar os fluxos básicos como não executados. Em 10/11/2026, conferimos o painel ADMIN com jogos ativos e a resposta `Acesso administrativo autorizado.`; a [galeria atual](../docs/evidencias/koda-interface-2026-11-11/README.md) publica a tela administrativa, enquanto a captura específica daquela resposta não foi anexada separadamente. Registramos o funcionamento básico dessas funções nos testes locais. Logs individuais da API podem complementar as capturas visuais, caso sejam exigidos. Para o perfil ADMIN, use uma conta de teste autorizada no banco; CLIENTE não tem esses privilégios.

Se `npm` apresentar erro de execução de `npm.ps1` no PowerShell, use `npm.cmd` como indicado acima, sem alterar a política de execução do sistema.

## Capas e descrições atualizadas (09/11/2026)

As **seis capas que reunimos** são retratos na proporção 2:3 e **já estão versionadas** no GitHub em `public/capas/`. O frontend utiliza esses arquivos locais e preserva a visibilidade dos títulos. Os novos gêneros e descrições completos dos seis jogos estão em [`src/catalogoVisual.ts`](src/catalogoVisual.ts); essa apresentação é aplicada ao catálogo, detalhes e biblioteca sem modificar IDs ou preços recebidos da API.

| Jogo | Gênero exibido | Arquivo da capa |
|---|---|---|
| Nebula Drift | Aventura espacial | `public/capas/nebula_drift.jpeg` |
| Forja do Norte | RPG / Fantasia medieval | `public/capas/forja_do_norte.jpeg` |
| Chrono Circuit | Corrida futurista / Ação | `public/capas/chrono_circuit.jpeg` |
| Noite no Farol | Terror / Investigação | `public/capas/noite_no_farol.jpeg` |
| Pixel Valley | Simulação / Construção | `public/capas/pixel_valley.jpeg` |
| Lendas do Eclipse | RPG / Aventura | `public/capas/lendas_do_eclipse.jpeg` |

**Capas disponibilizadas:** publicamos os seis arquivos `.jpeg` no GitHub e confirmamos sua exibição na interface em 09/11/2026. Para outro computador, basta atualizar o código com `git pull origin main` e iniciar o frontend; não é necessário reenviar manualmente as imagens.

**Nosso banco atualizado:** em 09/11/2026, confirmamos no DBeaver as seis descrições novas e os caminhos `imagem_url` das capas em `public.jogo`. Para **outro banco PostgreSQL** que ainda contenha os registros antigos, execute [`sql/12_capas_descricoes_jogos.sql`](../sql/12_capas_descricoes_jogos.sql); ele não altera preços, IDs nem as categorias SQL originais. O script já está publicado no GitHub. Desde a edição RF14, as categorias e descrições exibidas são os valores persistidos no PostgreSQL. O catálogo visual não mantém mais substituições fixas que escondam alterações feitas pelo ADMIN.
