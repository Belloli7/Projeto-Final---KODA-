# KODA — Frontend React

Interface oficial do projeto acadêmico KODA, desenvolvida com React 19, TypeScript e Vite 8.

## Funcionalidades

- Catálogo de jogos com pesquisa, filtros por categoria e capas locais.
- Detalhes de jogos obtidos por identificador da API.
- Cadastro, login e edição do **nome e apelido** em **Meu perfil**, com autenticação JWT validada pelo backend. No cabeçalho, o perfil aparece como **`cliente: Nome`** (ou `admin: Nome`), exibindo o apelido configurado quando houver.
- Carrinho de compras sem jogos repetidos, acessível por **ícone no canto superior direito**, com contador visível somente quando houver jogos (1, 2, ...); a API calcula o valor real do pedido.
- Criação de pedidos, **boleto de demonstração imprimível**, pagamento simulado, histórico de pedidos e biblioteca digital.
- Verificação de acesso administrativo para contas com perfil ADMIN.

O frontend implementa telas para os **RF01 a RF09**. Os **RF10 a RF12** são requisitos técnicos de PostgreSQL (relatórios SQL, auditoria e backup/restore), sem endpoints web próprios. Não há processamento de pagamentos reais nem formulários de cartão.

## Como executar

1. Inicie o PostgreSQL e o backend Spring Boot na porta **8080**.
2. No terminal, entre na pasta `frontend koda`.
3. Instale as dependências a partir de `package-lock.json`: `npm.cmd ci` (PowerShell do Windows) ou `npm ci`.
4. Inicie: `npm.cmd run dev` (PowerShell) ou `npm run dev`.
5. Abra **http://localhost:5500/**.

O Vite encaminha as chamadas relativas `/api` ao backend em `http://localhost:8080`. Para gerar o bundle, use `npm.cmd run build` ou `npm run build`. Para servir a interface compilada pelo próprio Spring Boot, consulte [o README principal](../README.md) e [o preparo para Eclipse](../docs/abrir-interface-pelo-eclipse.md).

## Boleto fictício (RF06)

Após criar um pedido como CLIENTE, abra **Meus pedidos → Gerar boleto demonstrativo**. O documento mostra o número e o valor do pedido, o nome do usuário, uma data de vencimento ilustrativa (3 dias a partir da visualização) e uma referência no formato `KODA-DEMO-000001`. Ele pode ser impresso pelo navegador. **Não é boleto bancário real, não possui linha digitável nem código de barras válido e não pode ser pago.** O botão “Simular pagamento do boleto” faz uma requisição ao endpoint genérico já existente de pagamento, que confirma a compra fictícia no PostgreSQL. Apenas ver ou imprimir o documento não registra um pagamento. O backend não armazena o meio de pagamento “boleto”.

## Meu perfil: alterar nome e nickname para todas as contas

Qualquer usuário que concluir o cadastro pode, após fazer login, acessar **Meu perfil**, editar **Nome de cadastro** e **Apelido (nickname)** e clicar em **Salvar alterações**. O nome pode ter 2 a 120 caracteres, e o apelido é opcional, com 3 a 32 caracteres (letras, números, `_`, `-`, `.`). Exemplo: **João Pedro** como nome e **PedrinhoMatadordePorco** como apelido. Se o apelido ficar vazio, o sistema mostra o nome. O e-mail e as credenciais não mudam; os dados ficam no PostgreSQL e reaparecem no próximo login.

**Banco existente:** no DBeaver, conectado ao banco `koda` como administrador, execute o [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql), **mesmo que já tenha criado a coluna `apelido` manualmente**, para garantir o GRANT de atualização de `nome` e `apelido` quando aplicável. Para um banco recém-criado por `01_tabelas.sql`, a coluna já existe; o script 11 complementa as permissões. É seguro executar o script mais de uma vez; não é preciso mudar cada conta. Reinicie o backend Java após atualizar os arquivos com `git pull origin main`. A API responde ao `PATCH /api/usuarios/me` com o perfil atualizado. Se aparecer HTTP 403, verifique primeiro se o Spring Boot está rodando o código mais recente e se a conta tem perfil CLIENTE ou ADMIN.

## Autenticação e segurança

O JWT fica **somente em memória** durante o uso do site. Atualizar ou fechar a página encerra a sessão visual; faça login novamente. O backend é responsável por validar o token, a identidade do cliente, o perfil e todas as regras de negócio. O carrinho também é mantido apenas na memória e é limpo ao sair.

## Validação da interface

As telas ampliadas foram publicadas em 09/11/2026. A equipe **relatou testes locais positivos** do catálogo, compra, boleto demonstrativo, pagamento fictício e biblioteca com API/PostgreSQL; os testes não foram reexecutados independentemente nem foram anexadas novas capturas completas. Para reproduzir a demonstração: cadastro → login → adicionar jogos → criar pedido → gerar boleto demonstrativo → simular pagamento do boleto → visualizar histórico e biblioteca. Para o perfil ADMIN, teste a verificação de autorização com uma conta ADMIN preparada no banco; contas CLIENTE não têm esse privilégio.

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
