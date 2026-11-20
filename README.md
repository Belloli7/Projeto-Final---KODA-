<div align="center">

<img src="docs/imagens/koda-readme-banner.svg" alt="KODA — Sua próxima aventura começa aqui" width="100%" />

<br />

**Plataforma acadêmica de distribuição simulada de jogos digitais**

[![Estado](https://img.shields.io/badge/ESTADO-EM%20DESENVOLVIMENTO-a98aff?style=for-the-badge&labelColor=171529)](docs/planejamento.md)
[![Semestre](https://img.shields.io/badge/UNOESC-2026%2F02-e57bc7?style=for-the-badge&labelColor=171529)](#resumo)
[![Java](https://img.shields.io/badge/JAVA-17-a98aff?style=flat-square&labelColor=171529)](backend/)
[![Spring Boot](https://img.shields.io/badge/SPRING%20BOOT-3.5.6-a98aff?style=flat-square&labelColor=171529)](backend/pom.xml)
[![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-14%2B-e57bc7?style=flat-square&labelColor=171529)](sql/)

**Trabalho Final Integrado**  
Programação II · Engenharia de Software I · Banco de Dados II  
Ciência da Computação — Universidade do Oeste de Santa Catarina (UNOESC)  
Campus São Miguel do Oeste · 2026/02

[Resumo](#resumo) · [Introdução](#1-introdução) · [Modelo de negócio](#2-modelo-de-negócio-e-requisitos) · [Diagramas UML](#4-modelagem-e-diagramas-uml) · [Banco de dados](#5-modelagem-do-banco-de-dados) · [Telas](#8-telas-do-sistema) · [Instalação](#instalação-e-execução) · [Equipe](#equipe)

</div>

# KODA: desenvolvimento de uma plataforma acadêmica para distribuição simulada de jogos digitais

**Autores:** Gabriel Klein; Pedro Belloli; Alex De Bortoli; Guilherme Bertol  
**Instituição:** Universidade do Oeste de Santa Catarina (UNOESC) — Campus São Miguel do Oeste  
**Curso:** Ciência da Computação  
**Trabalho:** Trabalho Final Integrado — Programação II, Engenharia de Software I e Banco de Dados II

---

## Resumo

Este relatório apresenta o desenvolvimento do KODA, uma plataforma acadêmica de distribuição simulada de jogos digitais. O sistema integra uma interface web em React e TypeScript, uma API em Java com Spring Boot e um banco de dados PostgreSQL. Reúne catálogo de jogos, pesquisa, filtros, cadastro e autenticação de usuários, carrinho, criação e acompanhamento de pedidos, pagamento fictício, biblioteca digital e gerenciamento administrativo do catálogo. A camada de dados contempla modelo relacional, restrições de integridade, índices, visões, procedimentos armazenados, gatilhos, auditoria e perfis de acesso. A documentação reúne cinco diagramas UML, scripts SQL, dicionário de dados, telas do sistema e registros de testes. A suíte automatizada Java documentada contém 24 testes, sem falhas ou erros na execução registrada. O pagamento é exclusivamente demonstrativo, sem cobrança financeira ou integração bancária. O projeto demonstra a integração de conceitos de programação orientada a objetos, engenharia de software e banco de dados em um protótipo acadêmico.

**Palavras-chave:** desenvolvimento de software; Java; React; PostgreSQL; jogos digitais.

## Abstract

This report presents the development of KODA, an academic platform for the simulated distribution of digital games. The system integrates a React and TypeScript web interface, a Java and Spring Boot API, and a PostgreSQL database. Its features include a game catalog, search and filters, user registration and authentication, a shopping cart, order creation and tracking, fictitious payment, a digital library, and administrative catalog management. The data layer includes a relational model, integrity constraints, indexes, views, stored procedures, triggers, auditing, and access profiles. The documentation includes five UML diagrams, SQL scripts, a data dictionary, system screens, and test records. The documented Java automated test suite contains 24 tests, with no failures or errors in the recorded execution. Payment is demonstrative only and does not involve actual charges or banking integration.

**Keywords:** software development; Java; React; PostgreSQL; digital games.

## 1. Introdução

A distribuição digital de jogos envolve operações como apresentação de produtos, consulta de informações, gerenciamento de contas, registro de compras e disponibilização dos itens adquiridos. Mesmo em uma aplicação acadêmica, essas operações exigem integração entre interface, regras de negócio e armazenamento persistente, além de mecanismos para controlar o acesso e preservar a consistência das informações.

O KODA foi desenvolvido como uma plataforma acadêmica de distribuição simulada de jogos digitais. A proposta reúne, em uma única aplicação, catálogo de jogos, funcionalidades de conta de usuário, carrinho, pedidos, confirmação fictícia de pagamento e biblioteca digital. O projeto também contempla uma área administrativa para gerenciamento do catálogo e uma estrutura de banco de dados voltada ao registro das operações e à geração de relatórios.

O desenvolvimento integra conteúdos de três disciplinas do curso de Ciência da Computação: Programação II, Engenharia de Software I e Banco de Dados II. A implementação contempla a comunicação entre frontend e API, persistência em banco relacional e regras para pedidos, pagamentos simulados, permissões e auditoria.

**Objetivo geral:** desenvolver e documentar uma plataforma acadêmica para distribuição simulada de jogos digitais, integrando interface web, API Java e banco de dados PostgreSQL.

**Objetivos específicos:**
- implementar catálogo, cadastro e autenticação de usuários;
- permitir criação, consulta e cancelamento de pedidos conforme as regras definidas;
- simular a confirmação de pagamento e liberar os jogos na biblioteca;
- oferecer operações administrativas de gerenciamento do catálogo;
- modelar e implementar a estrutura relacional;
- criar relatórios, rotinas de integridade e auditoria;
- definir perfis e privilégios de acesso;
- documentar arquitetura, fluxos, diagramas e testes.

O escopo é acadêmico. Jogos, compras e pagamentos são fictícios. O sistema não realiza cobranças reais, não coleta dados de cartão e não possui integração com bancos ou instituições de pagamento. Portanto, não deve ser considerado pronto para uso em produção.

## 2. Modelo de negócio e requisitos

### 2.1 Descrição do modelo de negócio

O KODA funciona como uma plataforma de catálogo e aquisição simulada de jogos digitais. O visitante consulta os jogos disponíveis e pode criar uma conta. Após a autenticação, o cliente seleciona jogos, cria pedidos, visualiza opções demonstrativas de pagamento, confirma uma simulação, consulta o histórico e acessa sua biblioteca. O administrador gerencia os jogos disponíveis no catálogo.

Os atores documentados são:

| Ator | Responsabilidade |
|---|---|
| Visitante | Consultar o catálogo e cadastrar uma conta. |
| Cliente | Autenticar-se, criar e cancelar pedidos abertos, simular pagamentos e consultar pedidos e biblioteca. |
| Administrador | Verificar autorização e cadastrar, consultar, editar e desativar jogos. |
| Auditor técnico | Consultar registros de auditoria e relatórios autorizados no PostgreSQL. |
| Operador técnico | Executar atividades de configuração de acesso, backup e restauração do banco. |

O boleto é demonstrativo e não possui linha digitável ou código de barras bancário. O QR Code de PIX é ilustrativo e não escaneável. As opções visuais não realizam pagamentos; a confirmação ocorre por uma operação fictícia da API.

### 2.2 Requisitos funcionais, não funcionais e regras de negócio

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

Consulte [os requisitos do sistema](docs/requisitos.md) e a [documentação técnica](#documentação-e-entregas).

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

### 2.3 Regras adicionais do fluxo de compra

- O pedido é criado no estado <code>ABERTO</code> e precisa conter itens para ser aprovado.
- O total do pedido deve corresponder à soma dos preços registrados nos itens.
- A confirmação simulada exige pagamento pendente e pedido aberto.
- A aprovação libera os jogos na biblioteca sem duplicar registros.
- O cancelamento é permitido somente para pedidos abertos pertencentes ao cliente autenticado.
- A desativação de jogos é lógica, preservando registros históricos de pedidos e biblioteca.

O cadastro público cria contas com perfil <code>CLIENTE</code>. A atribuição de <code>ADMIN</code> depende de operação autorizada no PostgreSQL e de novo login para emissão de token com o perfil atualizado.

## 3. Tecnologias e arquitetura

### Tecnologias utilizadas

| Camada | Tecnologia | Uso no KODA |
|---|---|---|
| **Front-end** | React 19, TypeScript, Vite 8, HTML5, CSS3, JavaScript e Visual Studio Code (VS Code) | Catálogo, contas, carrinho, pedidos, pagamentos simulados e biblioteca conectados aos endpoints da API |
| **Back-end** | Java 17, Spring Boot 3.5.6, Eclipse IDE | Desenvolvimento, execução e testes da API Java e das regras de negócio |
| **Persistência** | Spring JDBC | Acesso aos dados PostgreSQL |
| **Banco de dados** | PostgreSQL 14+, SQL, PL/pgSQL, DBeaver | Modelagem, consultas SQL, testes, relatórios, permissões e rotinas |
| **Build** | Maven | Dependências e execução da aplicação Java |
| **Modelagem** | PlantUML, Mermaid e Visual Paradigm | Diagramas UML, modelagem de software e banco de dados |
| **Gestão** | Git e GitHub | Versionamento, colaboração e documentação |

O Java 17 é a versão mínima configurada para o backend; as versões das demais ferramentas estão nos respectivos arquivos de configuração do projeto.

### Arquitetura

O sistema utiliza uma arquitetura web em camadas. O navegador acessa a API via HTTP/JSON; a API concentra as regras do aplicativo e usa a camada de persistência para consultar e modificar o banco.

```mermaid
flowchart LR
    A["Navegador<br/>React, TypeScript e Vite"] -->|HTTP / JSON| B["API Java<br/>Spring Boot"]
    B --> C["Persistência<br/>Spring JDBC"]
    C --> D[("PostgreSQL")]
```

A organização do backend separa controllers, services, repositories e models. Os controllers recebem as requisições HTTP; os services concentram as regras de negócio; os repositories executam operações de persistência por Spring JDBC; e os models representam as entidades e estruturas utilizadas pela aplicação. A interface React consome a API por HTTP/JSON, enquanto o PostgreSQL mantém os dados e executa rotinas SQL.

### 3.1 Funcionalidades da interface

A interface React apresenta catálogo com capas, pesquisa, filtros por categoria e detalhes dos jogos. Também contempla cadastro e login, edição do nome e nickname, carrinho, criação e acompanhamento de pedidos, boleto demonstrativo, PIX ilustrativo, confirmação fictícia de pagamento, histórico, biblioteca e área administrativa.

A edição de perfil utiliza o endpoint autenticado <code>PATCH /api/usuarios/me</code>. O cliente altera somente seu próprio nome e apelido; e-mail, senha e perfil não são alterados por essa operação.

## 4. Modelagem e diagramas UML

A documentação apresenta cinco diagramas UML: casos de uso, sequência, atividades, estados e classes. Cada representação visual possui uma fonte PlantUML editável no repositório.

<details>
<summary><strong>Exibir os cinco diagramas UML</strong></summary>

### 4.1 Diagrama de casos de uso

Representa os cinco atores e os 14 casos de uso associados aos requisitos RF01 a RF14. Relatórios, auditoria e backup aparecem como atividades técnicas, não como telas públicas da aplicação.

![Diagrama de casos de uso do KODA](docs/imagens/casos-de-uso-koda.svg)

**Figura 1 — Diagrama de casos de uso.** Fonte: elaborado pela equipe.

Fonte editável: [casos-de-uso.puml](docs/uml/casos-de-uso.puml) · [descrição dos casos de uso](docs/casos-de-uso.md).

### 4.2 Diagrama de sequência

Representa a criação de um pedido e a confirmação posterior do pagamento simulado. O cliente envia <code>POST /api/pedidos</code>; em uma segunda requisição, aciona <code>POST /api/pedidos/{pedidoId}/pagamento</code>. O fluxo envolve controllers, services, repositories e PostgreSQL. A confirmação verifica os estados e valores; triggers registram a auditoria e liberam os jogos na biblioteca quando o pedido passa para <code>PAGO</code>.

![Diagrama de sequência do KODA](docs/imagens/koda-diagrama-de-sequencia.svg)

**Figura 2 — Diagrama de sequência da criação do pedido e pagamento simulado.**

Fonte editável: [sequencia.puml](docs/uml/sequencia.puml) · [descrição do diagrama](docs/diagrama-sequencia.md).

### 4.3 Diagrama de atividades

Apresenta o fluxo de compra em raias de responsabilidade do cliente, backend Java e PostgreSQL, incluindo validações, criação do pedido e confirmação posterior do pagamento.

![Diagrama de atividades do KODA](docs/imagens/koda-diagrama-de-atividades.svg)

**Figura 3 — Diagrama de atividades da compra e do pagamento simulado.**

Fonte editável: [atividades.puml](docs/uml/atividades.puml) · [descrição do diagrama](docs/diagrama-atividades.md).

### 4.4 Diagrama de estados

Descreve o ciclo de vida do pedido. O estado inicial é <code>ABERTO</code>; após confirmação válida, o pedido pode passar para <code>PAGO</code>; quando o titular solicita o cancelamento permitido, pode passar para <code>CANCELADO</code>. Os estados finais não representam exclusão dos registros.

![Diagrama de estados do KODA](docs/imagens/koda-diagrama-de-estados.svg)

**Figura 4 — Diagrama de estados do pedido.**

Fonte editável: [estados.puml](docs/uml/estados.puml) · [descrição do diagrama](docs/diagrama-estados.md).

### 4.5 Diagrama de classes

Apresenta os modelos de domínio e componentes principais do backend. A classe abstrata <code>Usuario</code> contém atributos comuns e o método abstrato <code>getPerfil()</code>. <code>Cliente</code> e <code>Administrador</code> herdam de <code>Usuario</code> e sobrescrevem esse método, demonstrando herança e polimorfismo. O diagrama também apresenta <code>Jogo</code>, <code>Pedido</code>, <code>ItemPedido</code>, <code>Pagamento</code> e os componentes de controller, service e repository.

![Diagrama de classes do KODA](docs/imagens/koda-diagrama-de-classes.svg)

**Figura 5 — Diagrama de classes.**

Fonte editável: [classes.puml](docs/uml/classes.puml) · [descrição do diagrama](docs/diagrama-classes.md).

</details>

## 5. Modelagem do banco de dados

O banco PostgreSQL está organizado em **nove tabelas e 48 colunas**: <code>usuario</code>, <code>jogo</code>, <code>categoria</code>, <code>jogo_categoria</code>, <code>pedido</code>, <code>item_pedido</code>, <code>pagamento</code>, <code>biblioteca</code> e <code>auditoria_pagamento</code>.

### 5.1 Diagrama do modelo relacional

O diagrama apresenta as nove relações, seus atributos, chaves primárias, chaves estrangeiras e cardinalidades.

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

**Figura 6 — Modelo lógico relacional do KODA.** Fonte: modelo desenvolvido pela equipe.

Legenda: <code>PK</code> = chave primária; <code>FK</code> = chave estrangeira; <code>UK</code> = atributo único. A tabela <code>jogo_categoria</code> resolve a associação muitos-para-muitos entre jogos e categorias por meio de uma chave primária composta por <code>jogo_id</code> e <code>categoria_id</code>.

[Consultar o modelo relacional completo, o mapeamento das nove chaves estrangeiras e as cardinalidades](docs/modelo-relacional.md).

<details>
<summary><strong>Ver evidência do modelo relacional no PostgreSQL</strong></summary>

![Modelo relacional registrado no DBeaver](docs/evidencias/BDII/BD02-modelo-relacional-koda.png)

**Figura 7 — Diagrama ER registrado no DBeaver.** Fonte: evidência do projeto.

</details>

### 5.2 Normalização e integridade

A documentação justifica a organização do modelo em Primeira, Segunda e Terceira Formas Normais:

- **1FN:** os atributos armazenam valores individuais; listas de categorias e itens não ficam dentro de uma única coluna.
- **2FN:** a tabela associativa <code>jogo_categoria</code> utiliza chave composta e não possui atributos não-chave dependentes de apenas parte dessa chave.
- **3FN:** informações descritivas de usuários, jogos e categorias permanecem em suas próprias tabelas, evitando cópias desnecessárias em pedidos e pagamentos.

O esquema utiliza chaves primárias, nove chaves estrangeiras, restrições de unicidade e verificações <code>CHECK</code>. As FKs usam <code>ON DELETE RESTRICT</code>. O preço registrado em <code>item_pedido.preco_unitario</code> preserva o valor histórico da compra, mesmo quando o preço atual do jogo é alterado.

O modelo também documenta valores consolidados, como <code>pedido.valor_total</code> e <code>pagamento.valor</code>. A procedure de confirmação compara esses valores com a soma dos itens antes da aprovação. Algumas regras de negócio dependem da lógica da aplicação e das rotinas SQL, não apenas das restrições isoladas das tabelas.

## 6. Implementação do banco de dados e consultas SQL

A criação e a evolução do banco estão organizadas em scripts versionados na pasta <code>sql/</code>. Os arquivos originais permanecem nessa pasta e são acessados pelos links abaixo.

### 6.1 Scripts de criação e estrutura

| Script | Finalidade |
|---|---|
| [00_criar_banco.sql](sql/00_criar_banco.sql) | Criação do banco de dados <code>koda</code>. |
| [01_tabelas.sql](sql/01_tabelas.sql) | Criação das nove tabelas, relacionamentos e restrições. |
| [02_indices.sql](sql/02_indices.sql) | Índices complementares para consultas frequentes. |
| [03_dados_exemplo.sql](sql/03_dados_exemplo.sql) | Inserção de dados fictícios para demonstração. |
| [04_views.sql](sql/04_views.sql) | Criação das visões gerenciais. |
| [05_triggers.sql](sql/05_triggers.sql) | Gatilhos de auditoria e liberação da biblioteca. |
| [06_procedures.sql](sql/06_procedures.sql) | Procedures de confirmação de pagamento e cancelamento. |
| [07_permissoes.sql](sql/07_permissoes.sql) | Usuários, grupos e privilégios do PostgreSQL. |
| [08_relatorios.sql](sql/08_relatorios.sql) | Consultas SELECT utilizadas nos relatórios. |
| [09_testes.sql](sql/09_testes.sql) | Cenários de testes SQL. |
| [10_validar_modelo.sql](sql/10_validar_modelo.sql) | Consultas de validação estrutural, sem alteração dos dados. |
| [11 a 16 — migrações](sql/) | Evoluções de perfil, capas, catálogo ADMIN, auditoria, permissões da API e edição de jogos. |

A criação da base deve ser executada conectada ao banco administrativo <code>postgres</code>. A criação das tabelas e os demais scripts são executados no banco <code>koda</code>. Para bancos já existentes, as migrações necessárias estão documentadas separadamente.

### 6.2 Views e relatórios

O script [04_views.sql](sql/04_views.sql) cria três visões gerenciais:

- <code>vw_jogos_mais_vendidos</code>: reúne unidades vendidas e receita por jogo;
- <code>vw_vendas_detalhadas</code>: apresenta informações de vendas, clientes e jogos;
- <code>vw_faturamento_mensal</code>: consolida pedidos pagos e faturamento por mês.

O script [08_relatorios.sql](sql/08_relatorios.sql) contém seis consultas SELECT, que abrangem jogos por categoria, vendas por cliente, faturamento mensal, ranking de jogos, biblioteca dos clientes e detalhes das vendas. Os relatórios são executados diretamente no PostgreSQL, por DBeaver ou <code>psql</code>; não correspondem a telas ou endpoints REST do React.

Exemplo de consulta de faturamento mensal:

```sql
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal
ORDER BY mes DESC;
```

[Consultar os seis SELECTs completos](sql/08_relatorios.sql) · [Consultar a criação das três VIEWs](sql/04_views.sql).

### 6.3 Procedures, triggers e auditoria

O script [06_procedures.sql](sql/06_procedures.sql) define duas procedures principais:

- <code>sp_confirmar_pagamento(p_pagamento_id)</code>: verifica pagamento pendente, pedido aberto, existência de itens e consistência dos valores antes de aprovar o pagamento e alterar o pedido para <code>PAGO</code>.
- <code>sp_cancelar_pedido(p_pedido_id)</code>: permite cancelar pedido que esteja em <code>ABERTO</code>, conforme as regras implementadas.

O script [05_triggers.sql](sql/05_triggers.sql) define gatilhos para registrar operações de pagamento na tabela <code>auditoria_pagamento</code> e liberar os jogos na biblioteca quando o pedido passa para <code>PAGO</code>, sem duplicar registros.

### 6.4 Perfis e privilégios

O script [07_permissoes.sql](sql/07_permissoes.sql) estabelece grupos e usuários para separar operações da aplicação, consultas e auditoria. As migrações complementares ajustam os privilégios necessários para o catálogo administrativo, as rotinas de auditoria e as operações da API. As permissões da conta da aplicação não incluem atualização direta dos estados de pedidos e pagamentos.

### 6.5 Gerenciamento administrativo de jogos

A área administrativa permite cadastrar, consultar, editar e desativar logicamente jogos. O endpoint <code>PUT /api/admin/jogos/{id}</code> permite alterar título, descrição, preço, imagem e categoria existente. A edição atualiza o jogo e seus vínculos de categoria de forma transacional. A desativação lógica preserva registros históricos de pedidos e biblioteca.

A migração [16_edicao_jogos.sql](sql/16_edicao_jogos.sql) concede os privilégios específicos para a edição dos campos permitidos e a substituição dos vínculos de categoria.

## 7. Dicionário de dados

O dicionário descreve as **48 colunas das nove tabelas**, incluindo tipo de dado, possibilidade de <code>NULL</code>, chaves, padrões e regras de integridade.

| Tabela | Finalidade |
|---|---|
| <code>usuario</code> | Dados de conta, credenciais protegidas, perfil e nickname opcional. |
| <code>jogo</code> | Catálogo, título, descrição, preço, imagem e situação ativa/inativa. |
| <code>categoria</code> | Categorias disponíveis para classificar jogos. |
| <code>jogo_categoria</code> | Associação entre jogos e categorias. |
| <code>pedido</code> | Comprador, estado, total e datas do pedido. |
| <code>item_pedido</code> | Jogos pertencentes a cada pedido e preços históricos. |
| <code>pagamento</code> | Registro e estado do pagamento fictício. |
| <code>biblioteca</code> | Jogos disponibilizados ao usuário após a compra aprovada. |
| <code>auditoria_pagamento</code> | Registro de inserções e alterações dos pagamentos. |

[Consultar o dicionário de dados como arquivo independente](docs/dicionario-de-dados.md).

<details>
<summary><strong>Exibir o dicionário completo — nove tabelas e 48 colunas</strong></summary>


Referência do esquema PostgreSQL definido em [sql/01_tabelas.sql](sql/01_tabelas.sql). São **9 tabelas e 48 colunas** após a adição de `usuario.apelido` (migração [`sql/11_apelido_usuario.sql`](sql/11_apelido_usuario.sql) para bancos existentes). A coluna **Nulo?** indica se o valor `NULL` é permitido.

## 1. `usuario`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; `GENERATED ALWAYS AS IDENTITY` |
| `nome` | `VARCHAR(120)` | Não | `CHECK (length(trim(nome)) >= 2)` |
| `apelido` | `VARCHAR(32)` | Sim | Nome de exibição opcional; validado pela API (3 a 32 caracteres, letras/números, `_`, `-`, `.`) |
| `email` | `VARCHAR(180)` | Não | `UNIQUE` |
| `senha_hash` | `VARCHAR(255)` | Não | Campo obrigatório para hash de senha |
| `perfil` | `VARCHAR(15)` | Não | Padrão `CLIENTE`; `CHECK IN ('CLIENTE','ADMIN')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 2. `jogo`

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

## 3. `categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `nome` | `VARCHAR(70)` | Não | `UNIQUE` |
| `slug` | `VARCHAR(80)` | Não | `UNIQUE` |

## 4. `jogo_categoria`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `jogo_id` | `BIGINT` | Não | PK composta; FK para `jogo(id)` |
| `categoria_id` | `BIGINT` | Não | PK composta; FK para `categoria(id)` |

**PK composta:** `(jogo_id, categoria_id)`.

## 5. `pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `status` | `VARCHAR(15)` | Não | Padrão `ABERTO`; `CHECK IN ('ABERTO','PAGO','CANCELADO')` |
| `valor_total` | `NUMERIC(12,2)` | Não | Padrão `0`; `CHECK (valor_total >= 0)` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 6. `item_pedido`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `preco_unitario` | `NUMERIC(10,2)` | Não | Valor histórico; `CHECK (preco_unitario >= 0)` |

**Unicidade:** `UNIQUE (pedido_id, jogo_id)`.

## 7. `pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pedido_id` | `BIGINT` | Não | FK para `pedido(id)` e `UNIQUE` |
| `forma_pagamento` | `VARCHAR(25)` | Não | Padrão `SIMULADO`; `CHECK (forma_pagamento = 'SIMULADO')` |
| `valor` | `NUMERIC(12,2)` | Não | `CHECK (valor >= 0)` |
| `status` | `VARCHAR(15)` | Não | Padrão `PENDENTE`; `CHECK IN ('PENDENTE','APROVADO','RECUSADO','CANCELADO')` |
| `criado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |
| `atualizado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## 8. `biblioteca`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `usuario_id` | `BIGINT` | Não | FK para `usuario(id)` |
| `jogo_id` | `BIGINT` | Não | FK para `jogo(id)` |
| `adquirido_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

**Unicidade:** `UNIQUE (usuario_id, jogo_id)`.

## 9. `auditoria_pagamento`

| Coluna | Tipo | Nulo? | Chave, padrão e regra |
|---|---|---|---|
| `id` | `BIGINT` | Não | PK; identidade automática |
| `pagamento_id` | `BIGINT` | Não | FK para `pagamento(id)` |
| `operacao` | `VARCHAR(8)` | Não | `CHECK IN ('INSERT','UPDATE')` |
| `status_anterior` | `VARCHAR(15)` | Sim | Nulo na inserção inicial |
| `status_novo` | `VARCHAR(15)` | Não | Estado registrado na auditoria |
| `usuario_banco` | `TEXT` | Não | Usuário da sessão do PostgreSQL |
| `alterado_em` | `TIMESTAMPTZ` | Não | Padrão `now()` |

## Observações de integridade

- As FKs definidas no script usam `ON DELETE RESTRICT`: registros referenciados não podem ser removidos enquanto houver dependentes.
- Os estados válidos são limitados por `CHECK`, enquanto **transições** de negócio (aprovar/cancelar) são controladas pelas procedures.
- O preço de `item_pedido` é histórico; `pedido.valor_total` e `pagamento.valor` são validados contra os itens na confirmação.
- Campos `atualizado_em` recebem `now()` **por padrão na inserção**. Suas alterações posteriores são feitas pelos comandos que implementam a regra de negócio; o padrão sozinho não atualiza a coluna automaticamente.
- O arquivo de criação usa `BIGINT GENERATED ALWAYS AS IDENTITY` em todos os IDs simples. A associação `jogo_categoria` usa PK composta.

**Conferência da estrutura no PostgreSQL:** [10_validar_modelo.sql](sql/10_validar_modelo.sql) (somente consultas, sem alterar dados).

**Modelo relacional:** [diagrama e justificativa de normalização](docs/modelo-relacional.md). **SQL de referência:** [01_tabelas.sql](sql/01_tabelas.sql).


</details>

## 8. Telas do sistema

As capturas apresentam a interface React em seus principais fluxos: catálogo, pedidos, opções demonstrativas de pagamento, carrinho, confirmação simulada, biblioteca e área administrativa. As oito imagens originais permanecem na pasta de evidências.

<details>
<summary><strong>Exibir as oito telas do KODA</strong></summary>

### 8.1 Catálogo de jogos

![Catálogo de jogos](docs/evidencias/koda-interface-2026-11-11/01-catalogo.webp)

**Figura 8 — Catálogo de jogos, com capas, preços, pesquisa e filtros.**

### 8.2 Histórico de pedidos

![Histórico de pedidos](docs/evidencias/koda-interface-2026-11-11/02-pedidos-aberto.png)

**Figura 9 — Histórico de pedidos e pedido em aberto.**

### 8.3 Boleto demonstrativo

![Boleto demonstrativo](docs/evidencias/koda-interface-2026-11-11/03-boleto-demo.png)

**Figura 10 — Documento demonstrativo, sem valor bancário.**

### 8.4 PIX demonstrativo

![PIX demonstrativo](docs/evidencias/koda-interface-2026-11-11/04-pix-demo.png)

**Figura 11 — QR Code ilustrativo e não escaneável.**

### 8.5 Carrinho de compras

![Carrinho de compras](docs/evidencias/koda-interface-2026-11-11/05-carrinho.png)

**Figura 12 — Carrinho de compras e total estimado.**

### 8.6 Pagamento simulado aprovado

![Pagamento simulado aprovado](docs/evidencias/koda-interface-2026-11-11/06-pagamento-aprovado.png)

**Figura 13 — Confirmação de pagamento fictício.**

### 8.7 Biblioteca digital

![Biblioteca digital](docs/evidencias/koda-interface-2026-11-11/07-biblioteca.webp)

**Figura 14 — Biblioteca digital do cliente.**

### 8.8 Área administrativa

![Área administrativa](docs/evidencias/koda-interface-2026-11-11/08-admin.png)

**Figura 15 — Área administrativa para gerenciamento do catálogo.**

</details>

As capturas comprovam os estados visuais apresentados. A comprovação de autorização, persistência, auditoria e comportamento do banco depende dos testes e consultas documentados separadamente.

## 9. Testes e evidências

### 9.1 Testes automatizados Java

A suíte Maven documentada registra **24 testes executados, zero falhas, zero erros e zero testes ignorados**, com resultado <code>BUILD SUCCESS</code>.

| Classe de teste | Quantidade |
|---|---:|
| <code>UsuarioPooTest</code> | 3 |
| <code>UsuarioTest</code> | 2 |
| <code>JogoServiceAdminTest</code> | 9 |
| <code>PedidoServiceCancelamentoTest</code> | 3 |
| <code>UsuarioServiceApelidoTest</code> | 7 |
| **Total** | **24** |

A execução foi registrada no plano de testes. O log integral dessa execução não está anexado ao repositório. O JavaDoc está publicado em [backend/docs/javadoc](backend/docs/javadoc/index.html), com a documentação das classes e operações do backend.

### 9.2 Testes de banco de dados e integração

A documentação registra verificações de estrutura, consultas SQL, permissões, procedures, triggers, auditoria e operações administrativas. O plano de testes distingue os resultados das verificações estruturais do esquema anterior de 47 colunas da estrutura atual, que contém 48 colunas. Os resultados detalhados da validação anterior não são apresentados como se tivessem sido repetidos na estrutura atual.

As evidências de Banco de Dados II incluem capturas das nove tabelas, modelo relacional, consulta JOIN, VIEW de faturamento, auditoria, procedures, permissões, restauração e objetos restaurados.

[Plano de testes e limites das evidências](docs/plano-testes.md) · [Galeria de evidências de Banco de Dados II](docs/evidencias/BDII/README.md) · [Evidências complementares de Programação II](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md).

### 9.3 Backup e restauração

O procedimento documentado utiliza backup lógico do PostgreSQL e restauração em um banco separado. As capturas registram o arquivo de backup, os dados restaurados e a presença de views, triggers e procedures. O log integral da restauração não está anexado ao repositório. O procedimento detalhado está em [Backup e recuperação](docs/backup-restore.md).

## 10. Resultados e discussão

O KODA integra interface React, API Java/Spring Boot e banco de dados PostgreSQL em uma aplicação acadêmica funcional no ambiente local.

**Programação II:** o backend demonstra organização em camadas e orientação a objetos. A hierarquia <code>Usuario</code>, <code>Cliente</code> e <code>Administrador</code> apresenta herança e polimorfismo. Services e repositories separam regras de negócio e persistência. A suíte Maven documentada registra 24 testes aprovados.

**Engenharia de Software I:** foram documentados requisitos funcionais e não funcionais, atores, casos de uso e cinco diagramas UML. A documentação contempla os fluxos de criação e cancelamento de pedidos, pagamento simulado e gerenciamento administrativo de jogos.

**Banco de Dados II:** foram implementadas nove tabelas, 48 colunas, índices, restrições, três views, duas procedures, duas triggers e perfis de acesso. Os scripts contemplam criação, relatórios, auditoria, permissões, validação, migrações e edição administrativa.

Os resultados devem ser interpretados conforme os registros disponíveis. Capturas da interface comprovam estados visuais; testes de API e banco possuem seus próprios registros. Nem todos os cenários negativos e integrados possuem evidências individualizadas.

## 11. Limitações

- O pagamento é inteiramente fictício e não possui integração financeira.
- O boleto e o QR Code de PIX são elementos demonstrativos, não instrumentos de cobrança.
- O projeto não está preparado para exposição em produção ou uso comercial.
- A política de privilégios é acadêmica e requer revisão adicional antes de qualquer exposição externa.
- Nem todos os cenários negativos de integração possuem evidências individualizadas.
- O log integral da restauração do PostgreSQL não está anexado ao repositório.
- A validação detalhada de nove consultas do modelo corresponde ao esquema anterior de 47 colunas; a estrutura atual possui 48 colunas, com a inclusão de <code>usuario.apelido</code>.

## 12. Conclusão

O desenvolvimento do KODA integrou conteúdos de Programação II, Engenharia de Software I e Banco de Dados II em uma plataforma acadêmica de distribuição simulada de jogos digitais. A aplicação reúne interface React, API Java/Spring Boot e banco PostgreSQL, com operações de cadastro, autenticação, catálogo, pedidos, pagamento fictício, biblioteca e gerenciamento administrativo.

Os objetivos propostos foram contemplados no escopo acadêmico documentado: foram definidos requisitos, implementados os principais fluxos da aplicação, elaborados cinco diagramas UML, estruturado um modelo relacional com nove tabelas e 48 colunas, criados scripts SQL para índices, views, procedures, triggers e permissões, além de documentados testes e procedimentos de recuperação.

A integração entre as camadas exigiu manter permissões, regras de negócio e documentação alinhadas às funcionalidades. As limitações registradas delimitam os resultados: trata-se de um protótipo acadêmico, executado em ambiente local, com pagamentos simulados e sem preparação para uso comercial.

Conclui-se que o KODA atingiu seu propósito como projeto acadêmico integrado, permitindo aplicar conceitos de desenvolvimento web, orientação a objetos, modelagem relacional, SQL e documentação de software.

## Referências

EQUIPE KODA. **KODA: plataforma acadêmica de distribuição simulada de jogos digitais**. Repositório do projeto. 2026. Disponível em: <https://github.com/Belloli7/Projeto-Final---KODA->. Acesso em: 16 nov. 2026.

EQUIPE KODA. **Documentação técnica do KODA**. Requisitos, casos de uso, diagramas UML, modelo relacional, dicionário de dados, plano de testes e evidências. Repositório do projeto, 2026. Disponível em: <https://github.com/Belloli7/Projeto-Final---KODA-/tree/main/docs>. Acesso em: 16 nov. 2026.

ORACLE. **Java Platform, Standard Edition & Java Development Kit — Version 17 API Specification**. Disponível em: <https://docs.oracle.com/en/java/javase/17/docs/api/>. Acesso em: 16 nov. 2026.

POSTGRESQL GLOBAL DEVELOPMENT GROUP. **PostgreSQL documentation**. Disponível em: <https://www.postgresql.org/docs/>. Acesso em: 16 nov. 2026.

REACT. **React documentation**. Disponível em: <https://react.dev/learn>. Acesso em: 16 nov. 2026.

SPRING. **Spring Boot 3.5 — Reference documentation**. Disponível em: <https://docs.spring.io/spring-boot/3.5/reference/>. Acesso em: 16 nov. 2026.

VITE. **Getting started — Vite**. Disponível em: <https://vite.dev/guide/>. Acesso em: 16 nov. 2026.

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
│   ├── 15_permissoes_api_pedidos.sql
│   └── 16_edicao_jogos.sql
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

A execução local requer o **PostgreSQL** e o **Spring Boot**. Em desenvolvimento, o frontend utiliza caminhos relativos `/api`, encaminhados pelo proxy do Vite em `localhost:5500` para o Spring Boot em `localhost:8080`. Quando compilado e integrado ao backend, o frontend utiliza a mesma origem da API. A interface React pode ser executada de duas formas: (a) **build estático servido pelo Spring Boot em `http://localhost:8080/`**, após a preparação inicial; ou (b) Vite em `http://localhost:5500/` para desenvolvimento.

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

**Permissões e migrações:** o script [14](sql/14_auditoria_privilegios.sql) protege a auditoria; o [15](sql/15_permissoes_api_pedidos.sql) autoriza a API a atualizar somente o total do pedido; e o [16](sql/16_edicao_jogos.sql) permite editar os campos do jogo e substituir vínculos de categoria, sem autorizar alterações diretas dos estados de pedidos e pagamentos. Um administrador deve executar essas migrações em bancos existentes que ainda não as receberam. As credenciais são locais e não devem ser publicadas.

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

As rotas de cadastro, login e consulta ao catálogo, além de `GET /api/health`, são públicas. As demais rotas da API exigem autenticação JWT e as permissões previstas em `SecurityConfig.java`. A API usa, por padrão, `http://localhost:8080`. As consultas de jogos precisam de uma conexão PostgreSQL válida.

### 4. Abrir a interface React

**Modo recomendado para demonstrar pelo Eclipse (sem PowerShell a cada uso):** na primeira preparação após atualizar os arquivos do GitHub, execute o arquivo [`PREPARAR-KODA-PARA-ECLIPSE.cmd`](PREPARAR-KODA-PARA-ECLIPSE.cmd) na raiz do projeto. Ele instala dependências se preciso, compila o React e copia `dist/` para recursos estáticos do Spring Boot. Em seguida, no Eclipse, atualize o projeto com **F5**, execute `KodaApplication.java` e abra **http://localhost:8080/**. É preciso manter o PostgreSQL funcionando. Após alterar o React ou suas capas, execute novamente o preparo. Consulte o [passo a passo](docs/abrir-interface-pelo-eclipse.md).

**Alternativa para desenvolvimento com Vite (porta 5500):** com PostgreSQL e Spring Boot ativos, execute:

```powershell
cd "frontend koda"
npm.cmd ci
npm.cmd run dev -- --port 5500 --strictPort
```

No macOS/Linux, use `npm ci` e `npm run dev -- --port 5500 --strictPort` (sem `.cmd`). Depois, abra **http://localhost:5500/**.

**Por que a porta 5500?** O Vite está configurado em `frontend koda/vite.config.ts` para iniciar na porta **5500** e encaminhar as chamadas relativas `/api` para `http://localhost:8080` via proxy de desenvolvimento. Por exemplo, o navegador acessa `/api/jogos` na origem do frontend e o Vite repassa a chamada ao Spring Boot. Quando servido pelo Java na porta 8080, não é preciso esse proxy.

**Conferência da integração:** acesse **http://localhost:8080/api/jogos** e compare os dados da API com o catálogo. As capas são armazenadas em [`frontend koda/public/capas/`](frontend%20koda/public/capas/), e seus caminhos são registrados no banco em `jogo.imagem_url`. O arquivo [`catalogoVisual.ts`](frontend%20koda/src/catalogoVisual.ts) não substitui títulos, descrições, categorias ou imagens fornecidos pela API; assim, as edições administrativas aparecem no catálogo. Para bancos existentes que ainda não possuem as capas e descrições configuradas, execute o [script SQL 12](sql/12_capas_descricoes_jogos.sql).

**Falha de integração:** se a API falhar, o React exibe a mensagem **“API indisponível. Não foi possível carregar os jogos.”**. Confira PostgreSQL, API Java em `8080` e o modo de execução usado.

**Interface oficial:** a pasta [`frontend koda/`](frontend%20koda/) contém o React e as capas JPEG em `public/capas/`. O build gerado localmente em `backend/src/main/resources/static/` é ignorado pelo Git e deve ser recompilado após alterações na interface.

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

O relatório acadêmico integrado está apresentado neste README. Os arquivos técnicos, fontes editáveis, scripts e evidências permanecem organizados nas pastas originais do repositório.

| Área | Arquivos e materiais |
|---|---|
| **Relatório acadêmico** | Conteúdo acadêmico nesta página, da seção Resumo até Referências. |
| **Programação II** | [Código Java](backend/src/main/java/br/edu/unoesc/koda/) · [Testes JUnit](backend/src/test/java/) · [JavaDoc](backend/docs/javadoc/index.html) · [Evidências](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| **Engenharia de Software I** | [Requisitos](docs/requisitos.md) · [Casos de uso](docs/casos-de-uso.md) · [Fontes UML](docs/uml/) · [Planejamento](docs/planejamento.md) |
| **Banco de Dados II** | [Modelo relacional](docs/modelo-relacional.md) · [Dicionário de dados](docs/dicionario-de-dados.md) · [Scripts SQL](sql/) · [Backup e restauração](docs/backup-restore.md) · [Evidências](docs/evidencias/BDII/README.md) |

## Segurança e cuidados de execução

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
