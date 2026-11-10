# KODA — Frontend React

Interface oficial do projeto acadêmico KODA, desenvolvida com React 19, TypeScript e Vite 8.

## Funcionalidades

- Catálogo de jogos com pesquisa, filtros por categoria e capas locais.
- Detalhes de jogos obtidos por identificador da API.
- Cadastro, login e edição do **nome e apelido** em **Meu perfil**, com autenticação JWT validada pelo backend. No cabeçalho, o perfil aparece como **`cliente: Nome`** (ou `admin: Nome`), exibindo o apelido configurado quando houver.
- Carrinho de compras sem jogos repetidos, acessível por **ícone no canto superior direito**, com contador visível somente quando houver jogos (1, 2, ...); a API calcula o valor real do pedido.
- Criação de pedidos, **boleto imprimível ou PIX com QR escaneável de confirmação fictícia**, pagamento simulado, cancelamento de pedidos ABERTOS, histórico e biblioteca.
- Área ADMIN com cadastro e desativação de jogos, protegida por JWT e regras do backend.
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

Após criar um pedido como CLIENTE, abra **Meus pedidos → Boleto demonstrativo**. O documento mostra o número e o valor do pedido, o nome do usuário, uma data de vencimento ilustrativa (3 dias a partir da visualização) e uma referência no formato `KODA-DEMO-000001`. Ele pode ser impresso pelo navegador. **Não é boleto bancário real, não possui linha digitável nem código de barras válido e não pode ser pago.** O botão “Simular pagamento do boleto” faz uma requisição ao endpoint genérico já existente de pagamento, que confirma a compra fictícia no PostgreSQL. Apenas ver ou imprimir o documento não registra um pagamento. O backend não armazena o meio de pagamento “boleto”. A opção **PIX simulado** gera um QR escaneável contendo um **link local temporário do próprio KODA**, não uma chave PIX bancária. A câmera do celular abre a página KODA, que confirma automaticamente a compra fictícia, exibe **OK** e retorna ao início em 1,5 segundo. O computador acompanha o pagamento pela API, mostra **PAGAMENTO REALIZADO** por 1 segundo e volta ao histórico de pedidos. Não existe transferência de dinheiro.

## Cancelamento e administração do catálogo

Clientes autenticados podem cancelar seus pedidos **ABERTOS** em **Meus pedidos → Cancelar pedido**. A API `POST /api/pedidos/{id}/cancelar` verifica o dono do pedido usando JWT e chama a procedure `sp_cancelar_pedido`. Pedidos pagos ou de outra conta não podem ser cancelados; **não existe estorno financeiro**.

Contas com perfil **ADMIN** podem entrar em **Admin**, cadastrar um jogo selecionando uma categoria já existente (preço, título, descrição, imagem opcional) e remover jogos ativos por **desativação lógica**, sem apagá-los da biblioteca de quem já comprou. As rotas são `GET /api/admin/categorias`, `POST /api/admin/jogos`, `DELETE /api/admin/jogos/{id}`; clientes não têm acesso. Para a API operando como `koda_api`, execute [`sql/13_admin_catalogo.sql`](../sql/13_admin_catalogo.sql) com administrador do PostgreSQL. Imagens de novos jogos podem usar URL HTTPS ou arquivo já colocado na pasta pública `/capas/`. **Não há upload direto de imagens ou edição de jogos pelo painel nesta versão.**

## Meu perfil: alterar nome e nickname para todas as contas

Qualquer usuário que concluir o cadastro pode, após fazer login, acessar **Meu perfil**, editar **Nome de cadastro** e **Apelido (nickname)** e clicar em **Salvar alterações**. O nome pode ter 2 a 120 caracteres, e o apelido é opcional, com 3 a 32 caracteres (letras, números, `_`, `-`, `.`). Exemplo: **João Pedro** como nome e **PedrinhoMatadordePorco** como apelido. Se o apelido ficar vazio, o sistema mostra o nome. O e-mail e as credenciais não mudam; os dados ficam no PostgreSQL e reaparecem no próximo login.

**Banco existente:** no DBeaver, conectado ao banco `koda` como administrador, execute o [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql), **mesmo que já tenha criado a coluna `apelido` manualmente**, para garantir o GRANT de atualização de `nome` e `apelido` quando aplicável. Para um banco recém-criado por `01_tabelas.sql`, a coluna já existe; o script 11 complementa as permissões. É seguro executar o script mais de uma vez; não é preciso mudar cada conta. Reinicie o backend Java após atualizar os arquivos com `git pull origin main`. A API responde ao `PATCH /api/usuarios/me` com o perfil atualizado. Se aparecer HTTP 403, verifique primeiro se o Spring Boot está rodando o código mais recente e se a conta tem perfil CLIENTE ou ADMIN.

## Autenticação e segurança

O JWT fica **somente em memória** durante o uso do site. Atualizar ou fechar a página encerra a sessão visual; faça login novamente. O backend é responsável por validar o token, a identidade do cliente, o perfil e todas as regras de negócio. O carrinho também é mantido apenas na memória e é limpo ao sair.

## Validação da interface

O conjunto anterior de telas foi publicado em 09/11/2026, e as novas operações PIX/cancelamento/ADMIN foram acrescentadas ao código em 10/11/2026. A equipe **relatou testes locais positivos** do catálogo, compra, boleto demonstrativo, pagamento fictício e biblioteca com API/PostgreSQL; os testes não foram reexecutados independentemente nem foram anexadas novas capturas completas. Para reproduzir a demonstração anterior: cadastro → login → adicionar jogos → criar pedido → boleto fictício → simular pagamento → histórico e biblioteca. **Novos testes necessários:** PIX visual com confirmação simulada, cancelamento de pedido ABERTO, bloqueio de cancelamento de PAGO e criação/desativação pelo ADMIN. Ainda não foram coletadas evidências de execução destes novos fluxos. Para o perfil ADMIN, use uma conta de teste autorizada com perfil ADMIN no banco; CLIENTE não tem esses privilégios.

Se `npm` apresentar erro de execução de `npm.ps1` no PowerShell, use `npm.cmd` como indicado acima, sem alterar a política de execução do sistema.

## Capas e descrições atualizadas (09/11/2026)

As **seis capas enviadas pela equipe** são retratos na proporção 2:3 e **já estão versionadas** no GitHub em `public/capas/`. O frontend utiliza esses arquivos locais e preserva a visibilidade dos títulos. Os novos gêneros e descrições completos dos seis jogos estão em [`src/catalogoVisual.ts`](src/catalogoVisual.ts); essa apresentação é aplicada ao catálogo, detalhes e biblioteca sem modificar IDs ou preços recebidos da API.

| Jogo | Gênero exibido | Arquivo da capa |
|---|---|---|
| Nebula Drift | Aventura espacial | `public/capas/nebula_drift.jpeg` |
| Forja do Norte | RPG / Fantasia medieval | `public/capas/forja_do_norte.jpeg` |
| Chrono Circuit | Corrida futurista / Ação | `public/capas/chrono_circuit.jpeg` |
| Noite no Farol | Terror / Investigação | `public/capas/noite_no_farol.jpeg` |
| Pixel Valley | Simulação / Construção | `public/capas/pixel_valley.jpeg` |
| Lendas do Eclipse | RPG / Aventura | `public/capas/lendas_do_eclipse.jpeg` |

**Capas disponibilizadas:** os seis arquivos `.jpeg` já foram enviados ao GitHub e a equipe confirmou sua exibição na interface em 09/11/2026. Para outro computador, basta atualizar o código com `git pull origin main` e iniciar o frontend; não é necessário reenviar manualmente as imagens.

**Banco da equipe atualizado:** em 09/11/2026, a equipe confirmou no DBeaver as seis descrições novas e os caminhos `imagem_url` das capas em `public.jogo`. Para **outro banco PostgreSQL** que ainda contenha os registros antigos, execute [`sql/12_capas_descricoes_jogos.sql`](../sql/12_capas_descricoes_jogos.sql); ele não altera preços, IDs nem as categorias SQL originais. O script já está publicado no GitHub. Os gêneros de apresentação podem ser mais específicos que as categorias técnicas do banco.

## PIX de demonstração: celular + computador (10/11/2026)

O QR escaneável é gerado pelo **Spring Boot/ZXing**, não pelo navegador. Abra **Meus pedidos → PIX simulado** em um pedido ABERTO. O cliente pode usar tanto o frontend da porta 5500 quanto o da porta 8080. Leia o QR com um celular na **mesma rede Wi-Fi** que o computador. A página mobile mostra OK, confirma somente o pagamento **SIMULADO** via API e volta ao início. No PC, o status é consultado periodicamente; o aviso **PAGAMENTO REALIZADO** aparece por 1 segundo e o modal se fecha.

O QR contém uma **URL de demonstração local**, não um QR PIX financeiro. Cada link possui token secreto aleatório de 256 bits e validade de 5 minutos. O pedido só pode ser emitido e acompanhado pelo usuário CLIENTE dono do pedido, com JWT. O link pode ser usado somente para confirmar uma compra fictícia e não deve ser compartilhado. Não é necessário modificar tabelas SQL para o QR; continua sendo utilizado o pagamento `SIMULADO` existente.

Se o celular não abrir o endereço exibido abaixo do QR, confira **Windows Firewall**, a porta **8080**, a conexão ao mesmo Wi-Fi e o endereço IPv4 do computador (`ipconfig` no PowerShell). Para escolher manualmente o IP no Eclipse, use `-Dkoda.pix.base-url=http://SEU-IP:8080` em **Run Configurations → Arguments → VM arguments**, reinicie o backend e gere novo QR. Não exponha o servidor de desenvolvimento à internet.
