# Abrir a interface KODA somente pelo Eclipse

O Spring Boot pode servir o **build estatico** da interface React na mesma porta da API (**8080**). Isso elimina a necessidade de manter o PowerShell e o Vite rodando quando o objetivo é **demonstrar a interface completa do KODA**, incluindo catálogo, contas, carrinho, pedidos, boleto fictício, histórico, biblioteca e perfil.

## Preparação inicial e após mudanças no frontend

1. Atualize o projeto local com `git pull` (se ainda nao trouxe esta configuracao).
2. Na pasta raiz `Projeto-Final---KODA-`, de **duplo clique** no arquivo [`PREPARAR-KODA-PARA-ECLIPSE.cmd`](../PREPARAR-KODA-PARA-ECLIPSE.cmd).
3. Espere aparecer **SUCESSO**. O script verifica o Node/npm, usa as dependencias do frontend se ja estiverem instaladas (ou instala com `npm ci`), executa `npm run build` e copia `frontend koda/dist` para `backend/src/main/resources/static`.
4. No Eclipse, clique com o botao direito no projeto **backend** e selecione **Refresh (F5)**. Se o Eclipse nao reconhecer novos recursos, execute **Project > Clean** e selecione o projeto.
5. Verifique que o PostgreSQL esta funcionando e que o banco `koda` esta acessivel.

**Nenhuma alteracao de interface e necessaria.** Os arquivos gerados no diretorio `static` sao locais e ignorados pelo Git; o repositorio preserva o codigo-fonte do React.

## Toda vez que quiser abrir

1. Abra o **Eclipse**.
2. Execute `KodaApplication.java` com **Run As > Java Application**.
3. Abra **http://localhost:8080/** no Chrome.

Pronto: **uma unica aplicacao Java** entrega a interface e a API. Nao e necessario abrir o PowerShell, nem rodar `npm run dev` para essa demonstracao.

**Importante:** o React vai mostrar os jogos verdadeiros se o PostgreSQL estiver disponivel. Se o banco nao responder, a pagina pode abrir, mas o catalogo exibira erro de API.

## Quando atualizar a interface

Se mudar qualquer coisa em `frontend koda` (inclusive as capas), execute `PREPARAR-KODA-PARA-ECLIPSE.cmd` novamente, de `Refresh (F5)` no Eclipse e reinicie o Java. Sem isso, a porta 8080 continuara servindo o build anterior.

A forma de desenvolvimento continua disponivel, sem alteracoes: **React/Vite** em `http://localhost:5500` e **API** em `http://localhost:8080`, se executar os dois servidores separadamente.

## Acesso à interface e segurança

A configuração de `SecurityConfig.java` permite requisições GET à página inicial e aos arquivos estáticos necessários para servir o React pelo Spring Boot. As operações protegidas da API continuam sujeitas à autenticação JWT e às permissões de CLIENTE e ADMIN. O script de preparo copia apenas o build da interface para os recursos estáticos locais.

Após atualizar o código, gere novamente o build com `PREPARAR-KODA-PARA-ECLIPSE.cmd` e confira as telas na porta 8080. Para bancos existentes, verifique também as migrações [`sql/11_apelido_usuario.sql`](../sql/11_apelido_usuario.sql) e [`sql/12_capas_descricoes_jogos.sql`](../sql/12_capas_descricoes_jogos.sql). Os resultados de testes ficam no [plano de testes](plano-testes.md).
