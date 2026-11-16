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

## Acompanhamento do projeto

**Revisão integrada de 11/11/2026:** os requisitos RF01–RF14, RNF01–RNF11 e RN01–RN13 foram confrontados com React, Java/Spring Boot, PostgreSQL e os cinco diagramas UML. Demonstramos localmente login ADMIN/CLIENTE, compra simulada e biblioteca, migrações 14/15 e auditoria do pagamento 15 sob `koda_api`. A suíte Java foi executada localmente com **20 testes, 0 falhas e 0 erros**, e o JavaDoc atualizado está publicado. A conferência local do modelo atual confirmou **9 tabelas e 48 colunas**. Publicamos **oito capturas atuais da interface**, além das evidências de API e banco já disponíveis. Como aperfeiçoamentos, podemos acrescentar logs específicos de alguns cenários negativos integrados; para a entrega, permanecem o artigo UNOESC/ABNT e as apresentações individuais. A revisão não substitui a avaliação dos professores nem constituiu execução independente dos testes.

A **[matriz de avaliação](docs/matriz-avaliacao.md)** é o único painel atualizado de progresso dos critérios de **Programação II, Engenharia de Software I e Banco de Dados II**, incluindo o checklist final e as pendências da entrega. O README apresenta o projeto e aponta para seus materiais, sem reproduzir tabelas de status.

**Capturas atuais da interface (11/11/2026):** [galeria com oito telas do KODA](docs/evidencias/koda-interface-2026-11-11/README.md) — catálogo, pedidos, carrinho, boleto e PIX demonstrativos, pagamento, biblioteca e painel ADMIN.

**Documentação e comprovações:** [código e testes Java](backend/) · [documentação JavaDoc](backend/docs/javadoc/index.html) · [requisitos](docs/requisitos.md) · [UML](docs/uml/) · [scripts SQL](sql/) · [planejamento](docs/planejamento.md) · [plano de testes](docs/plano-testes.md) · [evidências de BDII](docs/evidencias/BDII/README.md) · [evidências das funcionalidades extras](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) · [captura da integração React–Java–PostgreSQL](docs/evidencias/KODA-integracao-react-postgresql.webp).

As capturas demonstram resultados dos nossos testes locais; nenhuma nota docente é inferida dessas evidências.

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
| RF13 (ampliação) | Cancelamento de pedido ABERTO do próprio cliente pela API e procedure |
| RF14 (ampliação) | Cadastro, consulta, edição e desativação lógica de jogos por usuários ADMIN |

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

## Interface React atual — 11/11/2026

As interfaces para **RF01–RF09** incluem cadastro, login JWT, catálogo, detalhes, carrinho sem repetições, pedidos, confirmação **exclusivamente simulada** por boleto ou PIX visual, histórico, biblioteca e autorização ADMIN. As extensões **RF13 e RF14** acrescentam cancelamento de pedido aberto e gestão do catálogo pelo ADMIN. A API Spring Boot continua responsável pelas validações e regras de acesso; o token JWT permanece apenas na memória da página (é necessário entrar novamente ao atualizar o navegador).

Os requisitos **RF10–RF12** são técnicos do banco PostgreSQL: relatórios SQL/VIEWs, auditoria por trigger e backup/restore. Não existem endpoints administrativos correspondentes no backend; por isso, não foram adicionadas telas ou botões de administração de banco ao site.

**Pagamento demonstrativo:** para um pedido `ABERTO`, o cliente escolhe **Boleto demonstrativo** (imprimível, sem linha digitável) ou **PIX simulado** (QR decorativo não escaneável, sem leitura pelo celular ou chave PIX). Nenhum deles é pagável; ao clicar em **Simular pagamento**, ambos usam `POST /api/pedidos/{id}/pagamento`, que confirma apenas uma compra fictícia. A API e o PostgreSQL registram `SIMULADO`, não uma modalidade bancária.

**Validação atualizada (11/11/2026):** confirmamos login ADMIN e CLIENTE, pedido pago, jogos na Biblioteca e auditoria do pagamento 15 com eventos `INSERT/PENDENTE` e `UPDATE/PENDENTE → APROVADO` sob `usuario_banco=koda_api`. A migração 15 retornou `true, true, true, false, true, true` nas seis verificações. A [galeria atual da interface](docs/evidencias/koda-interface-2026-11-11/README.md) já inclui histórico de pedidos, carrinho, pagamento simulado e biblioteca. Esses resultados correspondem aos nossos testes locais; não houve reexecução independente em outro ambiente.

## Cancelamento de pedidos e gestão ADMIN (extensões RF13–RF14)

- **Cliente:** em **Meus pedidos**, pode clicar em **Cancelar pedido** somente quando o pedido estiver `ABERTO`. A rota autenticada `POST /api/pedidos/{id}/cancelar` valida o dono do pedido por JWT e chama `sp_cancelar_pedido`. A compra `PAGO` não pode ser cancelada nem estornada.
- **Administrador:** entrando com uma conta de perfil `ADMIN`, acessa **Admin** para consultar categorias, **adicionar, editar e remover jogos do catálogo**. As rotas `GET /api/admin/categorias`, `POST /api/admin/jogos`, `PUT /api/admin/jogos/{id}` e `DELETE /api/admin/jogos/{id}` exigem JWT ADMIN. Remover é desativar (`jogo.ativo=FALSE`), preservando pedidos e bibliotecas antigas. A criação usa categoria SQL existente e imagem local já disponível ou URL HTTPS; **não há upload de capa pelo navegador; a edição permite alterar o caminho/URL da imagem e os demais campos**.
- **Permissões SQL:** após [`sql/07_permissoes.sql`](sql/07_permissoes.sql), execute [`sql/13_admin_catalogo.sql`](sql/13_admin_catalogo.sql) para cadastrar/desativar jogos e [`sql/16_edicao_jogos.sql`](sql/16_edicao_jogos.sql) para editar título, descrição, preço, imagem e categoria. O script 16 é repetível e deve ser aplicado no banco existente **antes de usar Editar**. Ele concede UPDATE somente nos campos editáveis de `jogo` e DELETE em `jogo_categoria` (para substituir vínculos); não concede escrita direta nos status de pedidos/pagamentos. Preços históricos permanecem em `item_pedido.preco_unitario`.
- **Correção da auditoria:** em instalações existentes, aplique [`sql/14_auditoria_privilegios.sql`](sql/14_auditoria_privilegios.sql) como administrador no banco `koda`. A função passa a usar `SECURITY DEFINER` e caminho de busca restrito, sem conceder `INSERT` direto em `auditoria_pagamento` à API. **Aplicada e testada em nosso banco local em 11/11/2026**; outras instalações ainda precisam aplicar a migração, quando necessário.
- **Conta ADMIN para demonstração:** o cadastro do site cria somente `CLIENTE`. Usando DBeaver, conectado ao banco de teste `koda` com uma conta administrativa, identifique **sua própria conta de teste** por `SELECT id, nome, email, perfil FROM public.usuario;` e atribua `ADMIN` com `UPDATE public.usuario SET perfil = 'ADMIN' WHERE LOWER(email) = LOWER('email-da-conta-de-teste@exemplo.com') RETURNING id, nome, email, perfil;`. Faça `COMMIT` se necessário, saia do site e entre novamente com a mesma senha: o JWT será recriado com perfil ADMIN. **Nunca inclua e-mails pessoais nem senhas nos scripts do GitHub.** Essa operação é de configuração do ambiente de teste, não uma funcionalidade pública do sistema.
- **Situação dos nossos testes locais:** confirmamos o funcionamento de PIX demonstrativo, cancelamento de pedidos e cadastro/desativação de jogos no painel ADMIN. Publicamos [oito capturas atuais da interface](docs/evidencias/koda-interface-2026-11-11/README.md), incluindo PIX, pedidos e área administrativa. Essas imagens mostram as telas, mas não substituem logs específicos das respostas da API ou dos cenários negativos adicionais. Já registramos testes de rejeição e autorização em outras [evidências](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md). Para novos testes, use apenas jogos fictícios e preserve os seis jogos originais.
- **Validação da edição ADMIN em 16/11/2026:** depois de aplicar o [script 16](sql/16_edicao_jogos.sql), a equipe confirmou no DBeaver **seis permissões `true`** e conseguiu **salvar uma alteração de preço no painel ADMIN**. Antes de aplicar as permissões, o formulário apresentava `Internal Server Error`. O êxito posterior foi informado pela equipe, mas não há captura de sucesso nem consulta SQL antes/depois anexada ao GitHub. Permanecem sem resultado documentado os testes integrados adicionais de título, descrição, categoria, imagem e bloqueios negativos; os quatro testes JUnit acrescentados à edição **passaram em 16/11/2026**: a suíte Maven executada no Eclipse terminou com **24 testes, 0 falhas, 0 erros, 0 ignorados, `BUILD SUCCESS`**. O JavaDoc **foi gerado com `BUILD SUCCESS` pelo Eclipse em 16/11/2026, às 12h26**, mas os HTML novos **ainda precisam ser copiados para `backend/docs/javadoc/` e enviados ao GitHub**. Os **20 testes Maven aprovados em 11/11/2026** são históricos.
- **Preço mínimo para novos jogos ADMIN:** o formulário e o `JogoService` exigem preço de **R$ 0,01 a R$ 99.999.999,99**, com no máximo duas casas decimais. Jogos a R$ 0,00 não podem ser cadastrados pela API, pois a rotina de pagamento simulado exige pedido com valor positivo. Esta regra não muda registros já existentes nem requer migração SQL; o banco mantém seu `CHECK (preco >= 0)` original, e a validação mais restritiva ocorre no backend.
- **Documentação:** [RF13 e RF14](docs/requisitos.md), [UC13 e UC14](docs/casos-de-uso.md). A implementação foi adicionada em 10/11/2026; **o JavaDoc atualizado já foi regenerado e publicado, e as capturas atuais estão disponíveis; podemos complementar a cobertura de cenários negativos integrados se necessário**, pois classes e métodos Java públicos foram acrescentados.

## Meu perfil — nome e nickname editáveis

Qualquer usuário que se cadastrar ou entrar com uma conta existente (CLIENTE ou ADMIN) pode acessar **Meu perfil** para editar **seu próprio nome de cadastro** (de 2 a 120 caracteres) e seu **apelido (nickname)** opcional (de 3 a 32 caracteres). Por exemplo: nome **João**, nickname **PedrinhoMatadordePorco**. O apelido aparece no cabeçalho, ou o nome quando o apelido estiver vazio. Ambos os valores são persistidos no PostgreSQL e reaparecem após novo login.

- `GET /api/usuarios/me`: consulta os dados da conta identificada pelo JWT, sem expor senha.
- `PATCH /api/usuarios/me`: altera nome e apelido **somente da própria conta**, com JSON `{"nome":"João Pedro","apelido":"PedrinhoMatadordePorco"}`. Enviar apelido vazio restaura a exibição do nome. Requisições antigas contendo apenas `apelido` continuam aceitas.
- O e-mail, o hash da senha, o ID e o perfil CLIENTE/ADMIN **não podem ser alterados por essa operação**. Não existe edição de outras contas.

**Bancos existentes:** execute [`sql/11_apelido_usuario.sql`](sql/11_apelido_usuario.sql) no banco `koda` com uma conexão administrativa, **mesmo se você já adicionou a coluna manualmente**. Para bancos criados do zero, `sql/01_tabelas.sql` já inclui a coluna `apelido`; o script 11 continua seguro e garante as permissões adicionais após o script 07. O script é repetível: preserva contas e pedidos e concede `UPDATE (nome, apelido)` ao grupo `koda_operacao`, caso ele exista. Não é necessário executar nada para cada novo cliente. O modelo contém 9 tabelas e **48 colunas, conferidas no banco local após a migração**. Os nove testes físicos registrados em 20/10/2026 (47 colunas) permanecem como histórico daquela versão; a conferência atual de 48 colunas não deve ser confundida com uma nova execução documentada de todos os nove testes do verificador.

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
```

</details>

**Usando DBeaver:** podemos executar cada script pelo cliente SQL. Consulte o [guia com instruções de execução](docs/execucao-dbeaver.md), com atenção ao banco selecionado e ao uso de `Alt+X` / `Ctrl+Enter`.

**Permissões:** o backend com `koda_api` precisa de `UPDATE (valor_total)` em `pedido`. O script [15](sql/15_permissoes_api_pedidos.sql) corrige esse privilégio em bases existentes sem permitir alteração direta do status. A migração [14](sql/14_auditoria_privilegios.sql) protege a auditoria sem conceder INSERT direto ao usuário da API. **Já aplicamos e validamos ambas em nosso banco local em 11/11/2026**, mas não são aplicadas automaticamente em outros ambientes. As senhas de roles PostgreSQL são locais, nunca versionadas.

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

As rotas de cadastro, login e catálogo são públicas; as demais exigem autenticação JWT e as permissões previstas em `SecurityConfig.java`. A API usa, por padrão, `http://localhost:8080`. As consultas de jogos precisam de uma conexão PostgreSQL válida.

### 4. Abrir a interface React (interface do Gabriel)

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

Segundo o comunicado do professor de Banco de Dados II, o **artigo final deve constar no README do repositório em Markdown**, seguindo o modelo de artigo UNOESC e as orientações metodológicas aplicáveis. Este README **ainda é a documentação técnica e o índice das evidências, não o artigo final completo**. O texto acadêmico, especialmente resultados, discussões, conclusões e referências, deve ser consolidado com a equipe antes da entrega, incluindo telas, scripts, modelo relacional, UML, relatórios e dicionário. Veja [roteiro do artigo](docs/artigo/roteiro-artigo.md).

### Engenharia de Software I

| Documento | Material |
|---|---|
| Requisitos funcionais e não funcionais | [Especificação](docs/requisitos.md) |
| Casos de uso | [Descrições UC01–UC14](docs/casos-de-uso.md) · [Diagrama SVG](docs/imagens/casos-de-uso-koda.svg) · [PlantUML](docs/uml/casos-de-uso.puml) |
| Diagrama de classes | [Visualização SVG](docs/imagens/koda-diagrama-de-classes.svg) · [Fonte](docs/uml/classes.puml) · [Análise](docs/diagrama-classes.md) |
| Diagrama de sequência | [Visualização SVG](docs/imagens/koda-diagrama-de-sequencia.svg) · [Fonte](docs/uml/sequencia.puml) · [Análise](docs/diagrama-sequencia.md) |
| Diagrama de atividades | [Visualização SVG](docs/imagens/koda-diagrama-de-atividades.svg) · [Fonte](docs/uml/atividades.puml) · [Análise](docs/diagrama-atividades.md) |
| Diagrama de estados | [Visualização SVG](docs/imagens/koda-diagrama-de-estados.svg) · [Fonte](docs/uml/estados.puml) · [Análise](docs/diagrama-estados.md) |
| Planejamento e metodologia | [Plano de atividades](docs/planejamento.md) · [Quadro Kanban](docs/kanban.md) |

<details>
<summary><strong>Visualizar o diagrama de classes</strong></summary>

<br />

![Diagrama de classes do KODA](docs/imagens/koda-diagrama-de-classes.svg)

</details>

### Banco de Dados II

| Entrega | Arquivos e comprovações |
|---|---|
| Modelo lógico e normalização | [Modelo relacional](docs/modelo-relacional.md) · [Validação](sql/10_validar_modelo.sql) |
| Dicionário de dados | [Dicionário com as 48 colunas](docs/dicionario-de-dados.md) |
| Base de dados, índices, views e constraints | [Scripts SQL](sql/) |
| Relatórios com JOINs e VIEWs | [Consultas e documentação](docs/relatorios.md) |
| Duas triggers de integridade/auditoria | [SQL de triggers](sql/05_triggers.sql) |
| Duas stored procedures | [SQL de procedures](sql/06_procedures.sql) |
| Grupos, usuários e privilégios | [Política de acesso](docs/politicas-de-acesso.md) |
| Backup e restore | [Procedimentos](docs/backup-restore.md) |
| Testes e capturas | [Plano de testes](docs/plano-testes.md) · [Índice das 10 evidências](docs/evidencias/BDII/README.md) |

**Resumo dos nossos testes locais:** nove verificações físicas do modelo concluídas, três views conferidas, duas triggers e duas procedures testadas, três contas PostgreSQL autenticadas em testes de privilégio e backup restaurado em base separada. As evidências estão documentadas, mas o log integral de restauração ainda não foi localizado. Esse progresso não deve ser confundido com avaliação final da disciplina.

### Documentações e entrega integrada

A organização do trabalho segue os materiais já existentes, sem pastas adicionais por critério:

| Material | Onde consultar |
|---|---|
| **Progresso das três disciplinas e checklist final** | **[Matriz única de avaliação](docs/matriz-avaliacao.md)** |
| Código Java, POO, persistência e testes JUnit | [Backend](backend/) · [Testes JUnit](backend/src/test/java/) |
| JavaDoc | [Documentação gerada](backend/docs/javadoc/index.html) |
| Evidências das funcionalidades extras | [Dez prints em evidências](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| Banco de Dados II | [SQL](sql/) · [modelo relacional](docs/modelo-relacional.md) · [dez prints em evidências](docs/evidencias/BDII/README.md) |
| Engenharia de Software I | [Casos de uso](docs/casos-de-uso.md) · [diagramas UML](docs/uml/) · [planejamento](docs/planejamento.md) · [Kanban](docs/kanban.md) |
| Execuções e resultados de testes | [Plano de testes](docs/plano-testes.md) |
| Interface React e integração com PostgreSQL | [Frontend atual](frontend%20koda/) · [captura histórica do catálogo](docs/evidencias/KODA-integracao-react-postgresql.webp) · [capas atuais](frontend%20koda/public/capas/) · [guia de validação](frontend%20koda/README.md) |
| Modelo de negócio e artigo | [Requisitos](docs/requisitos.md) · [roteiro do artigo UNOESC/ABNT](docs/artigo/roteiro-artigo.md) |

O enunciado oficial também prevê apresentações orais e avaliações individuais. Seus status e o andamento de todas as demais tarefas ficam concentrados **somente na matriz**, sem checklists paralelos.

## Segurança e limitações

O KODA é um projeto acadêmico com autenticação JWT, proteção de senhas por BCrypt e controle de acesso por perfis CLIENTE/ADMIN. As políticas de privilégios do PostgreSQL, os testes de autorização e a organização das credenciais estão documentados nos materiais técnicos. A aplicação deve ser submetida a verificações adicionais de segurança antes de qualquer utilização em produção.

Não devem ser enviados ao repositório senhas, arquivos `.env` reais, dados de cartão, backups contendo informações privadas ou outras credenciais. Consulte a [política de acesso](docs/politicas-de-acesso.md) e os arquivos de exemplo de configuração.

## Planejamento e próximos passos

O método de trabalho, o quadro [Kanban de atividades](docs/kanban.md), o roteiro de apresentação e a convenção de commits estão em [planejamento de atividades](docs/planejamento.md). O **acompanhamento de status e o checklist final** ficam exclusivamente na [matriz de avaliação](docs/matriz-avaliacao.md).

A pasta [`docs/evidencias/`](docs/evidencias/) permanece dedicada a capturas e registros comprobatórios.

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
