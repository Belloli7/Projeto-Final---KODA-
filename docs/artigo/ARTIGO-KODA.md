# KODA: DESENVOLVIMENTO DE UMA PLATAFORMA ACADÊMICA PARA DISTRIBUIÇÃO SIMULADA DE JOGOS DIGITAIS

**Gabriel Klein; Pedro Belloli; Alex De Bortoli; Guilherme Bertol**  
Universidade do Oeste de Santa Catarina (UNOESC) — Campus São Miguel do Oeste  
Curso de Ciência da Computação  
Trabalho Final Integrado — Programação II, Engenharia de Software I e Banco de Dados II  
São Miguel do Oeste — SC, 2026

> **Documento complementar:** o relatório acadêmico principal do KODA está disponível no [README](../../README.md). Este artigo reúne a apresentação acadêmica do projeto e apêndices técnicos; os diagramas, as imagens e os arquivos de apoio citados encontram-se no próprio repositório.

## RESUMO

<p align="justify">Este artigo apresenta o desenvolvimento do KODA, uma plataforma acadêmica destinada à distribuição simulada de jogos digitais, construída como trabalho integrado das disciplinas de Programação II, Engenharia de Software I e Banco de Dados II, do curso de Ciência da Computação da Universidade do Oeste de Santa Catarina (UNOESC), Campus São Miguel do Oeste. O sistema foi desenvolvido com interface React e TypeScript, API em Java com Spring Boot e banco de dados PostgreSQL. A aplicação reúne catálogo de jogos, pesquisa, filtros, cadastro e autenticação de usuários, carrinho, criação e acompanhamento de pedidos, pagamento fictício e biblioteca digital. Também disponibiliza funções administrativas para cadastro, edição e desativação lógica de jogos. Na camada de banco de dados foram implementados modelo relacional, restrições de integridade, índices, visões, procedimentos armazenados, gatilhos, auditoria e perfis de acesso. A documentação contempla cinco diagramas UML e procedimentos de backup e restauração. Os resultados registrados incluem a execução local de 24 testes automatizados Java, sem falhas ou erros, a conferência local de um esquema com nove tabelas e 48 colunas, testes de permissões e auditoria, consultas gerenciais e restauração de backup em banco separado. Os nove testes de validação estrutural foram reexecutados em 20/11/2026 no esquema atual de nove tabelas e 48 colunas, sem divergências nos resultados conferidos. O pagamento é exclusivamente demonstrativo, sem cobrança financeira ou integração bancária. Conclui-se que o projeto integrou conceitos de programação orientada a objetos, engenharia de software e banco de dados em uma aplicação funcional em ambiente acadêmico, embora ainda existam limitações de segurança, cobertura de testes integrados e adequação para produção.</p>

**Palavras-chave:** desenvolvimento de software; Java; React; PostgreSQL; jogos digitais.

## ABSTRACT

<p align="justify">This article presents the development of KODA, an academic platform for the simulated distribution of digital games, created as an integrated project for the Programming II, Software Engineering I and Database II courses of the Computer Science program at the University of Western Santa Catarina (UNOESC), São Miguel do Oeste campus. The system was built with a React and TypeScript web interface, a Java and Spring Boot API, and a PostgreSQL database. Its features include a game catalog, search and filters, user registration and authentication, a shopping cart, orders, fictitious payment confirmation and a digital library. The platform also provides administrative functions for registering, editing and logically deactivating games. The database layer includes a relational model, integrity constraints, indexes, views, stored procedures, triggers, auditing and access profiles. The project documentation contains five UML diagrams and backup and restore procedures. The recorded results include 24 automated Java tests executed locally, with no failures or errors; a local check of a schema containing nine tables and 48 columns; access-control and auditing checks; management queries; and restoration of a backup to a separate database. The historical validation tests performed when the schema had 47 columns are distinguished from the later check of the 48-column version. Payment is demonstrative only and does not involve actual charges or banking integration. The project integrated object-oriented programming, software engineering and database concepts in an academic application, while retaining limitations related to security, integrated test coverage and production readiness.</p>

**Keywords:** software development; Java; React; PostgreSQL; digital games.

## 1 INTRODUÇÃO

<p align="justify">A distribuição digital de jogos envolve diferentes operações, como apresentação de produtos, consulta de informações, gerenciamento de contas, registro de compras e disponibilização dos itens adquiridos. Mesmo em uma aplicação de finalidade acadêmica, essas operações exigem integração entre interface, regras de negócio e armazenamento persistente, além de mecanismos para controlar o acesso e preservar a consistência das informações.</p>

<p align="justify">Nesse contexto, foi desenvolvido o KODA, uma plataforma acadêmica de distribuição simulada de jogos digitais. A proposta consiste em reunir, em uma única aplicação, um catálogo de jogos, funcionalidades de conta de usuário, carrinho, pedidos, confirmação fictícia de pagamento e biblioteca digital. O projeto também contempla uma área administrativa para gerenciamento do catálogo e uma estrutura de banco de dados voltada ao registro das operações e à geração de relatórios.</p>

<p align="justify">O problema que orientou o desenvolvimento foi a necessidade de construir uma aplicação integrada que demonstrasse, na prática, os conteúdos trabalhados em três disciplinas do curso de Ciência da Computação: Programação II, Engenharia de Software I e Banco de Dados II. Para isso, não bastava criar somente telas de navegação. Era necessário estabelecer comunicação entre o frontend e uma API, persistir os dados em um banco relacional e implementar regras para pedidos, pagamentos simulados, permissões e auditoria.</p>

<p align="justify">A justificativa do projeto está na possibilidade de aplicar os conteúdos das disciplinas em um sistema com diferentes camadas e responsabilidades. A implementação permite exercitar programação orientada a objetos, organização em camadas, autenticação, modelagem relacional, consultas SQL, transações, procedimentos armazenados, gatilhos e documentação por diagramas UML.</p>

<p align="justify">O objetivo geral é desenvolver e documentar uma plataforma acadêmica para distribuição simulada de jogos digitais, integrando interface web, API Java e banco de dados PostgreSQL. Como objetivos específicos, definiram-se: (a) implementar catálogo, cadastro e autenticação de usuários; (b) permitir criação, consulta e cancelamento de pedidos dentro das regras estabelecidas; (c) simular a confirmação de pagamento e liberar os jogos na biblioteca; (d) oferecer operações administrativas de gerenciamento do catálogo; (e) modelar e implementar a estrutura relacional; (f) criar relatórios, rotinas de integridade e auditoria; (g) definir perfis e privilégios de acesso; e (h) documentar a arquitetura, os fluxos e os testes realizados.</p>

<p align="justify">O escopo é acadêmico. Os jogos, as compras e os pagamentos são fictícios. O sistema não realiza cobranças reais, não coleta dados de cartão e não possui integração com bancos ou instituições de pagamento. Portanto, a aplicação não deve ser considerada pronta para uso em produção.</p>

### 1.1 Procedimentos metodológicos

<p align="justify">O desenvolvimento foi organizado em etapas: definição do escopo e dos requisitos; modelagem dos casos de uso, dos diagramas UML e do banco relacional; implementação da API Java/Spring Boot, da interface React/TypeScript e das rotinas PostgreSQL; integração entre as camadas; e registro dos testes e da documentação. As frentes de trabalho foram distribuídas entre os integrantes conforme as responsabilidades documentadas no <a href="../planejamento.md">planejamento do projeto</a>. A comunicação e o alinhamento ocorreram em grupo de WhatsApp, enquanto o GitHub foi utilizado para versionar o código e os documentos. O acompanhamento das tarefas está sintetizado em um Kanban documental, sem atribuir ao projeto sprints ou cerimônias que não foram registradas. A verificação reuniu testes Maven/JUnit, consultas e verificações PostgreSQL, cenários locais de integração e capturas, distinguindo resultados executados de evidências ainda não publicadas.</p>

## 2 MODELO DE NEGÓCIO E REQUISITOS DO SISTEMA

### 2.1 Proposta e atores

<p align="justify">O KODA funciona como uma plataforma de catálogo e aquisição simulada de jogos digitais. O visitante pode consultar o catálogo e criar uma conta. Após autenticação, o cliente pode selecionar jogos, criar pedidos, visualizar as opções demonstrativas de pagamento, confirmar uma simulação, consultar o histórico e acessar sua biblioteca. O administrador pode verificar sua autorização e gerenciar os jogos disponíveis.</p>

Foram definidos cinco atores na documentação de casos de uso:

- **Visitante:** consulta jogos disponíveis e realiza o cadastro de uma conta.
- **Cliente:** autentica-se, cria e cancela pedidos ainda abertos, simula pagamentos e consulta pedidos e biblioteca.
- **Administrador:** utiliza o perfil ADMIN para verificar a autorização e cadastrar, consultar, editar e desativar jogos.
- **Auditor técnico:** consulta os registros de auditoria e os relatórios autorizados no PostgreSQL.
- **Operador técnico:** realiza atividades de configuração de acesso, backup e restauração do banco de dados.

<p align="justify">O modelo não representa uma operação comercial real. Não há processamento financeiro, emissão de boleto bancário ou liquidação de PIX. A interface apresenta um boleto de demonstração e um QR Code ornamental de PIX, que não é escaneável. A confirmação é feita por um botão que chama a API de pagamento fictício.</p>

### 2.2 Requisitos funcionais

<p align="justify">O projeto documenta 14 requisitos funcionais. Os requisitos RF01 a RF12 compõem o escopo inicial, enquanto RF13 e RF14 ampliam as operações de cancelamento de pedidos e gerenciamento administrativo de jogos.</p>

| Requisito | Descrição implementada/documentada |
|---|---|
| RF01 | Cadastro de clientes pela API, com validação e senha protegida por BCrypt. |
| RF02 | Autenticação por e-mail e senha, emissão de JWT, autorização por perfil e edição do próprio nome e nickname. |
| RF03 | Consulta do catálogo pela API; pesquisa textual e filtros por categoria na interface React. |
| RF04 | Consulta dos detalhes de um jogo ativo. |
| RF05 | Criação de pedidos com jogos ativos, itens e cálculo do total. |
| RF06 | Pagamento fictício, confirmado manualmente pela API, sem cobrança real. |
| RF07 | Consulta da biblioteca de jogos adquiridos após a aprovação simulada. |
| RF08 | Consulta do histórico de pedidos do próprio cliente. |
| RF09 | Verificação de autorização administrativa na rota `GET /api/admin/status`. |
| RF10 | Relatórios gerenciais executados diretamente no PostgreSQL por SQL, DBeaver ou `psql`, com JOINs e VIEWs. |
| RF11 | Auditoria de inserções e alterações de status de pagamentos por trigger. |
| RF12 | Procedimentos documentados de backup e restauração do PostgreSQL. |
| RF13 | Cancelamento, pelo titular autenticado, de pedido que esteja no estado `ABERTO`. |
| RF14 | Cadastro, consulta, edição e desativação lógica de jogos por usuário ADMIN. |

<p align="justify">É importante distinguir RF09 e RF10: a verificação de acesso administrativo ocorre por endpoint da API; os relatórios gerenciais não possuem tela web nem endpoint REST. Eles são consultas SQL executadas diretamente no banco.</p>

<p align="justify">No RF14, o administrador pode alterar título, descrição, preço, imagem e categoria existente. A desativação é lógica, por meio do campo <code>jogo.ativo</code>, preservando registros históricos de pedidos e biblioteca. A edição atualiza os dados do jogo e seus vínculos de categoria, sem reescrever os preços históricos registrados nos itens de pedidos.</p>

### 2.3 Requisitos não funcionais e regras de negócio

<p align="justify">Entre os requisitos não funcionais estão o uso de Java 17 ou superior, organização do backend em camadas, documentação JavaDoc, PostgreSQL com restrições e índices, uso de transações e rotinas SQL, proteção de senhas, autenticação JWT, controle de acesso, interface React e versionamento do código no GitHub.</p>

<p align="justify">As principais regras de negócio determinam que cada usuário tenha e-mail único; apenas jogos ativos possam ser incluídos em pedidos; um pedido contenha ao menos um item e não repita o mesmo jogo; o valor total corresponda aos preços registrados nos itens; o pagamento só seja aprovado quando estiver pendente e o pedido aberto; a aprovação libere os jogos na biblioteca sem duplicidade; e o cancelamento seja permitido somente para pedidos abertos pertencentes ao cliente autenticado.</p>

<p align="justify">O cadastro público cria contas com perfil CLIENTE. A atribuição do perfil ADMIN depende de operação autorizada no PostgreSQL e de novo login para emissão de token com o perfil atualizado. Essa decisão evita que a própria tela pública permita a criação livre de administradores.</p>

## 3 TECNOLOGIAS E ARQUITETURA

### 3.1 Tecnologias utilizadas

A versão documentada do projeto utiliza as seguintes tecnologias:

| Camada | Tecnologia | Aplicação no KODA |
|---|---|---|
| Interface | React 19 e TypeScript | Componentes e lógica da interface web. |
| Ferramentas frontend | Vite 8, HTML5 e CSS3 | Desenvolvimento, compilação e apresentação da aplicação. |
| Backend | Java 17 e Spring Boot 3.5.6 | API HTTP, regras de negócio e organização em camadas. |
| Persistência | Spring JDBC | Comunicação entre a aplicação Java e o PostgreSQL. |
| Banco de dados | PostgreSQL 14 ou superior | Persistência, integridade, consultas, auditoria e rotinas SQL. |
| Gerenciamento | Maven | Dependências, compilação e execução dos testes Java. |
| Modelagem | PlantUML | Fontes editáveis dos diagramas UML. |
| Administração do banco | DBeaver e `psql` | Execução de scripts, consultas e verificações. |
| Versionamento | Git e GitHub | Histórico de código e documentação. |

<p align="justify">O projeto foi desenvolvido no contexto das ferramentas utilizadas pela equipe, com Eclipse IDE no backend e Visual Studio Code no frontend. A documentação registra Java 17 como versão mínima configurada e execução local também com Java 21. Como fontes técnicas de consulta, foram verificadas as documentações oficiais do React, do Java 17 (Oracle), do Spring Boot 3.5, do PostgreSQL e do Vite, indicadas nas referências. As versões efetivamente utilizadas pelo KODA são definidas nos arquivos de configuração do próprio repositório.</p>

### 3.2 Organização em camadas

<p align="justify">A arquitetura separa a interface, a API e a persistência. O navegador executa o frontend React, que envia requisições HTTP com dados JSON para a API Java. Os controllers recebem as requisições e encaminham as operações para os services, responsáveis pelas regras de negócio. Os repositories executam as operações de persistência por Spring JDBC. O PostgreSQL armazena os dados e executa rotinas próprias, como procedures e triggers.</p>

```mermaid
flowchart LR
    A[ navegador: React e TypeScript ] -->|HTTP / JSON| B[API Java: Spring Boot]
    B --> C[Services e Repositories: Spring JDBC]
    C --> D[(PostgreSQL)]
```

<p align="justify">Essa divisão evita concentrar toda a lógica na interface. A interface apresenta os dados e inicia as operações, enquanto as validações essenciais de autorização, titularidade, estado dos pedidos e confirmação do pagamento são realizadas no backend e no banco.</p>

### 3.3 Interface atual

<p align="justify">A interface React possui catálogo com capas, pesquisa, filtros por categoria e detalhes dos jogos. Também apresenta cadastro e login, edição do nome e nickname, carrinho, criação e acompanhamento de pedidos, boleto demonstrativo, PIX com QR Code não escaneável, confirmação fictícia de pagamento, histórico, biblioteca e área administrativa.</p>

<p align="justify">As funcionalidades de aplicação consomem a API Java/Spring Boot, que utiliza o PostgreSQL. A edição de perfil é feita pelo endpoint autenticado <code>PATCH /api/usuarios/me</code>, identificando o usuário pelo JWT. O cliente pode alterar somente seu próprio nome e apelido; essa operação não altera e-mail, senha ou perfil.</p>

<p align="justify">O boleto demonstrativo apresenta informações ilustrativas do pedido e pode ser impresso, mas não contém linha digitável ou código de barras bancário. A visualização não altera o estado do pedido. Da mesma forma, o QR Code do PIX é decorativo e não pode ser utilizado para pagamento. As duas opções acionam a mesma operação genérica de pagamento simulado somente após a confirmação pelo botão da interface.</p>

## 4 MODELAGEM E DIAGRAMAS UML

<p align="justify">A documentação do KODA apresenta cinco diagramas UML: casos de uso, sequência, atividades, estados e classes. Os arquivos SVG são acompanhados de fontes PlantUML editáveis no repositório.</p>

### 4.1 Diagrama de casos de uso

<p align="justify">O diagrama de casos de uso representa os cinco atores e os 14 casos de uso associados aos requisitos RF01 a RF14. Ele mostra as interações do visitante, cliente, administrador, auditor técnico e operador técnico com as funções da plataforma e com as operações técnicas do banco. Os relatórios, a auditoria e o backup são representados como atividades técnicas, não como telas públicas da aplicação.</p>

![Diagrama de casos de uso do KODA](../imagens/casos-de-uso-koda.svg)

**Figura 1 — Diagrama de casos de uso do KODA.** Fonte: elaborado pela equipe (2026).

### 4.2 Diagrama de sequência

<p align="justify">O diagrama de sequência representa especificamente a criação de um pedido e a confirmação posterior do pagamento simulado. O cliente envia <code>POST /api/pedidos</code> com o token JWT e os identificadores dos jogos. O backend valida os dados e registra o pedido e seus itens. Em uma segunda requisição HTTP, realizada separadamente, o cliente aciona a confirmação simulada por <code>POST /api/pedidos/{pedidoId}/pagamento</code>.</p>

<p align="justify">O fluxo envolve <code>PedidoController</code>, <code>PedidoService</code>, <code>PedidoRepository</code>, <code>PagamentoController</code>, <code>PagamentoService</code>, <code>PagamentoRepository</code> e PostgreSQL. Na confirmação, a procedure verifica os estados e os valores. As triggers registram a auditoria e liberam os jogos na biblioteca quando o pedido passa para <code>PAGO</code>. A visualização do boleto ou PIX não corresponde a uma requisição bancária nem a um estado próprio do pedido.</p>

![Diagrama de sequência do KODA](../imagens/koda-diagrama-de-sequencia.svg)

**Figura 2 — Diagrama de sequência da criação do pedido e pagamento simulado.** Fonte: elaborado pela equipe (2026).

### 4.3 Diagrama de atividades

<p align="justify">O diagrama de atividades apresenta o mesmo cenário de compra, organizado por raias de responsabilidade do cliente, backend Java e PostgreSQL. São representadas as validações de autenticação, jogos e dados, a criação do pedido, a requisição posterior de pagamento e as decisões de aprovação ou rejeição. Quando os estados, itens e valores são válidos, o pedido passa para <code>PAGO</code>; em caso de falha, a API retorna erro e a transação do pagamento é revertida.</p>

![Diagrama de atividades do KODA](../imagens/koda-diagrama-de-atividades.svg)

**Figura 3 — Diagrama de atividades da compra e do pagamento simulado.** Fonte: elaborado pela equipe (2026).

### 4.4 Diagrama de estados

<p align="justify">O diagrama de estados descreve o ciclo de vida do pedido. O estado inicial após a criação é <code>ABERTO</code>. A partir dele, o pedido pode passar para <code>PAGO</code>, após confirmação válida, ou para <code>CANCELADO</code>, quando o titular solicita o cancelamento permitido. Os estados finais não representam exclusão dos registros. Pedidos pagos não são cancelados nem estornados pelo fluxo implementado.</p>

![Diagrama de estados do KODA](../imagens/koda-diagrama-de-estados.svg)

**Figura 4 — Diagrama de estados do pedido.** Fonte: elaborado pela equipe (2026).

### 4.5 Diagrama de classes

<p align="justify">O diagrama de classes apresenta modelos de domínio e componentes principais do backend. A classe abstrata <code>Usuario</code> contém os atributos comuns e o método abstrato <code>getPerfil()</code>. <code>Cliente</code> e <code>Administrador</code> herdam de <code>Usuario</code> e sobrescrevem esse método, demonstrando herança e polimorfismo. Também aparecem as classes <code>Jogo</code>, <code>Pedido</code>, <code>ItemPedido</code> e <code>Pagamento</code>, além dos controllers, services e repositories envolvidos nas operações de catálogo, pedidos, cancelamento, pagamento e biblioteca.</p>

<p align="justify">A biblioteca é representada no PostgreSQL e acessada por service e repository; não existe uma classe de modelo Java denominada <code>Biblioteca</code>. As relações entre pedido, itens, jogos e pagamentos são representadas por identificadores e relações do banco, não por referências diretas obrigatórias entre objetos Java.</p>

![Diagrama de classes do KODA](../imagens/koda-diagrama-de-classes.svg)

**Figura 5 — Diagrama de classes do KODA.** Fonte: elaborado pela equipe (2026).

<p align="justify">A edição de perfil é um complemento funcional e não integra o cenário específico de criação e pagamento apresentado nos diagramas de sequência e atividades. O mesmo vale para cancelamento de pedidos e gerenciamento administrativo de jogos: são fluxos independentes.</p>

## 5 MODELAGEM DO BANCO DE DADOS

### 5.1 Modelo lógico relacional

<p align="justify">O banco de dados foi estruturado em nove tabelas: <code>usuario</code>, <code>jogo</code>, <code>categoria</code>, <code>jogo_categoria</code>, <code>pedido</code>, <code>item_pedido</code>, <code>pagamento</code>, <code>biblioteca</code> e <code>auditoria_pagamento</code>. O modelo utiliza chaves primárias, chaves estrangeiras, restrições de unicidade e verificações de domínio.</p>

<p align="justify">As principais relações são: um usuário pode realizar vários pedidos; um pedido possui itens; cada item referencia um jogo; jogos podem pertencer a categorias por meio da tabela associativa <code>jogo_categoria</code>; pagamentos estão associados a pedidos; a biblioteca relaciona usuários e jogos adquiridos; e a auditoria registra eventos referentes aos pagamentos.</p>

<p align="justify">A tabela <code>jogo_categoria</code> resolve o relacionamento muitos-para-muitos entre jogos e categorias. Sua chave primária é composta por <code>jogo_id</code> e <code>categoria_id</code>. A tabela <code>item_pedido</code> registra o preço unitário praticado na compra, preservando o valor histórico mesmo que o preço atual do jogo seja alterado posteriormente.</p>

<p align="justify">O diagrama da Figura 6 sintetiza as nove tabelas, seus atributos e relacionamentos, incluindo a coluna <code>usuario.apelido</code> incorporada à versão atual do esquema. A representação foi reproduzida do <a href="../modelo-relacional.md">modelo lógico relacional documentado</a>, que também apresenta a justificativa de normalização.</p>

```mermaid
erDiagram
    USUARIO ||--o{ PEDIDO : realiza
    USUARIO ||--o{ BIBLIOTECA : possui
    JOGO ||--o{ BIBLIOTECA : integra
    PEDIDO ||--o{ ITEM_PEDIDO : contem
    JOGO ||--o{ ITEM_PEDIDO : vendido_em
    PEDIDO ||--o| PAGAMENTO : recebe
    PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : gera
    JOGO ||--o{ JOGO_CATEGORIA : classifica
    CATEGORIA ||--o{ JOGO_CATEGORIA : agrupa

    USUARIO {
        bigint id PK
        varchar nome
        varchar apelido
        varchar email UK
        varchar senha_hash
        varchar perfil
        timestamptz criado_em
    }
    JOGO {
        bigint id PK
        varchar titulo
        varchar slug UK
        text descricao
        numeric preco
        text imagem_url
        boolean ativo
        timestamptz criado_em
    }
    CATEGORIA {
        bigint id PK
        varchar nome UK
        varchar slug UK
    }
    JOGO_CATEGORIA {
        bigint jogo_id PK,FK
        bigint categoria_id PK,FK
    }
    PEDIDO {
        bigint id PK
        bigint usuario_id FK
        varchar status
        numeric valor_total
        timestamptz criado_em
        timestamptz atualizado_em
    }
    ITEM_PEDIDO {
        bigint id PK
        bigint pedido_id FK
        bigint jogo_id FK
        numeric preco_unitario
    }
    PAGAMENTO {
        bigint id PK
        bigint pedido_id FK,UK
        varchar forma_pagamento
        numeric valor
        varchar status
        timestamptz criado_em
        timestamptz atualizado_em
    }
    BIBLIOTECA {
        bigint id PK
        bigint usuario_id FK
        bigint jogo_id FK
        timestamptz adquirido_em
    }
    AUDITORIA_PAGAMENTO {
        bigint id PK
        bigint pagamento_id FK
        varchar operacao
        varchar status_anterior
        varchar status_novo
        text usuario_banco
        timestamptz alterado_em
    }
```

**Figura 6 — Modelo lógico relacional do KODA (nove tabelas e 48 colunas).** Fonte: elaborado pela equipe (2026), com base em `docs/modelo-relacional.md`.

### 5.2 Normalização e integridade

<p align="justify">A documentação do modelo justifica a organização em Primeira, Segunda e Terceira Formas Normais. Os atributos de cada entidade ficam em suas respectivas tabelas; a associação entre jogos e categorias é separada; e os itens de pedido registram os jogos comprados sem repetir seus dados descritivos. As informações de usuário, jogo e categoria não são copiadas para as tabelas de transação.</p>

<p align="justify">Há valores consolidados, como <code>pedido.valor_total</code> e <code>pagamento.valor</code>, armazenados por conveniência operacional e auditoria. A procedure de confirmação compara esses valores com a soma dos preços dos itens antes de aprovar o pagamento. Essa redundância é documentada e validada no fluxo de confirmação. A biblioteca materializa os direitos de acesso aos jogos adquiridos.</p>

<p align="justify">As restrições incluem PKs, FKs, <code>UNIQUE</code> e <code>CHECK</code>. Entre as regras estão e-mail único, perfil limitado a CLIENTE ou ADMIN, estados válidos de pedido e pagamento, preço não negativo, unicidade de jogo por pedido e unicidade de jogo na biblioteca por usuário. As FKs utilizam <code>ON DELETE RESTRICT</code>, evitando a remoção de registros ainda referenciados.</p>

### 5.3 Evolução do esquema: 47 para 48 colunas

<p align="justify">A evolução do esquema ocorreu com a inclusão da coluna opcional <code>usuario.apelido VARCHAR(32)</code> para o nickname, elevando o banco a nove tabelas e <strong>48 colunas</strong>. Em <strong>20/11/2026</strong>, os nove testes de <code>sql/10_validar_modelo.sql</code> foram reexecutados no DBeaver sobre essa estrutura atual. Os testes 1–3 e 5–8 retornaram zero divergências; o teste 4 apresentou <code>OK</code> para 9 PK, 9 FK, 7 UNIQUE e 10 CHECK; e o teste 9 listou as dez expressões CHECK esperadas, conferidas com <code>sql/01_tabelas.sql</code>.</p>

### 5.4 Dicionário de dados

<p align="justify">O dicionário de dados descreve os 48 campos, seus tipos, nulidade, chaves, valores padrão e regras. Entre os principais elementos estão:</p>

| Tabela | Finalidade |
|---|---|
| `usuario` | Dados da conta, credenciais protegidas, perfil e nickname opcional. |
| `jogo` | Dados do catálogo, preço, imagem e situação ativa/inativa. |
| `categoria` | Categorias disponíveis para classificar jogos. |
| `jogo_categoria` | Associação entre jogos e categorias. |
| `pedido` | Identificação do comprador, estado, total e datas. |
| `item_pedido` | Jogos pertencentes a cada pedido e preços históricos. |
| `pagamento` | Registro do pagamento fictício e seu estado. |
| `biblioteca` | Jogos disponibilizados ao usuário após compra aprovada. |
| `auditoria_pagamento` | Eventos de inserção e alteração dos pagamentos. |

<p align="justify">O detalhamento completo dos <strong>48 campos</strong>, com seus tipos, nulidade, chaves, padrões e regras de integridade, está apresentado no <strong>Apêndice D</strong> deste artigo. A versão de referência permanece disponível no <a href="../dicionario-de-dados.md">dicionário de dados</a> do repositório.</p>

## 6 IMPLEMENTAÇÃO DO BANCO DE DADOS

### 6.1 Criação, índices e restrições

<p align="justify">A criação do banco está organizada em scripts SQL numerados. O script <code>00_criar_banco.sql</code> prepara a base; <code>01_tabelas.sql</code> cria as nove tabelas; <code>02_indices.sql</code> cria índices para apoiar consultas; e <code>03_dados_exemplo.sql</code> insere dados fictícios para demonstração.</p>

<p align="justify">Os índices contemplam, entre outros, jogos ativos por título, pedidos por usuário e data, pedidos por estado e data, itens por jogo, categorias associadas e registros de auditoria por data. As restrições de integridade são definidas junto às tabelas, incluindo chaves primárias e estrangeiras, unicidade e verificações de valores permitidos.</p>

<p align="justify">Os <strong>scripts completos de criação da base, das nove tabelas e dos índices complementares</strong> estão reproduzidos no <strong>Apêndice B</strong>, conforme os arquivos versionados <code>00_criar_banco.sql</code>, <code>01_tabelas.sql</code> e <code>02_indices.sql</code>. O comando de criação da base deve ser executado conectado ao banco <code>postgres</code>; as tabelas e os índices são criados no banco <code>koda</code>. Em instalações existentes, as migrações necessárias permanecem disponíveis na pasta <code>sql/</code>.</p>

### 6.2 Views e relatórios SQL (RF10)

O script `04_views.sql` cria três visões gerenciais:

- `vw_jogos_mais_vendidos`: reúne informações de vendas por jogo, incluindo unidades e receita;
- `vw_vendas_detalhadas`: apresenta informações detalhadas de vendas e clientes;
- `vw_faturamento_mensal`: consolida pedidos pagos por período e o faturamento correspondente.

<p align="justify">O script <code>08_relatorios.sql</code> contém consultas SQL com JOINs e utilização das views. Os relatórios documentados são vendas por cliente, faturamento mensal, jogos mais vendidos e jogos existentes na biblioteca por usuário. Essas consultas são executadas diretamente no PostgreSQL, por DBeaver ou <code>psql</code>, e não por uma tela do React.</p>

<p align="justify">As definições completas das <strong>três VIEWs</strong> e os <strong>seis comandos SELECT dos relatórios</strong> estão transcritos no <strong>Apêndice C</strong>, a partir de <code>04_views.sql</code> e <code>08_relatorios.sql</code>. Os exemplos representam o código SQL versionado e não constituem nova execução de testes.</p>

<p align="justify">No cenário de testes locais com um pedido pago e outro cancelado, a view <code>vw_faturamento_mensal</code> apresentou <strong>um pedido pago</strong> e <strong>R$ 79,90 de faturamento</strong>. O usuário <code>koda_auditor</code> consultou a mesma view e obteve os mesmos dados. Trata-se de uma amostra de testes, não de vendas reais.</p>

### 6.3 Procedures e transações

O script `06_procedures.sql` define duas procedures principais:

1. **`sp_confirmar_pagamento(p_pagamento_id)`:** localiza o pagamento e o pedido, bloqueia os registros para atualização, verifica se o pagamento está `PENDENTE` e o pedido `ABERTO`, exige ao menos um item e compara o valor do pagamento e do pedido com a soma dos preços dos itens. Se as condições forem atendidas, altera o pagamento para `APROVADO` e o pedido para `PAGO`.
2. **`sp_cancelar_pedido(p_pedido_id)`:** localiza e bloqueia o pedido, verifica sua existência e exige o estado `ABERTO`. Em seguida, altera o pedido para `CANCELADO` e cancela eventual pagamento que ainda esteja `PENDENTE`.

<p align="justify">As procedures são utilizadas para centralizar transições de estado e impedir confirmações ou cancelamentos fora das condições definidas. O backend também verifica a titularidade do pedido pelo usuário autenticado antes de executar as operações correspondentes.</p>

### 6.4 Triggers e auditoria (RF11)

<p align="justify">O script <code>05_triggers.sql</code> define funções e triggers para registrar operações de pagamento e liberar jogos na biblioteca. A trigger <code>tg_auditar_pagamento</code> registra inserções e alterações de status na tabela <code>auditoria_pagamento</code>, incluindo operação, estado anterior, estado novo, usuário do banco e data. A trigger <code>tg_liberar_biblioteca</code> atua quando o pedido passa para <code>PAGO</code>, inserindo os jogos adquiridos na biblioteca sem duplicidade.</p>

<p align="justify">A função de auditoria utiliza <code>SECURITY DEFINER</code>, proprietário confiável e <code>search_path</code> restrito, sem permitir INSERT direto pela conta da API. A verificação local documentada confirmou proprietário <code>postgres</code>, <code>security_definer</code> ativo, trigger habilitada e auditoria do pagamento de teste 15 sob <code>koda_api</code>.</p>

### 6.5 Perfis e privilégios

<p align="justify">O script <code>07_permissoes.sql</code> cria grupos e usuários para separar operações de consulta, operação da aplicação e auditoria. A política documentada utiliza:</p>

- `koda_consulta` e `koda_leitor`, para consultas autorizadas ao catálogo;
- `koda_operacao` e `koda_api`, para operações necessárias à API;
- `koda_auditoria` e `koda_auditor`, para leitura de views gerenciais e auditoria.

<p align="justify">As permissões da API não incluem atualização direta dos estados de pedidos e pagamentos. O usuário <code>koda_api</code> também não recebe INSERT direto em <code>auditoria_pagamento</code>, pois esse registro é responsabilidade da trigger. Os scripts 13, 14, 15 e 16 complementam permissões de catálogo, auditoria, criação de pedidos e edição de jogos.</p>

<p align="justify">Os testes de login real no <code>psql</code> documentam que <code>koda_leitor</code> conseguiu consultar jogos e teve a leitura de pedidos negada; <code>koda_api</code> consultou pedidos e teve atualização direta de status negada; <code>koda_auditor</code> acessou auditoria e faturamento sem receber leitura direta de pedidos. As senhas foram configuradas localmente e não foram versionadas.</p>

### 6.6 Edição administrativa de jogos e script 16 (RF14)

<p align="justify">A ampliação de RF14 adicionou a edição de jogos à área administrativa. A API disponibiliza <code>PUT /api/admin/jogos/{id}</code> para alterar título, descrição, preço, imagem e categoria existente. O service executa a atualização do jogo e dos vínculos de categoria de forma transacional. O preço deve ser positivo, com até duas casas decimais, e a categoria precisa existir.</p>

<p align="justify">A migração <code>sql/16_edicao_jogos.sql</code> concede ao grupo <code>koda_operacao</code> permissão de <code>UPDATE</code> somente para os campos <code>titulo</code>, <code>descricao</code>, <code>preco</code> e <code>imagem_url</code> de <code>jogo</code>, além de <code>DELETE</code> em <code>jogo_categoria</code>. A permissão de <code>INSERT</code> nessa tabela já havia sido concedida pelo script 13, permitindo substituir os vínculos de categoria durante a edição. A operação de desativação continua lógica, sem exclusão física do jogo e sem apagar compras anteriores.</p>

<p align="justify">O script 16 foi aplicado no PostgreSQL local e as seis verificações de privilégios retornaram <code>true</code>. Em 20/11/2026, a edição do preço de Noite no Farol (ID 4), pelo endpoint <code>PUT /api/admin/jogos/4</code>, retornou HTTP 200. O payload enviou R$ 40,90 e a resposta da API retornou o mesmo preço. A consulta SQL confirmou <code>jogo.preco = 40.90</code>, enquanto os itens históricos 8, 26 e 62 permaneceram em R$ 39,90. Após o teste, o preço do catálogo foi restaurado a R$ 39,90 e a consulta final confirmou a preservação dos valores históricos. O <a href="../evidencias/edicao-admin-preco.md">registro detalhado da evidência</a> apresenta os resultados. O cenário comprova uma edição positiva de preço, mas não todas as combinações de campos nem os cenários negativos. As seis capturas HTTP e SQL estão anexadas ao repositório e relacionadas no registro detalhado.</p>

## 7 TESTES E EVIDÊNCIAS

### 7.1 Testes automatizados Java

<p align="justify">A suíte Java foi executada pelo Maven a partir do Eclipse. A execução ampliada, incluindo os quatro testes da edição administrativa de jogos, registrou:</p>

| Classe de teste | Quantidade |
|---|---:|
| `UsuarioPooTest` | 3 |
| `UsuarioTest` | 2 |
| `JogoServiceAdminTest` | 9 |
| `PedidoServiceCancelamentoTest` | 3 |
| `UsuarioServiceApelidoTest` | 7 |
| **Total** | **24** |

<p align="justify">Após a substituição textual do nickname de exemplo em <code>UsuarioServiceApelidoTest</code>, a suíte Maven foi reexecutada no Eclipse em <strong>20/11/2026</strong>: <strong>24 testes executados, zero falhas, zero erros e zero testes ignorados</strong>, com <code>BUILD SUCCESS</code>. Os quatro casos da edição de jogos permanecem incluídos na suíte. A captura da saída foi apresentada na revisão do projeto; o log integral ainda não está anexado ao repositório.</p>

<p align="justify">Na mesma data, a geração do JavaDoc pelo Maven também retornou <code>BUILD SUCCESS</code>. Os arquivos HTML foram posteriormente copiados para <code>backend/docs/javadoc/</code> e publicados no GitHub no commit <a href="https://github.com/Belloli7/Projeto-Final---KODA-/commit/f851e97fe02f2ce2d12a867cc97d79102b0c8f21"><code>f851e97</code></a>. A documentação publicada inclui o método <code>editarJogo</code> do serviço e as operações administrativas correspondentes.</p>

### 7.2 Testes do banco de dados

<p align="justify">Os nove testes somente de leitura do script <code>10_validar_modelo.sql</code> foram reexecutados no DBeaver em <strong>20/11/2026</strong> sobre o esquema atual de 48 colunas. Os testes 1–3 e 5–8 retornaram zero divergências; o teste 4 apresentou <code>OK</code> para as restrições; e o teste 9 listou dez expressões CHECK, conferidas com o SQL de criação.</p>

<p align="justify">A verificação confirmou nove tabelas, 48 colunas, nove PKs, nove FKs, sete UNIQUE e dez CHECKs. Os resultados registrados correspondem à estrutura atual, incluindo a coluna opcional <code>usuario.apelido</code>.</p>

<p align="justify">Também foram documentados testes de procedures, permissões, relatórios e auditoria. Entre os cenários registrados estão a rejeição de identificadores inexistentes pelas procedures, a restrição de cancelamento a pedidos abertos, a consulta de views por usuário auditor e a negação de operações não autorizadas. Os resultados detalhados e as capturas correspondentes estão no <a href="../plano-testes.md">plano de testes</a> e nas <a href="../evidencias/BDII/README.md">evidências de Banco de Dados II</a>.</p>

### 7.3 Backup e restauração

<p align="justify">O backup lógico do banco <code>koda</code> foi realizado pelo DBeaver em formato Custom do <code>pg_dump</code> e restaurado em um banco separado <code>koda_restauracao</code> com <code>pg_restore</code>. O registro da interface indica a conclusão do procedimento.</p>

<p align="justify">No banco restaurado foram consultados seis jogos, dois pedidos, dois pagamentos, três views, duas triggers e duas stored procedures. As capturas apresentam os objetos e as propriedades do backup de 36,0 KB. O log integral do <code>pg_restore</code> não foi anexado. Os scripts <code>backup.sh</code> e <code>restore.sh</code> são alternativas documentadas, mas o teste demonstrado foi realizado pelo DBeaver, sem execução local confirmada dos scripts.</p>

<p align="justify">O backup de um único banco não inclui usuários e grupos globais do cluster PostgreSQL. Por esse motivo, as roles e permissões precisam ser tratadas separadamente. O arquivo de backup não foi incluído no repositório.</p>

### 7.4 Capturas da interface

<p align="justify">As oito capturas reais da <a href="../evidencias/koda-interface-2026-11-11/README.md">interface KODA</a> apresentam estados visuais da aplicação no ambiente local; não substituem evidências de respostas HTTP ou consultas SQL.</p>

| Figura | Tela | Conteúdo registrado |
|---|---|---|
| 7 | Catálogo | Seis jogos, capas, preços, pesquisa e filtros. |
| 8 | Histórico | Pedido #54 no estado `ABERTO`, com opções de pagamento demonstrativo e cancelamento. |
| 9 | Boleto | Documento demonstrativo associado ao pedido #54. |
| 10 | PIX | QR Code ilustrativo não escaneável e botão de confirmação fictícia. |
| 11 | Carrinho | Três jogos, total estimado de R$ 209,70 e opção de criar pedido. |
| 12 | Pagamento aprovado | Mensagem de confirmação e pedido #54 exibido como `PAGO`. |
| 13 | Biblioteca | Jogos associados à conta do cliente. |
| 14 | Área administrativa | Formulário, relação de jogos ativos e opção de verificação ADMIN. |

![Catálogo do KODA](../evidencias/koda-interface-2026-11-11/01-catalogo.webp)

**Figura 7 — Catálogo de jogos.** Fonte: acervo de evidências do projeto KODA.

![Histórico de pedidos do KODA](../evidencias/koda-interface-2026-11-11/02-pedidos-aberto.png)

**Figura 8 — Histórico de pedidos com pedido aberto.** Fonte: acervo de evidências do projeto KODA.

![Boleto demonstrativo do KODA](../evidencias/koda-interface-2026-11-11/03-boleto-demo.png)

**Figura 9 — Boleto demonstrativo.** Fonte: acervo de evidências do projeto KODA.

![PIX demonstrativo do KODA](../evidencias/koda-interface-2026-11-11/04-pix-demo.png)

**Figura 10 — PIX demonstrativo.** Fonte: acervo de evidências do projeto KODA.

![Carrinho do KODA](../evidencias/koda-interface-2026-11-11/05-carrinho.png)

**Figura 11 — Carrinho de compras.** Fonte: acervo de evidências do projeto KODA.

![Pagamento simulado aprovado no KODA](../evidencias/koda-interface-2026-11-11/06-pagamento-aprovado.png)

**Figura 12 — Confirmação de pagamento simulado.** Fonte: acervo de evidências do projeto KODA.

![Biblioteca digital do KODA](../evidencias/koda-interface-2026-11-11/07-biblioteca.webp)

**Figura 13 — Biblioteca digital.** Fonte: acervo de evidências do projeto KODA.

![Área administrativa do KODA](../evidencias/koda-interface-2026-11-11/08-admin.png)

**Figura 14 — Área administrativa.** Fonte: acervo de evidências do projeto KODA.

<p align="justify">As capturas registram telas e estados visuais do frontend. A comprovação de autorização, persistência, auditoria e comportamento do banco depende dos testes e consultas descritos separadamente. A documentação também registra testes locais dos fluxos atuais de compra e biblioteca, sem afirmar que todas as rotas e cenários negativos foram novamente executados em uma única sessão.</p>

## 8 RESULTADOS E DISCUSSÃO

<p align="justify">O resultado do trabalho foi uma aplicação integrada com interface React, API Java/Spring Boot e banco de dados PostgreSQL. A interface oferece os principais fluxos de navegação, conta, catálogo, carrinho, pedidos, pagamentos demonstrativos e biblioteca. A API concentra as operações de aplicação e o banco mantém os registros, as restrições e as rotinas de integridade.</p>

<p align="justify">Na disciplina de Programação II, o backend demonstra organização em camadas e orientação a objetos. A hierarquia <code>Usuario</code>, <code>Cliente</code> e <code>Administrador</code> apresenta herança e polimorfismo; serviços e repositórios separam regras e persistência. A execução Maven documentada registrou <strong>24 testes aprovados</strong>.</p>

<p align="justify">Na disciplina de Engenharia de Software I, foram documentados os requisitos funcionais e não funcionais, atores, casos de uso e cinco diagramas UML. Os diagramas foram atualizados para refletir a implementação atual, incluindo cancelamento de pedidos e gerenciamento administrativo de jogos. Os diagramas de sequência e atividades mantêm seu escopo específico no cenário de criação de pedido e pagamento simulado, sem misturar operações independentes como edição de perfil.</p>

<p align="justify">Na disciplina de Banco de Dados II, foram implementadas nove tabelas e 48 colunas, índices, restrições, três views, duas procedures, duas triggers e perfis de acesso. Os testes registrados contemplam consultas gerenciais, validação estrutural, privilégios, auditoria e restauração. Os nove testes de validação estrutural foram reexecutados no esquema atual de 48 colunas, sem divergências nos resultados conferidos.</p>

<p align="justify">Os resultados demonstram a integração dos conteúdos acadêmicos em um sistema funcional no ambiente local da equipe. Entretanto, devem ser interpretados dentro dos limites dos registros disponíveis. As capturas da interface comprovam o que foi exibido, enquanto os testes de banco e API possuem seus próprios registros. Nem todas as verificações foram repetidas após cada atualização, e alguns cenários integrados negativos permanecem sem evidência individualizada.</p>

## 9 DIFICULDADES E LIMITAÇÕES

<p align="justify">Durante a integração, foram identificadas questões de permissões do usuário da API, principalmente na criação de pedidos e no registro de auditoria. A documentação registra as migrações SQL 14 e 15 para corrigir a função de auditoria e conceder a permissão específica de atualização do total do pedido, sem liberar atualização direta de seu estado. Na extensão administrativa, uma tentativa inicial de edição retornou HTTP 500; após a execução e correção das permissões do script 16, o teste posterior de 20/11/2026 confirmou uma edição de preço com HTTP 200 e persistência no PostgreSQL, mantendo os preços históricos dos pedidos. O preço do catálogo foi restaurado ao valor original ao final do teste.</p>

<p align="justify">Outra dificuldade foi manter a documentação sincronizada com a evolução do sistema. A inclusão de nickname e a ampliação do painel ADMIN alteraram o esquema e os fluxos descritos. Por isso, foi necessário atualizar requisitos, diagrama de classes, dicionário de dados, scripts de migração e plano de testes.</p>

Como limitações, destacam-se:

- o pagamento é inteiramente fictício e não possui integração financeira;
- o boleto e o QR Code de PIX são elementos demonstrativos, não instrumentos de cobrança;
- o projeto não está preparado para exposição em produção ou uso comercial;
- a política de privilégios é acadêmica e ainda requer reforços de segurança, isolamento de schema e revisão de menor privilégio;
- nem todos os cenários negativos de integração possuem evidências individuais atualizadas;
- o log integral da restauração não foi localizado;

- a edição manual confirmada no painel administrativo corresponde à alteração de preço, não à execução manual de todas as combinações de campos e cenários de erro.

<p align="justify">Essas limitações não anulam os resultados registrados, mas delimitam o que pode ser afirmado sobre a implementação e os testes realizados.</p>

## 10 CONCLUSÃO

<p align="justify">O desenvolvimento do KODA permitiu integrar conteúdos de Programação II, Engenharia de Software I e Banco de Dados II em uma plataforma acadêmica de distribuição simulada de jogos digitais. A aplicação reúne interface React, API Java/Spring Boot e banco PostgreSQL, com operações de cadastro, autenticação, catálogo, pedidos, pagamento fictício, biblioteca e gerenciamento administrativo de jogos.</p>

<p align="justify">Os objetivos propostos foram atendidos no escopo acadêmico documentado: foram definidos requisitos, implementados os principais fluxos da aplicação, elaborados cinco diagramas UML, estruturado um modelo relacional com nove tabelas e 48 colunas, criados scripts SQL para índices, views, procedures, triggers e permissões, além de documentados testes e procedimentos de recuperação. A execução local de 24 testes Java sem falhas ou erros e os testes registrados no PostgreSQL demonstram resultados concretos do desenvolvimento.</p>

<p align="justify">O desenvolvimento reforça a necessidade de manter permissões e documentação alinhadas ao código. A inclusão do nickname e da edição administrativa de jogos exigiu alterações coordenadas na API, interface, banco e documentação. A evolução de <strong>47 para 48 colunas</strong> foi seguida pela reexecução das nove verificações estruturais no esquema atual, com resultados sem divergências em 20/11/2026.</p>

<p align="justify">Como continuidade, recomenda-se ampliar os testes integrados de autorização e edição administrativa, anexar logs das execuções mais recentes, manter o JavaDoc publicado sincronizado com futuras alterações e revisar a segurança antes de qualquer exposição externa. A aplicação de eventual modelo institucional de submissão depende das orientações oficiais da disciplina.</p>

<p align="justify">Conclui-se que o KODA atingiu seu propósito como projeto acadêmico integrado, permitindo aplicar conceitos de desenvolvimento web, orientação a objetos, modelagem relacional, SQL e documentação de software. Seus resultados devem ser compreendidos como os de um protótipo funcional em ambiente local, com pagamentos simulados e limitações conhecidas, e não como um sistema comercial finalizado.</p>

## REFERÊNCIAS

EQUIPE KODA. **KODA: plataforma acadêmica de distribuição simulada de jogos digitais**. Repositório do projeto. 2026. Disponível em: <https://github.com/Belloli7/Projeto-Final---KODA->. Acesso em: 16 nov. 2026.

EQUIPE KODA. **Documentação técnica do KODA**. Requisitos, casos de uso, diagramas UML, modelo relacional, dicionário de dados, plano de testes e evidências. Repositório do projeto, 2026. Disponível em: <https://github.com/Belloli7/Projeto-Final---KODA-/tree/main/docs>. Acesso em: 16 nov. 2026.

ORACLE. **Java Platform, Standard Edition & Java Development Kit — Version 17 API Specification**. Disponível em: <https://docs.oracle.com/en/java/javase/17/docs/api/>. Acesso em: 16 nov. 2026.

POSTGRESQL GLOBAL DEVELOPMENT GROUP. **PostgreSQL documentation**. Disponível em: <https://www.postgresql.org/docs/>. Acesso em: 16 nov. 2026.

REACT. **React documentation**. Disponível em: <https://react.dev/learn>. Acesso em: 16 nov. 2026.

SPRING. **Spring Boot 3.5 — Reference documentation**. Disponível em: <https://docs.spring.io/spring-boot/3.5/reference/>. Acesso em: 16 nov. 2026.

VITE. **Getting started — Vite**. Disponível em: <https://vite.dev/guide/>. Acesso em: 16 nov. 2026.

---

## APÊNDICE A — ARQUIVOS DO REPOSITÓRIO RELACIONADOS AO ARTIGO

- Requisitos: `docs/requisitos.md`.
- Casos de uso: `docs/casos-de-uso.md` e `docs/uml/casos-de-uso.puml`.
- Diagramas de sequência, atividades, estados e classes: `docs/diagrama-sequencia.md`, `docs/diagrama-atividades.md`, `docs/diagrama-estados.md`, `docs/diagrama-classes.md` e respectivas fontes em `docs/uml/`.
- Modelo relacional: `docs/modelo-relacional.md`.
- Dicionário de dados: `docs/dicionario-de-dados.md`.
- Scripts SQL: diretório `sql/`.
- Plano de testes: `docs/plano-testes.md`.
- Backup e restauração: `docs/backup-restore.md`.
- Capturas da interface: `../evidencias/koda-interface-2026-11-11/`.
- Evidências de Banco de Dados II: `../evidencias/BDII/`.

## APÊNDICE B — SCRIPTS SQL DE CRIAÇÃO DA BASE DE DADOS

<p align="justify">Os comandos a seguir foram extraídos dos scripts versionados do KODA. São apresentados para documentar o esquema, não como instrução para reaplicá-los sobre um banco que já contém dados. A criação do banco é uma operação distinta da criação das tabelas.</p>

### B.1 Criação do banco `koda`

Fonte: [`sql/00_criar_banco.sql`](../../sql/00_criar_banco.sql). Executar conectado ao banco administrativo `postgres` somente se o banco `koda` ainda não existir.

```sql
CREATE DATABASE koda WITH ENCODING 'UTF8';
```

### B.2 Criação das nove tabelas

Fonte: [`sql/01_tabelas.sql`](../../sql/01_tabelas.sql). O esquema apresentado já inclui a coluna opcional `usuario.apelido`, totalizando 48 colunas em uma instalação nova. Em bancos anteriores, essa coluna pode ser incluída pela [migração 11](../../sql/11_apelido_usuario.sql).

```sql
BEGIN;

CREATE TABLE IF NOT EXISTS usuario (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(120) NOT NULL CHECK (length(trim(nome)) >= 2),
    apelido VARCHAR(32),
    email VARCHAR(180) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    perfil VARCHAR(15) NOT NULL DEFAULT 'CLIENTE'
        CHECK (perfil IN ('CLIENTE', 'ADMIN')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS jogo (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo VARCHAR(140) NOT NULL,
    slug VARCHAR(150) NOT NULL UNIQUE,
    descricao TEXT NOT NULL,
    preco NUMERIC(10,2) NOT NULL CHECK (preco >= 0),
    imagem_url TEXT,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS categoria (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(70) NOT NULL UNIQUE,
    slug VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS jogo_categoria (
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    categoria_id BIGINT NOT NULL REFERENCES categoria(id) ON DELETE RESTRICT,
    PRIMARY KEY (jogo_id, categoria_id)
);

CREATE TABLE IF NOT EXISTS pedido (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE RESTRICT,
    status VARCHAR(15) NOT NULL DEFAULT 'ABERTO'
        CHECK (status IN ('ABERTO', 'PAGO', 'CANCELADO')),
    valor_total NUMERIC(12,2) NOT NULL DEFAULT 0 CHECK (valor_total >= 0),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    atualizado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS item_pedido (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id BIGINT NOT NULL REFERENCES pedido(id) ON DELETE RESTRICT,
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    preco_unitario NUMERIC(10,2) NOT NULL CHECK (preco_unitario >= 0),
    UNIQUE (pedido_id, jogo_id)
);

CREATE TABLE IF NOT EXISTS pagamento (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id BIGINT NOT NULL UNIQUE REFERENCES pedido(id) ON DELETE RESTRICT,
    forma_pagamento VARCHAR(25) NOT NULL DEFAULT 'SIMULADO'
        CHECK (forma_pagamento = 'SIMULADO'),
    valor NUMERIC(12,2) NOT NULL CHECK (valor >= 0),
    status VARCHAR(15) NOT NULL DEFAULT 'PENDENTE'
        CHECK (status IN ('PENDENTE', 'APROVADO', 'RECUSADO', 'CANCELADO')),
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    atualizado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS biblioteca (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE RESTRICT,
    jogo_id BIGINT NOT NULL REFERENCES jogo(id) ON DELETE RESTRICT,
    adquirido_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (usuario_id, jogo_id)
);

CREATE TABLE IF NOT EXISTS auditoria_pagamento (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pagamento_id BIGINT NOT NULL REFERENCES pagamento(id) ON DELETE RESTRICT,
    operacao VARCHAR(8) NOT NULL CHECK (operacao IN ('INSERT', 'UPDATE')),
    status_anterior VARCHAR(15),
    status_novo VARCHAR(15) NOT NULL,
    usuario_banco TEXT NOT NULL,
    alterado_em TIMESTAMPTZ NOT NULL DEFAULT now()
);

COMMIT;
```

### B.3 Índices complementares

Fonte: [`sql/02_indices.sql`](../../sql/02_indices.sql). Os índices associados às chaves primárias e às restrições `UNIQUE` são criados pelo PostgreSQL; o script a seguir adiciona índices para consultas frequentes.

```sql
CREATE INDEX IF NOT EXISTS idx_jogo_ativo_titulo ON jogo (titulo) WHERE ativo = TRUE;
CREATE INDEX IF NOT EXISTS idx_pedido_usuario_data ON pedido (usuario_id, criado_em DESC);
CREATE INDEX IF NOT EXISTS idx_pedido_status_data ON pedido (status, criado_em DESC);
CREATE INDEX IF NOT EXISTS idx_item_pedido_jogo ON item_pedido (jogo_id);
CREATE INDEX IF NOT EXISTS idx_jogo_categoria_categoria ON jogo_categoria (categoria_id);
CREATE INDEX IF NOT EXISTS idx_biblioteca_usuario ON biblioteca (usuario_id);
CREATE INDEX IF NOT EXISTS idx_auditoria_pagamento_data
    ON auditoria_pagamento (pagamento_id, alterado_em DESC);
```

## APÊNDICE C — CONSULTAS SQL UTILIZADAS NOS RELATÓRIOS

<p align="justify">Os relatórios de Banco de Dados II utilizam VIEWs e SELECTs executados diretamente no PostgreSQL. Os blocos abaixo reproduzem os comandos versionados, preservando junções, agrupamentos, condições e ordenação.</p>

### C.1 Criação das VIEWs gerenciais

Fonte: [`sql/04_views.sql`](../../sql/04_views.sql). As visões sintetizam jogos vendidos, vendas detalhadas e faturamento mensal; o SELECT final consulta o catálogo de views para conferência.

```sql
CREATE OR REPLACE VIEW vw_jogos_mais_vendidos AS
SELECT
    j.id AS jogo_id,
    j.titulo AS jogo,
    COUNT(i.id) AS unidades_vendidas,
    COALESCE(SUM(i.preco_unitario), 0)::NUMERIC(14,2) AS receita
FROM jogo j
JOIN item_pedido i ON i.jogo_id = j.id
JOIN pedido p ON p.id = i.pedido_id
WHERE p.status = 'PAGO'
GROUP BY j.id, j.titulo;

CREATE OR REPLACE VIEW vw_vendas_detalhadas AS
SELECT
    p.id AS pedido_id,
    p.criado_em AS data_pedido,
    u.id AS usuario_id,
    u.nome AS cliente,
    j.id AS jogo_id,
    j.titulo AS jogo,
    i.preco_unitario AS valor_venda
FROM pedido p
JOIN usuario u ON u.id = p.usuario_id
JOIN item_pedido i ON i.pedido_id = p.id
JOIN jogo j ON j.id = i.jogo_id
WHERE p.status = 'PAGO';

CREATE OR REPLACE VIEW vw_faturamento_mensal AS
SELECT
    date_trunc('month', p.criado_em)::DATE AS mes,
    COUNT(*) AS pedidos_pagos,
    COALESCE(SUM(p.valor_total), 0)::NUMERIC(14,2) AS faturamento
FROM pedido p
JOIN pagamento pg ON pg.pedido_id = p.id
WHERE p.status = 'PAGO'
  AND pg.status = 'APROVADO'
GROUP BY date_trunc('month', p.criado_em)::DATE;

SELECT table_name
FROM information_schema.views
WHERE table_schema = 'public'
ORDER BY table_name;
```

### C.2 SELECTs dos relatórios

Fonte: [`sql/08_relatorios.sql`](../../sql/08_relatorios.sql). Os seis SELECTs abrangem jogos por categoria, vendas por cliente, faturamento mensal, ranking de jogos, biblioteca e detalhes das vendas.

```sql
SELECT
    j.titulo AS jogo,
    c.nome AS categoria,
    j.preco AS preco
FROM jogo j
JOIN jogo_categoria jc
    ON jc.jogo_id = j.id
JOIN categoria c
    ON c.id = jc.categoria_id
ORDER BY j.titulo, c.nome;

SELECT v.cliente, COUNT(DISTINCT v.pedido_id) AS pedidos,
       SUM(v.valor_venda) AS total_em_jogos
FROM vw_vendas_detalhadas v
JOIN usuario u ON u.id = v.usuario_id
GROUP BY v.cliente
ORDER BY total_em_jogos DESC;

SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal ORDER BY mes DESC;

SELECT v.jogo, v.unidades_vendidas, v.receita,
       j.preco AS preco_atual
FROM vw_jogos_mais_vendidos v
JOIN jogo j ON j.id = v.jogo_id
ORDER BY v.unidades_vendidas DESC, v.jogo;

SELECT u.nome AS cliente, j.titulo AS jogo, b.adquirido_em
FROM biblioteca b
JOIN usuario u ON u.id = b.usuario_id
JOIN jogo j ON j.id = b.jogo_id
ORDER BY u.nome, b.adquirido_em DESC;

SELECT
    cliente,
    jogo,
    valor_venda,
    data_pedido
FROM vw_vendas_detalhadas
ORDER BY data_pedido DESC;
```

## APÊNDICE D — DICIONÁRIO DE DADOS COMPLETO

<p align="justify">Este apêndice incorpora as <strong>nove tabelas e as 48 colunas</strong> do modelo relacional do KODA. Os campos são apresentados com seus tipos, possibilidade de <code>NULL</code>, restrições e valores padrão, conforme <a href="../dicionario-de-dados.md"><code>docs/dicionario-de-dados.md</code></a> e <a href="../../sql/01_tabelas.sql"><code>sql/01_tabelas.sql</code></a>. A coluna <em>Nulo?</em> indica se o campo aceita <code>NULL</code>. As regras de validação da API são identificadas separadamente das restrições SQL.</p>

### D.1 `usuario`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; `GENERATED ALWAYS AS IDENTITY` |
| `nome` | `VARCHAR(120)` | Não | `CHECK (length(trim(nome)) >= 2)` |
| `apelido` | `VARCHAR(32)` | Sim | Nome de exibição opcional; validado pela API (3 a 32 caracteres, letras/números, `_`, `-`, `.`) |
| `email` | `VARCHAR(180)` | Não | `UNIQUE` |
| `senha_hash` | `VARCHAR(255)` | Não | Campo obrigatório para hash de senha |
| `perfil` | `VARCHAR(15)` | Não | Padrão `CLIENTE`; `CHECK IN ('CLIENTE','ADMIN')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

### D.2 `jogo`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `titulo` | `VARCHAR(140)` | Não | Título do jogo |
| `slug` | `VARCHAR(150)` | Não | `UNIQUE` |
| `descricao` | `TEXT` | Não | Descrição |
| `preco` | `NUMERIC(10,2)` | Não | `CHECK (preco >= 0)` |
| `imagem_url` | `TEXT` | Sim | URL da imagem |
| `ativo` | `BOOLEAN` | Não | Padrão `TRUE` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

### D.3 `categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `nome` | `VARCHAR(70)` | Não | `UNIQUE` |
| `slug` | `VARCHAR(80)` | Não | `UNIQUE` |

### D.4 `jogo_categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `jogo_id` | `BIGINT` | Não | PK composta; FK para `jogo(id)` |
| `categoria_id` | `BIGINT` | Não | PK composta; FK para `categoria(id)` |

**PK composta:** `(jogo_id, categoria_id)`.

### D.5 `pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `status` | `VARCHAR(15)` | Não | Padrão `ABERTO`; `CHECK IN ('ABERTO','PAGO','CANCELADO')` |
| `valor_total` | `NUMERIC(12,2)` | Não | Padrão `0`; `CHECK (valor_total >= 0)` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

### D.6 `item_pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `preco_unitario` | `NUMERIC(10,2)` | Não | Valor histórico; `CHECK (preco_unitario >= 0)` |

**Unicidade:** `UNIQUE (pedido_id, jogo_id)`.

### D.7 `pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` e `UNIQUE` |
| `forma_pagamento` | `VARCHAR(25)` | Não | Padrão `SIMULADO`; `CHECK (forma_pagamento = 'SIMULADO')` |
| `valor` | `NUMERIC(12,2)` | Não | `CHECK (valor >= 0)` |
| `status` | `VARCHAR(15)` | Não | Padrão `PENDENTE`; `CHECK IN ('PENDENTE','APROVADO','RECUSADO','CANCELADO')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

### D.8 `biblioteca`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `adquirido_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

**Unicidade:** `UNIQUE (usuario_id, jogo_id)`.

### D.9 `auditoria_pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pagamento_id` | `BIGINT` | Não | FK para `pagamento(id)` |
| `operacao` | `VARCHAR(8)` | Não | `CHECK IN ('INSERT','UPDATE')` |
| `status_anterior` | `VARCHAR(15)` | Sim | Nulo na inserção inicial |
| `status_novo` | `VARCHAR(15)` | Não | Estado registrado na auditoria |
| `usuario_banco` | `TEXT` | Não | Usuário da sessão do PostgreSQL |
| `alterado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

### D.10 Observações de integridade

- As FKs definidas no script usam `ON DELETE RESTRICT`: registros referenciados não podem ser removidos enquanto houver dependentes.
- Os estados válidos são limitados por `CHECK`, enquanto **transições** de negócio (aprovar/cancelar) são controladas pelas procedures.
- O preço de `item_pedido` é histórico; `pedido.valor_total` e `pagamento.valor` são validados contra os itens na confirmação.
- Campos `atualizado_em` recebem `now()` **por padrão na inserção**. Suas alterações posteriores são feitas pelos comandos que implementam a regra de negócio; o padrão sozinho não atualiza a coluna automaticamente.
- O arquivo de criação usa `BIGINT GENERATED ALWAYS AS IDENTITY` em todos os IDs simples. A associação `jogo_categoria` usa PK composta.
