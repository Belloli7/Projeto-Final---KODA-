# KODA — Frontend React

Interface oficial do projeto acadêmico KODA, desenvolvida com React 19, TypeScript e Vite 8.

## Funcionalidades

- Catálogo de jogos com pesquisa, filtros por categoria e capas locais.
- Detalhes de jogos obtidos por identificador da API.
- Cadastro, login e edição do apelido em **Meu perfil**, com autenticação JWT validada pelo backend.
- Carrinho de compras sem jogos repetidos; a API calcula o valor real do pedido.
- Criação de pedidos, **boleto de demonstração imprimível**, pagamento simulado, histórico de pedidos e biblioteca digital.
- Verificação de acesso administrativo para contas com perfil ADMIN.

O frontend implementa telas para os **RF01 a RF09**. Os **RF10 a RF12** são requisitos técnicos de PostgreSQL (relatórios SQL, auditoria e backup/restore), sem endpoints web próprios. Não há processamento de pagamentos reais nem formulários de cartão.

## Como executar

1. Inicie o PostgreSQL e o backend Spring Boot na porta **8080**.
2. No terminal, entre na pasta `frontend koda`.
3. Instale dependências: `npm.cmd install` (PowerShell do Windows) ou `npm install`.
4. Inicie: `npm.cmd run dev` (PowerShell) ou `npm run dev`.
5. Abra **http://localhost:5500/**.

O Vite encaminha as chamadas relativas `/api` ao backend em `http://localhost:8080`. Para gerar o bundle, use `npm.cmd run build` ou `npm run build`. Para servir a interface compilada pelo próprio Spring Boot, consulte [o README principal](../README.md) e [o preparo para Eclipse](../docs/abrir-interface-pelo-eclipse.md).

## Boleto fictício (RF06)

Após criar um pedido como CLIENTE, abra **Meus pedidos → Gerar boleto demonstrativo**. O documento mostra o número e o valor do pedido, o nome do usuário, uma data de vencimento ilustrativa (3 dias a partir da visualização) e uma referência no formato `KODA-DEMO-000001`. Ele pode ser impresso pelo navegador. **Não é boleto bancário real, não possui linha digitável nem código de barras válido e não pode ser pago.** O botão “Simular pagamento do boleto” faz uma requisição ao endpoint genérico já existente de pagamento, que confirma a compra fictícia no PostgreSQL. Apenas ver ou imprimir o documento não registra um pagamento. O backend não armazena o meio de pagamento “boleto”.

## Alterar nickname (apelido)

Depois do login, escolha **Meu perfil** no menu. O nome de cadastro e o e-mail continuam intactos; altere somente o apelido. O nickname passa a aparecer no cabeçalho do KODA e permanece salvo no PostgreSQL após um novo login. Exemplo: **João → PedrinhoMatadordePorco**. São permitidos de 3 a 32 caracteres (letras, números, `_`, `-`, `.`). Se salvar o campo vazio, o nome original volta a aparecer.

**Atualização do PostgreSQL existente:** no DBeaver, conectado ao banco `koda` e com uma conta com permissão de modificar a tabela, execute o script [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) antes de reiniciar o Spring Boot atualizado. Não remova as tabelas nem recrie o banco. O arquivo `sql/10_validar_modelo.sql` já espera a nova coluna.

## Autenticação e segurança

O JWT fica **somente em memória** durante o uso do site. Atualizar ou fechar a página encerra a sessão visual; faça login novamente. O backend é responsável por validar o token, a identidade do cliente, o perfil e todas as regras de negócio. O carrinho também é mantido apenas na memória e é limpo ao sair.

## Validação da interface

Estas telas foram publicadas em 09/11/2026 e **ainda exigem teste integrado local**. Com a API e o PostgreSQL em execução, confira: cadastro → login → adicionar jogos → criar pedido → gerar boleto demonstrativo → simular pagamento do boleto → visualizar o histórico e a biblioteca. Para o perfil ADMIN, teste a verificação de autorização com uma conta ADMIN preparada no banco; contas CLIENTE não têm esse privilégio.

Se `npm` apresentar erro de execução de `npm.ps1` no PowerShell, use `npm.cmd` como indicado acima, sem alterar a política de execução do sistema.
