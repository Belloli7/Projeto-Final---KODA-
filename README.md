<div align="center">

<img src="docs/imagens/koda-readme-banner.svg" alt="KODA — Sua próxima aventura começa aqui" width="100%" />

<br />

**Plataforma acadêmica de venda e gerenciamento de jogos digitais**

[![Estado](https://img.shields.io/badge/ESTADO-EM%20DESENVOLVIMENTO-a98aff?style=for-the-badge&labelColor=171529)](docs/planejamento.md)
[![Semestre](https://img.shields.io/badge/UNOESC-2026%2F02-e57bc7?style=for-the-badge&labelColor=171529)](docs/matriz-avaliacao.md)
[![Java](https://img.shields.io/badge/JAVA-17-a98aff?style=flat-square&labelColor=171529)](backend/)
[![Spring Boot](https://img.shields.io/badge/SPRING%20BOOT-3.5.6-a98aff?style=flat-square&labelColor=171529)](backend/pom.xml)
[![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-14%2B-e57bc7?style=flat-square&labelColor=171529)](sql/)

**Trabalho Final Integrado**  
Programação II · Engenharia de Software I · Banco de Dados II  
Ciência da Computação — Universidade do Oeste de Santa Catarina (UNOESC)  
Campus São Miguel do Oeste · 2026/02

[Visão geral](#visão-geral) · [Funcionalidades](#funcionalidades) · [Tecnologias](#tecnologias) · [Arquitetura](#arquitetura) · [Instalação](#instalação-e-execução) · [Documentação](#documentação-e-entregas) · [Equipe](#equipe)

</div>

---

## Visão geral

O **KODA** é uma plataforma acadêmica de **distribuição simulada de jogos digitais**. O sistema reúne um catálogo web React integrado à API Java e ao PostgreSQL, com operações de cadastro, autenticação, pedidos, pagamentos fictícios e biblioteca digital. O banco de dados também oferece relatórios, auditoria e procedimentos de recuperação.

O projeto foi idealizado como trabalho integrado de três disciplinas da Ciência da Computação na UNOESC. A aplicação usa **React, TypeScript, HTML e CSS** na interface, **Java com Spring Boot** na API e **PostgreSQL** para persistência, consultas, regras de integridade e auditoria.

> **Escopo acadêmico:** os jogos, licenças e pagamentos são fictícios. O KODA não processa cobranças reais, não coleta dados de cartão e ainda **não está pronto para uso em produção**.

### Funcionalidades do sistema

| Camada | Funcionalidades |
|---|---|
| React | Catálogo e detalhes de jogos, cadastro/login, edição de nome e nickname, carrinho, pedidos, boleto e PIX demonstrativos, cancelamento de pedidos ABERTOS, histórico, biblioteca e cadastro, edição e desativação de jogos por ADMIN. Registramos testes locais dos fluxos de compra e biblioteca em 09/11/2026; evidências antigas do catálogo não comprovam sozinhas as novas telas. |
| API Java / Spring Boot | Consulta, cadastro e edição de jogos, desativação lógica ADMIN, autenticação JWT, permissões CLIENTE/ADMIN, pedidos, cancelamento autenticado, pagamento simulado e biblioteca digital |
| PostgreSQL | Modelo relacional, relatórios com JOINs e VIEWs, auditoria, stored procedures, triggers, usuários e grupos, backup e restauração |

Conforme orientação da professora que recebemos em **05/11/2026**, a interface pode ser simples, com foco na implementação do backend. Consulte os [requisitos do sistema](docs/requisitos.md).

## Funcionalidades

### Requisitos funcionais

Os requisitos funcionais do KODA são:

| ID | Descrição |
|:---:|---|
| RF01 | Cadastro de clientes pela API, com hash BCrypt |
| RF02 | Autenticação JWT, controle de acesso por perfis e edição do próprio nome e nickname |
| RF03 | Catálogo API; pesquisa e filtros feitos no React |
| RF04 | Consulta de detalhes dos jogos pela API |
| RF05 | Registro de pedidos e itens de compra pela API |
| RF06 | Pagamento exclusivamente simulado pela API/SQL, com boleto ou PIX visual não pagável na interface |
| RF07 | Biblioteca vinculada à compra aprovada, consultada pela API |
| RF08 | Histórico de pedidos do cliente pela API |
| RF09 | Verificação de autorização de acesso para usuários ADMIN |
| RF10 | Relatórios gerenciais com JOINs e VIEWs no PostgreSQL |
| RF11 | Auditoria de pagamentos por trigger no PostgreSQL |
| RF12 | Backup e restauração por procedimentos técnicos do banco |
| RF13 | Cancelamento de pedido ABERTO do próprio cliente pela API e procedure |
| RF14 | Cadastro, consulta, edição e desativação lógica de jogos por usuários ADMIN |

Consulte [os requisitos do sistema](docs/requisitos.md) e a [matriz de avaliação das disciplinas](docs/matriz-avaliacao.md).

### Requisitos não funcionais

| ID | Descrição |
|:---:|---|
| RNF01 | Java 17+ com encapsulamento, herança e polimorfismo |
| RNF02 | Organização em camadas, convenções Java e JavaDoc |
| RNF03 | PostgreSQL normalizado, restrições, índices, views e SQL |
| RNF04 | Uso de transações, triggers e stored procedures |
| RNF05 | Senhas protegidas e credenciais fora do repositório |
| RNF06 | Permissões na API e roles/grupos no banco |
| RNF07 | Interface React com catálogo, busca, filtros, capas, estados de carregamento e erro e fluxos de conta/compra |
| RNF08 | Backup e restore documentados e reproduzíveis |
| RNF09 | GitHub e documentação consistente em Markdown |
| RNF10 | Evidências de POO, SQL e funcionalidades |
| RNF11 | Documentação técnica: requisitos, UML, modelo relacional, dicionário de dados, SQL e README |

### Regras de negócio centrais

1. Cada usuário deve ter um e-mail único, e sua senha deve ser armazenada de maneira segura.
2. Apenas jogos ativos podem ser comercializados.
3. Um pedido só pode ser confirmado se possuir itens; seu total deve corresponder à soma dos preços registrados.
4. Apenas pagamentos elegíveis podem ser aprovados. Uma aprovação não pode ser repetida indevidamente.
5. Uma compra aprovada deve liberar o jogo na biblioteca do cliente, sem duplicar registros.
6. O acesso a pedidos, biblioteca e administração depende do perfil e do usuário autenticado.

As regras de negócio são aplicadas pelos serviços Java e pelas rotinas SQL do PostgreSQL. Consulte a [especificação de requisitos e regras de negócio](docs/requisitos.md).

---

## Tecnologias

| Camada | Tecnologia | Uso no KODA |
|---|---|---|
| **Front-end** | React 19, TypeScript, Vite 8, HTML5, CSS3, JavaScript e Visual Studio Code (VS Code) | Catálogo, contas, carrinho, pedidos, pagamentos simulados e biblioteca conectados aos endpoints da API |
| **Back-end** | Java 17, Spring Boot 3.5.6, Eclipse IDE | Desenvolvimento, execução e testes da API Java e das regras de negócio |
| **Persistência** | Spring JDBC | Acesso aos dados PostgreSQL |
| **Banco de dados** | PostgreSQL 14+, SQL, PL/pgSQL, DBeaver | Modelagem, consultas SQL, testes, relatórios, permissões e rotinas |
| **Build** | Maven | Dependências e execução da aplicação Java |
| **Modelagem** | PlantUML, Mermaid e Visual Paradigm | Diagramas UML, modelagem de software e banco de dados |
| **Gestão** | Git e GitHub | Versionamento, colaboração e documentação |

Esta é a **stack da versão atual do repositório**, revisada em 11/11/2026. O Java 17 é a versão mínima configurada; também executamos localmente com Java 21.

## Arquitetura

O sistema utiliza uma arquitetura web em camadas. O navegador acessa a API via HTTP/JSON; a API concentra as regras do aplicativo e usa a camada de persistência para consultar e modificar o banco.

```mermaid
flowchart LR
    A["Navegador<br/>React, TypeScript e Vite"] -->|HTTP / JSON| B["API Java<br/>Spring Boot"]
    B --> C["Persistência<br/>Spring JDBC"]
    C --> D[("PostgreSQL")]
```

### Modelo de dados

O modelo relacional foi organizado em **9 tabelas e 48 colunas**, com chaves primárias, estrangeiras e restrições de integridade. A estrutura contempla contas, jogos, categorias, pedidos, pagamentos, biblioteca e auditoria.

```mermaid
erDiagram
    USUARIO ||--o{ PEDIDO : realiza
    USUARIO ||--o{ BIBLIOTECA : possui
    JOGO ||--o{ BIBLIOTECA : integra
    PEDIDO ||--o{ ITEM_PEDIDO : contem
    JOGO ||--o{ ITEM_PEDIDO : vendido_em
    PEDIDO ||--o| PAGAMENTO : recebe
    PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : gera
    JOGO ||--o{ JOGO_CATEGORIA : pertence
    CATEGORIA ||--o{ JOGO_CATEGORIA : agrupa
```

<details>
<summary><strong>Ver as tabelas e suas responsabilidades</strong></summary>

| Tabela | Responsabilidade |
|---|---|
| `usuario` | Armazena as contas e os perfis |
| `jogo` | Mantém catálogo, preço e situação do jogo |
| `categoria` | Organiza gêneros e categorias |
| `jogo_categoria` | Relaciona jogos e categorias |
| `pedido` | Registra a solicitação de compra e seu total |
| `item_pedido` | Mantém os jogos e os preços registrados no pedido |
| `pagamento` | Representa a tentativa de pagamento simulada |
| `biblioteca` | Relaciona usuários aos jogos adquiridos |
| `auditoria_pagamento` | Rastreia operações realizadas sobre pagamentos |

O modelo implementa **9 PKs, 9 FKs, 7 restrições UNIQUE e 10 CHECKs**, conforme a validação que documentamos. O pedido aberto pode existir sem itens, mas não deve ser aprovado enquanto estiver vazio.

</details>

Documentação detalhada: [modelo relacional e normalização](docs/modelo-relacional.md) · [dicionário de dados](docs/dicionario-de-dados.md) · [SQL de validação do esquema](sql/10_validar_modelo.sql).

---

## Estrutura do repositório

```text
Projeto-Final---KODA-/
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/java/br/edu/unoesc/koda/
│       │   ├── KodaApplication.java
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       ├── main/resources/
│       └── test/
├── frontend koda/            # Interface oficial React (Vite + TypeScript)
│   ├── package.json
│   ├── src/
│   └── public/
├── sql/
│   ├── 00_criar_banco.sql
│   ├── 01_tabelas.sql
│   ├── 02_indices.sql
│   ├── 03_dados_exemplo.sql
│   ├── 04_views.sql
│   ├── 05_triggers.sql
│   ├── 06_procedures.sql
│   ├── 07_permissoes.sql
│   ├── 08_relatorios.sql
│   ├── 09_testes.sql
│   ├── 10_validar_modelo.sql
│   ├── 11_apelido_usuario.sql
│   ├── 12_capas_descricoes_jogos.sql
│   ├── 13_admin_catalogo.sql
│   ├── 14_auditoria_privilegios.sql
│   └── 15_permissoes_api_pedidos.sql
├── scripts/
│   ├── backup.sh
│   └── restore.sh
├── docs/
│   ├── imagens/
│   │   └── koda-readme-banner.svg
│   ├── evidencias/BDII/
│   ├── artigo/
│   ├── uml/
│   ├── requisitos.md
│   ├── casos-de-uso.md
│   ├── matriz-avaliacao.md
│   ├── modelo-relacional.md
│   ├── dicionario-de-dados.md
│   ├── planejamento.md
│   ├── plano-testes.md
│   └── demais documentos de suporte
├── .env.example
├── .gitignore
└── README.md
```

## Instalação e execução

A execução local requer o **PostgreSQL** e o **Spring Boot**. Em desenvolvimento o frontend chama caminhos relativos `/api`, encaminhados pelo proxy do Vite em `localhost:5500` para o Spring Boot em `localhost:8080`. Quando compilado no backend, `/api` é servido na mesma origem. A interface React pode ser apresentada de duas formas: (a) **build estático servido pelo próprio Java em `http://localhost:8080/`**, após preparação inicial; ou (b) Vite em `http://localhost:5500/` para desenvolvimento. Demonstramos o catálogo na porta 8080 em 03/11/2026, com [captura](docs/evidencias/koda_1200_20.webp), e testes posteriores do frontend ampliado, incluindo compra, pagamento fictício e biblioteca, em 09/11/2026. A captura de 03/11 retrata uma etapa anterior do projeto.

### Pré-requisitos

- Java **17 ou superior**.
- Maven **3.9 ou superior**.
- PostgreSQL **14 ou superior**, com `psql` ou DBeaver.
- Node.js **20.19+ ou 22.12+** (ou versão mais recente compatível) com **npm**, para o frontend React com Vite 8.
- Acesso autorizado ao repositório privado.

### 1. Clonar o projeto

```bash
git clone https://github.com/Belloli7/Projeto-Final---KODA-.git
cd Projeto-Final---KODA-
```

### 2. Preparar o PostgreSQL

Em uma **instalação nova**, execute o script 00 para criar o banco e, dentro de `koda`, os scripts 01 a 08 e depois 11 a 16 (perfil, capas, ADMIN, auditoria, permissões de pedidos e edição). Os scripts 09 e 10 são de **testes e validação**. Para um banco existente, não recrie tabelas: aplique somente as migrações de 11 a 16 que ainda faltarem. Use `postgres` para administração/migrações e `koda_api` para executar o backend.

<details>
<summary><strong>Exibir todos os comandos de criação pelo psql</strong></summary>

```bash
psql -U postgres -d postgres -f sql/00_criar_banco.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/01_tabelas.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/02_indices.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/03_dados_exemplo.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/04_views.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/05_triggers.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/06_procedures.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/07_permissoes.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/11_apelido_usuario.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/12_capas_descricoes_jogos.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/13_admin_catalogo.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/14_auditoria_privilegios.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/15_permissoes_api_pedidos.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/16_edicao_jogos.sql
```

</details>

**Usando DBeaver:** podemos executar cada script pelo cliente SQL. Consulte o [guia com instruções de execução](docs/execucao-dbeaver.md), com atenção ao banco selecionado e ao uso de `Alt+X` / `Ctrl+Enter`.

**Permissões e migrações:** o script [14](sql/14_auditoria_privilegios.sql) protege a auditoria; o [15](sql/15_permissoes_api_pedidos.sql) autoriza a API a atualizar somente o total do pedido; e o [16](sql/16_edicao_jogos.sql) permite editar os campos do jogo e substituir vínculos de categoria, sem autorizar alterações diretas dos estados de pedidos e pagamentos. Os scripts precisam ser executados por um administrador em bancos existentes que ainda não receberam essas migrações; já foram aplicados e validados no banco local da equipe. As credenciais são locais e não devem ser publicadas.

**Demonstração ADMIN:** o cadastro público cria somente contas `CLIENTE`. Um responsável autorizado deve atribuir `ADMIN` a uma **conta fictícia de teste sob seu controle** diretamente no PostgreSQL e fazer logout/login para renovar o JWT; veja a [regra de negócio RN12](docs/requisitos.md). Para um ambiente local de teste, um exemplo é `UPDATE public.usuario SET perfil = 'ADMIN' WHERE LOWER(email) = LOWER('email-da-conta-de-teste@exemplo.com');` executado por conexão administrativa (não pelo usuário `koda_api`). Não inclua e-mails pessoais nem senhas nos scripts versionados.

Para conferir o modelo sem alterá-lo, use [10_validar_modelo.sql](sql/10_validar_modelo.sql), conectado ao banco `koda`. O [plano de testes](docs/plano-testes.md) registra os resultados de validação local.

### 3. Iniciar a API Spring Boot

Configure as variáveis de ambiente indicadas em [`.env.example`](.env.example) e **`JWT_SECRET`**, que deve ser uma chave própria codificada em Base64, correspondente a **32 bytes**. No Eclipse, execute `KodaApplication.java` com as variáveis configuradas no ambiente de execução. Um exemplo alternativo de sessão de terminal Unix/macOS:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=koda
export DB_USER=koda_api
export DB_PASSWORD="senha_local_do_koda_api"
# Também defina JWT_SECRET com uma chave local segura de 32 bytes em Base64.

cd backend
mvn spring-boot:run
```

No Eclipse, configure `DB_USER=koda_api`, `DB_PASSWORD` e `JWT_SECRET` em **Run Configurations → KodaApplication → Environment**. Reserve `postgres` para a administração do DBeaver; não use o superusuário como conta da API. No PowerShell, as variáveis podem ser definidas com `$env:DB_HOST="localhost"` e assim por diante. Nunca publique senhas ou chaves no Git.

**Endpoints principais da API:**

| Método | Caminho | Propósito |
|---|---|---|
| `GET` | `/api/health` | Verificar o estado básico da API |
| `GET` | `/api/jogos` | Listar jogos a partir do banco |
| `GET` | `/api/jogos/{id}` | Consultar detalhes de um jogo |
| `POST` | `/api/usuarios` | Cadastrar cliente |
| `POST` | `/api/usuarios/login` | Autenticar e obter token JWT |
| `GET` | `/api/usuarios/me` | Consultar usuário autenticado |
| `PATCH` | `/api/usuarios/me` | Editar o próprio nome e nickname |
| `GET` | `/api/pedidos` | Consultar pedidos do cliente |
| `POST` | `/api/pedidos` | Criar pedido para os jogos selecionados |
| `POST` | `/api/pedidos/{pedidoId}/pagamento` | Simular pagamento |
| `GET` | `/api/biblioteca` | Consultar jogos adquiridos |
| `POST` | `/api/pedidos/{id}/cancelar` | Cancelar pedido aberto do titular |
| `GET` | `/api/admin/status` | Verificar acesso do perfil ADMIN |
| `GET` | `/api/admin/categorias` | Consultar categorias para gestão ADMIN |
| `POST` | `/api/admin/jogos` | Cadastrar jogo como ADMIN |
| `PUT` | `/api/admin/jogos/{id}` | Editar jogo como ADMIN |
| `DELETE` | `/api/admin/jogos/{id}` | Desativar jogo logicamente como ADMIN |

As rotas de cadastro, login e catálogo são públicas; as demais exigem autenticação JWT e as permissões previstas em `SecurityConfig.java`. A API usa, por padrão, `http://localhost:8080`. As consultas de jogos precisam de uma conexão PostgreSQL válida.

### 4. Abrir a interface React

**Modo recomendado para demonstrar pelo Eclipse (sem PowerShell a cada uso):** na primeira preparação após atualizar os arquivos do GitHub, execute o arquivo [`PREPARAR-KODA-PARA-ECLIPSE.cmd`](PREPARAR-KODA-PARA-ECLIPSE.cmd) na raiz do projeto. Ele instala dependências se preciso, compila o React e copia `dist/` para recursos estáticos do Spring Boot. Em seguida, no Eclipse, atualize o projeto com **F5**, execute `KodaApplication.java` e abra **http://localhost:8080/**. É preciso manter o PostgreSQL funcionando. Após alterar o React ou suas capas, execute novamente o preparo. Consulte o [passo a passo](docs/abrir-interface-pelo-eclipse.md). Conseguimos abrir a página com esse procedimento em nosso ambiente Windows; não houve uma nova execução em outro computador.

**Alternativa para desenvolvimento com Vite (porta 5500):** com PostgreSQL e Spring Boot ativos, execute:

```powershell
cd "frontend koda"
npm.cmd ci
npm.cmd run dev -- --port 5500 --strictPort
```

No macOS/Linux, use `npm ci` e `npm run dev -- --port 5500 --strictPort` (sem `.cmd`). Depois, abra **http://localhost:5500/**.

**Por que a porta 5500?** O Vite está configurado em `frontend koda/vite.config.ts` para iniciar na porta **5500** e encaminhar as chamadas relativas `/api` para `http://localhost:8080` via proxy de desenvolvimento. Por exemplo, o navegador acessa `/api/jogos` na origem do frontend e o Vite repassa a chamada ao Spring Boot. Quando servido pelo Java na porta 8080, não é preciso esse proxy.

**Conferência da integração:** acesse **http://localhost:8080/api/jogos** e compare os dados da API com o catálogo. As [capturas de 03/11/2026](docs/evidencias/KODA-integracao-react-postgresql.webp) e [a imagem dos seis jogos](docs/evidencias/koda_1200_20.webp) representam a **versão anterior** do site. As seis capas iniciais são arquivos `.jpeg` em [`frontend koda/public/capas/`](frontend%20koda/public/capas/) e seus caminhos ficam no banco em `jogo.imagem_url`. Desde 16/11, [`catalogoVisual.ts`](frontend%20koda/src/catalogoVisual.ts) **não substitui** títulos, descrições, categorias ou imagens vindos da API, para que as edições apareçam no catálogo. Para bancos antigos, execute o [script SQL 12](sql/12_capas_descricoes_jogos.sql) para preparar capas e descrições.

**Falha de integração:** se a API falhar, o React exibe a mensagem **“API indisponível. Não foi possível carregar os jogos.”**. Confira PostgreSQL, API Java em `8080` e o modo de execução usado.

**Interface oficial:** a pasta [`frontend koda/`](frontend%20koda/) contém o React e as **seis capas JPEG já publicadas** em `public/capas/`. A interface inicial HTML/CSS/JS foi removida do repositório para manter uma única versão. O build gerado localmente em `backend/src/main/resources/static/` é ignorado pelo Git e deve ser recompilado após alterações na interface.

### 5. Backup e restauração

Há scripts de apoio em [`scripts/`](scripts/), e também documentamos a execução pelo DBeaver. A restauração **pode remover objetos no banco de destino**; execute apenas em ambiente separado e descartável. Veja [Backup e recuperação](docs/backup-restore.md) antes de realizar qualquer operação.

<details>
<summary><strong>Ver os scripts SQL e sua finalidade</strong></summary>

| Script | Objetivo |
|---|---|
| [`00_criar_banco.sql`](sql/00_criar_banco.sql) | Criar o banco de dados `koda` |
| [`01_tabelas.sql`](sql/01_tabelas.sql) | Tabelas, relacionamentos e constraints |
| [`02_indices.sql`](sql/02_indices.sql) | Índices |
| [`03_dados_exemplo.sql`](sql/03_dados_exemplo.sql) | Dados fictícios para o desenvolvimento |
| [`04_views.sql`](sql/04_views.sql) | Views gerenciais |
| [`05_triggers.sql`](sql/05_triggers.sql) | Gatilhos e auditoria |
| [`06_procedures.sql`](sql/06_procedures.sql) | Procedures de negócio |
| [`07_permissoes.sql`](sql/07_permissoes.sql) | Usuários, grupos e privilégios |
| [`08_relatorios.sql`](sql/08_relatorios.sql) | Consultas e relatórios |
| [`09_testes.sql`](sql/09_testes.sql) | Cenários de testes SQL |
| [`10_validar_modelo.sql`](sql/10_validar_modelo.sql) | Verificação física do modelo instalado (somente leitura) |
| [`11_apelido_usuario.sql`](sql/11_apelido_usuario.sql) | Migração compatível do apelido e permissões de edição de perfil |
| [`12_capas_descricoes_jogos.sql`](sql/12_capas_descricoes_jogos.sql) | Atualizar descrições e caminhos das seis capas no PostgreSQL |
| [`13_admin_catalogo.sql`](sql/13_admin_catalogo.sql) | Autorizar cadastro/desativação de jogos pelo ADMIN |
| [`14_auditoria_privilegios.sql`](sql/14_auditoria_privilegios.sql) | Proteger a trigger de auditoria sem conceder INSERT direto à API |
| [`15_permissoes_api_pedidos.sql`](sql/15_permissoes_api_pedidos.sql) | Permitir que a API atualize apenas `pedido.valor_total` ao criar pedidos |
| [`16_edicao_jogos.sql`](sql/16_edicao_jogos.sql) | Autorizar edição de campos de jogos e substituição de categoria pelo ADMIN |

</details>

---

## Documentação e entregas

A documentação, os testes e as evidências ficam disponíveis nos arquivos abaixo. O acompanhamento dos critérios das três disciplinas está na [matriz de avaliação](docs/matriz-avaliacao.md), e os resultados de execução no [plano de testes](docs/plano-testes.md). A última suíte Maven registrada, de 16/11/2026, teve **24 testes aprovados, sem falhas nem erros**.

| Área | Arquivos principais |
|---|---|
| **Artigo acadêmico** | [Artigo KODA](docs/artigo/ARTIGO-KODA.md) |
| **Programação II** | [Backend Java](backend/) · [Testes JUnit](backend/src/test/java/) · [JavaDoc](backend/docs/javadoc/index.html) · [Evidências](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| **Engenharia de Software I** | [Requisitos](docs/requisitos.md) · [Casos de uso](docs/casos-de-uso.md) · [Diagramas UML](docs/uml/) · [Planejamento](docs/planejamento.md) |
| **Banco de Dados II** | [Modelo relacional](docs/modelo-relacional.md) · [Dicionário de dados](docs/dicionario-de-dados.md) · [Scripts SQL](sql/) · [Backup e restauração](docs/backup-restore.md) · [Evidências](docs/evidencias/BDII/README.md) |

A equipe ainda confirmará com os professores se o artigo precisa constar integralmente neste README e qual modelo UNOESC/ABNT deve ser utilizado. O artigo e sua formatação não foram alterados nesta reorganização.

## Segurança e limitações

O KODA é um projeto acadêmico com autenticação JWT, proteção de senhas por BCrypt e controle de acesso por perfis CLIENTE/ADMIN. As políticas de privilégios do PostgreSQL, os testes de autorização e a organização das credenciais estão documentados nos materiais técnicos. A aplicação deve ser submetida a verificações adicionais de segurança antes de qualquer utilização em produção.

Não devem ser enviados ao repositório senhas, arquivos `.env` reais, dados de cartão, backups contendo informações privadas ou outras credenciais. Consulte a [política de acesso](docs/politicas-de-acesso.md) e os arquivos de exemplo de configuração.

## Equipe

| Integrante | Responsabilidades no projeto |
|---|---|
| Gabriel Klein | Frontend React e backend |
| Pedro Belloli | Banco de dados PostgreSQL e backend |
| Alex De Bortoli | Artigo acadêmico, diagramas UML e README |
| Guilherme Bertol | Artigo acadêmico, diagramas UML e README |

A divisão de responsabilidades e o planejamento das atividades da equipe estão documentados no arquivo [Planejamento de atividades](docs/planejamento.md), juntamente com o acompanhamento das tarefas e das entregas realizadas.

---

<div align="center">

**KODA** · Trabalho Final Integrado · Ciência da Computação  
UNOESC — São Miguel do Oeste · 2026/02

</div>
