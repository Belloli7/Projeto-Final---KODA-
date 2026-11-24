<div align="center">

<img src="docs/imagens/koda-readme-banner.svg" alt="KODA — Sua próxima aventura começa aqui" width="100%" />

<br />

**Plataforma acadêmica de distribuição simulada de jogos digitais**

[![Estado](https://img.shields.io/badge/ESTADO-FINALIZADO-a98aff?style=for-the-badge&labelColor=171529)](docs/planejamento.md)
[![Semestre](https://img.shields.io/badge/UNOESC-2026%2F02-e57bc7?style=for-the-badge&labelColor=171529)](#resumo)
[![Java](https://img.shields.io/badge/JAVA-17-a98aff?style=flat-square&labelColor=171529)](backend/)
[![Spring Boot](https://img.shields.io/badge/SPRING%20BOOT-3.5.6-a98aff?style=flat-square&labelColor=171529)](backend/pom.xml)
[![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-14%2B-e57bc7?style=flat-square&labelColor=171529)](sql/)

**Trabalho Final Integrado**  
Programação II · Engenharia de Software I · Banco de Dados II  
Ciência da Computação — Universidade do Oeste de Santa Catarina (UNOESC)  
Campus São Miguel do Oeste · 2026/02

[Resumo](#resumo) · [Introdução](#1-introdução) · [Modelo de negócio](#2-modelo-de-negócio-e-requisitos) · [Tecnologias](#3-tecnologias-e-arquitetura) · [Diagramas UML](#4-modelagem-e-diagramas-uml) · [Banco de dados](#5-modelagem-do-banco-de-dados) · [Telas](#8-telas-do-sistema) · [Testes](#9-testes-e-evidências) · [Conclusão](#12-conclusão)

[Instalação](#instalação-e-execução) · [Documentação](#documentação-e-entregas) · [Segurança](#segurança-e-cuidados-de-execução) · [Equipe](#equipe)

</div>

# KODA: desenvolvimento de uma plataforma acadêmica para distribuição simulada de jogos digitais

**Autores:** Gabriel Klein; Pedro Belloli; Alex De Bortoli; Guilherme Bertol  
**Instituição:** Universidade do Oeste de Santa Catarina (UNOESC) — Campus São Miguel do Oeste  
**Curso:** Ciência da Computação  
**Trabalho:** Trabalho Final Integrado — Programação II, Engenharia de Software I e Banco de Dados II

---

## Resumo

<p align="justify">Este relatório apresenta o desenvolvimento do KODA, uma plataforma acadêmica de distribuição simulada de jogos digitais. O sistema integra uma interface web em React e TypeScript, uma API em Java com Spring Boot e um banco de dados PostgreSQL. Reúne catálogo de jogos, pesquisa, filtros, cadastro e autenticação de usuários, carrinho, criação e acompanhamento de pedidos, pagamento fictício, biblioteca digital e gerenciamento administrativo do catálogo. A camada de dados contempla modelo relacional, restrições de integridade, índices, visões, procedimentos armazenados, gatilhos, auditoria e perfis de acesso. A documentação reúne cinco diagramas UML, scripts SQL, dicionário de dados, telas do sistema e registros de testes. A suíte automatizada Java documentada contém 24 testes, sem falhas ou erros na execução registrada. O pagamento é exclusivamente demonstrativo, sem cobrança financeira ou integração bancária. O projeto demonstra a integração de conceitos de programação orientada a objetos, engenharia de software e banco de dados em um protótipo acadêmico.</p>

**Palavras-chave:** desenvolvimento de software; Java; React; PostgreSQL; jogos digitais.

## Abstract

<p align="justify">This report presents the development of KODA, an academic platform for the simulated distribution of digital games. The system integrates a React and TypeScript web interface, a Java and Spring Boot API, and a PostgreSQL database. Its features include a game catalog, search and filters, user registration and authentication, a shopping cart, order creation and tracking, fictitious payment, a digital library, and administrative catalog management. The data layer includes a relational model, integrity constraints, indexes, views, stored procedures, triggers, auditing, and access profiles. The documentation includes five UML diagrams, SQL scripts, a data dictionary, system screens, and test records. The documented Java automated test suite contains 24 tests, with no failures or errors in the recorded execution. Payment is demonstrative only and does not involve actual charges or banking integration.</p>

**Keywords:** software development; Java; React; PostgreSQL; digital games.

## 1. Introdução

<p align="justify">A distribuição digital de jogos envolve operações como apresentação de produtos, consulta de informações, gerenciamento de contas, registro de compras e disponibilização dos itens adquiridos. Mesmo em uma aplicação acadêmica, essas operações exigem integração entre interface, regras de negócio e armazenamento persistente, além de mecanismos para controlar o acesso e preservar a consistência das informações.</p>

<p align="justify">O KODA foi desenvolvido como uma plataforma acadêmica de distribuição simulada de jogos digitais. A proposta reúne, em uma única aplicação, catálogo de jogos, funcionalidades de conta de usuário, carrinho, pedidos, confirmação fictícia de pagamento e biblioteca digital. O projeto também contempla uma área administrativa para gerenciamento do catálogo e uma estrutura de banco de dados voltada ao registro das operações e à geração de relatórios.</p>

<p align="justify">O desenvolvimento integra conteúdos de três disciplinas do curso de Ciência da Computação: Programação II, Engenharia de Software I e Banco de Dados II. A implementação contempla a comunicação entre frontend e API, persistência em banco relacional e regras para pedidos, pagamentos simulados, permissões e auditoria.</p>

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

<p align="justify">O escopo é acadêmico. Jogos, compras e pagamentos são fictícios. O sistema não realiza cobranças reais, não coleta dados de cartão e não possui integração com bancos ou instituições de pagamento. Portanto, não deve ser considerado pronto para uso em produção.</p>

### 1.1 Metodologia de desenvolvimento

<p align="justify">O trabalho foi conduzido por etapas: definição do escopo e dos requisitos; modelagem dos casos de uso, diagramas UML e banco relacional; implementação da API Java/Spring Boot, da interface React/TypeScript e das rotinas PostgreSQL; integração entre as camadas; e registro dos testes e da documentação. As frentes foram distribuídas entre os integrantes conforme as responsabilidades descritas no <a href="docs/planejamento.md">planejamento</a>. A comunicação e o alinhamento ocorreram no grupo de WhatsApp, enquanto o GitHub foi utilizado para versionar código e documentos. O acompanhamento das tarefas é apresentado no <a href="docs/kanban.md">Kanban documental</a>, sem atribuir ao projeto sprints ou cerimônias não registradas. A verificação reuniu testes Maven/JUnit, consultas e verificações PostgreSQL, cenários locais de integração e capturas, sempre distinguindo resultados executados de evidências ainda não publicadas.</p>

## 2. Modelo de negócio e requisitos

### 2.1 Descrição do modelo de negócio

<p align="justify">O KODA funciona como uma plataforma de catálogo e aquisição simulada de jogos digitais. O visitante consulta os jogos disponíveis e pode criar uma conta. Após a autenticação, o cliente seleciona jogos, cria pedidos, visualiza opções demonstrativas de pagamento, confirma uma simulação, consulta o histórico e acessa sua biblioteca. O administrador gerencia os jogos disponíveis no catálogo.</p>

Os atores documentados são:

| Ator | Responsabilidade |
|---|---|
| Visitante | Consultar o catálogo e cadastrar uma conta. |
| Cliente | Autenticar-se, criar e cancelar pedidos abertos, simular pagamentos e consultar pedidos e biblioteca. |
| Administrador | Verificar autorização e cadastrar, consultar, editar e desativar jogos. |
| Auditor técnico | Consultar registros de auditoria e relatórios autorizados no PostgreSQL. |
| Operador técnico | Executar atividades de configuração de acesso, backup e restauração do banco. |

<p align="justify">O boleto é demonstrativo e não possui linha digitável ou código de barras bancário. O QR Code de PIX é ilustrativo e não escaneável. As opções visuais não realizam pagamentos; a confirmação ocorre por uma operação fictícia da API.</p>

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

<p align="justify">Consulte <a href="docs/requisitos.md">os requisitos do sistema</a> e a <a href="#documentação-e-entregas">documentação técnica</a>.</p>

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

<p align="justify">As regras de negócio são aplicadas pelos serviços Java e pelas rotinas SQL do PostgreSQL. Consulte a <a href="docs/requisitos.md">especificação de requisitos e regras de negócio</a>.</p>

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

<p align="justify">O Java 17 é a versão mínima configurada para o backend; as versões das demais ferramentas estão nos respectivos arquivos de configuração do projeto.</p>

### Arquitetura

<p align="justify">O sistema utiliza uma arquitetura web em camadas. O navegador acessa a API via HTTP/JSON; a API concentra as regras do aplicativo e usa a camada de persistência para consultar e modificar o banco.</p>

```mermaid
flowchart LR
    A["Navegador<br/>React, TypeScript e Vite"] -->|HTTP / JSON| B["API Java<br/>Spring Boot"]
    B --> C["Persistência<br/>Spring JDBC"]
    C --> D[("PostgreSQL")]
```

<p align="justify">A organização do backend separa controllers, services, repositories e models. Os controllers recebem as requisições HTTP; os services concentram as regras de negócio; os repositories executam operações de persistência por Spring JDBC; e os models representam as entidades e estruturas utilizadas pela aplicação. A interface React consome a API por HTTP/JSON, enquanto o PostgreSQL mantém os dados e executa rotinas SQL.</p>

## 4. Modelagem e diagramas UML

<p align="justify">A documentação apresenta cinco diagramas UML: casos de uso, sequência, atividades, estados e classes. Cada representação visual possui uma fonte PlantUML editável no repositório.</p>

<details>
<summary><strong>Exibir os cinco diagramas UML</strong></summary>

### 4.1 Diagrama de casos de uso

<p align="justify">Representa os cinco atores e os 14 casos de uso associados aos requisitos RF01 a RF14. Relatórios, auditoria e backup aparecem como atividades técnicas, não como telas públicas da aplicação.</p>

![Diagrama de casos de uso com os atores e funcionalidades do KODA](docs/imagens/casos-de-uso-koda.svg)

**Figura 1 — Diagrama de casos de uso.** Fonte: elaborado pela equipe.

Fonte editável: [casos-de-uso.puml](docs/uml/casos-de-uso.puml) · [descrição dos casos de uso](docs/casos-de-uso.md).

### 4.2 Diagrama de sequência

<p align="justify">Representa a criação de um pedido e a confirmação posterior do pagamento simulado. O cliente envia <code>POST /api/pedidos</code>; em uma segunda requisição, aciona <code>POST /api/pedidos/{pedidoId}/pagamento</code>. O fluxo envolve controllers, services, repositories e PostgreSQL. A confirmação verifica os estados e valores; triggers registram a auditoria e liberam os jogos na biblioteca quando o pedido passa para <code>PAGO</code>.</p>

![Diagrama de sequência da criação de pedidos e confirmação de pagamentos simulados](docs/imagens/koda-diagrama-de-sequencia.svg)

**Figura 2 — Diagrama de sequência da criação do pedido e pagamento simulado.** Fonte: elaborado pela equipe.

Fonte editável: [sequencia.puml](docs/uml/sequencia.puml) · [descrição do diagrama](docs/diagrama-sequencia.md).

### 4.3 Diagrama de atividades

<p align="justify">Apresenta o fluxo de compra em raias de responsabilidade do cliente, backend Java e PostgreSQL, incluindo validações, criação do pedido e confirmação posterior do pagamento.</p>

![Diagrama de atividades do fluxo de compra, validação e pagamento simulado](docs/imagens/koda-diagrama-de-atividades.svg)

**Figura 3 — Diagrama de atividades da compra e do pagamento simulado.** Fonte: elaborado pela equipe.

Fonte editável: [atividades.puml](docs/uml/atividades.puml) · [descrição do diagrama](docs/diagrama-atividades.md).

### 4.4 Diagrama de estados

<p align="justify">Descreve o ciclo de vida do pedido. O estado inicial é <code>ABERTO</code>; após confirmação válida, o pedido pode passar para <code>PAGO</code>; quando o titular solicita o cancelamento permitido, pode passar para <code>CANCELADO</code>. Os estados finais não representam exclusão dos registros.</p>

![Diagrama de estados do pedido: aberto, pago e cancelado](docs/imagens/koda-diagrama-de-estados.svg)

**Figura 4 — Diagrama de estados do pedido.** Fonte: elaborado pela equipe.

Fonte editável: [estados.puml](docs/uml/estados.puml) · [descrição do diagrama](docs/diagrama-estados.md).

**Figura 5 — Diagrama de classes.** Fonte: elaborado pela equipe.

<p align="justify">Apresenta os modelos de domínio e componentes principais do backend. A classe abstrata <code>Usuario</code> contém atributos comuns e o método abstrato <code>getPerfil()</code>. <code>Cliente</code> e <code>Administrador</code> herdam de <code>Usuario</code> e sobrescrevem esse método, demonstrando herança e polimorfismo. O diagrama também apresenta <code>Jogo</code>, <code>Pedido</code>, <code>ItemPedido</code>, <code>Pagamento</code> e os componentes de controller, service e repository.</p>

![Diagrama de classes com entidades, relacionamentos e componentes do backend KODA](docs/imagens/koda-diagrama-de-classes.svg)

**Figura 5 — Diagrama de classes.**

Fonte editável: [classes.puml](docs/uml/classes.puml) · [descrição do diagrama](docs/diagrama-classes.md).

</details>

## 5. Modelagem do banco de dados

<p align="justify">O banco PostgreSQL está organizado em <strong>nove tabelas e 48 colunas</strong>: <code>usuario</code>, <code>jogo</code>, <code>categoria</code>, <code>jogo_categoria</code>, <code>pedido</code>, <code>item_pedido</code>, <code>pagamento</code>, <code>biblioteca</code> e <code>auditoria_pagamento</code>.</p>

### 5.1 Diagrama do modelo relacional

<p align="justify">O diagrama apresenta as nove relações, seus atributos, chaves primárias, chaves estrangeiras e cardinalidades.</p>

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

<p align="justify">A documentação justifica a organização do modelo em Primeira, Segunda e Terceira Formas Normais:</p>

- **1FN:** os atributos armazenam valores individuais; listas de categorias e itens não ficam dentro de uma única coluna.
- **2FN:** a tabela associativa <code>jogo_categoria</code> utiliza chave composta e não possui atributos não-chave dependentes de apenas parte dessa chave.
- **3FN:** informações descritivas de usuários, jogos e categorias permanecem em suas próprias tabelas, evitando cópias desnecessárias em pedidos e pagamentos.

<p align="justify">O esquema utiliza chaves primárias, nove chaves estrangeiras, restrições de unicidade e verificações <code>CHECK</code>. As FKs usam <code>ON DELETE RESTRICT</code>. O preço registrado em <code>item_pedido.preco_unitario</code> preserva o valor histórico da compra, mesmo quando o preço atual do jogo é alterado.</p>

<p align="justify">O modelo também documenta valores consolidados, como <code>pedido.valor_total</code> e <code>pagamento.valor</code>. A procedure de confirmação compara esses valores com a soma dos itens antes da aprovação. Algumas regras de negócio dependem da lógica da aplicação e das rotinas SQL, não apenas das restrições isoladas das tabelas.</p>

## 6. Implementação do banco de dados e consultas SQL

<p align="justify">A criação e a evolução do banco estão organizadas em scripts versionados na pasta <code>sql/</code>. Os arquivos originais permanecem nessa pasta e são acessados pelos links abaixo.</p>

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

<p align="justify">A criação da base deve ser executada conectada ao banco administrativo <code>postgres</code>. A criação das tabelas e os demais scripts são executados no banco <code>koda</code>. Para bancos já existentes, as migrações necessárias estão documentadas separadamente.</p>

### 6.2 Views e relatórios

O script [04_views.sql](sql/04_views.sql) cria três visões gerenciais:

- <code>vw_jogos_mais_vendidos</code>: reúne unidades vendidas e receita por jogo;
- <code>vw_vendas_detalhadas</code>: apresenta informações de vendas, clientes e jogos;
- <code>vw_faturamento_mensal</code>: consolida pedidos pagos e faturamento por mês.

<p align="justify">O script <a href="sql/08_relatorios.sql">08_relatorios.sql</a> contém seis consultas SELECT, que abrangem jogos por categoria, vendas por cliente, faturamento mensal, ranking de jogos, biblioteca dos clientes e detalhes das vendas. Os relatórios são executados diretamente no PostgreSQL, por DBeaver ou <code>psql</code>; não correspondem a telas ou endpoints REST do React.</p>

Exemplo de consulta de faturamento mensal:

```sql
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal
ORDER BY mes DESC;
```

[Consultar os seis SELECTs completos](sql/08_relatorios.sql) · [Consultar a criação das três VIEWs](sql/04_views.sql).

### 6.3 Procedures, triggers e auditoria

<p align="justify">O script <a href="sql/06_procedures.sql">06_procedures.sql</a> define duas procedures principais:</p>

- <code>sp_confirmar_pagamento(p_pagamento_id)</code>: verifica pagamento pendente, pedido aberto, existência de itens e consistência dos valores antes de aprovar o pagamento e alterar o pedido para <code>PAGO</code>.
- <code>sp_cancelar_pedido(p_pedido_id)</code>: permite cancelar pedido que esteja em <code>ABERTO</code>, conforme as regras implementadas.

<p align="justify">O script <a href="sql/05_triggers.sql">05_triggers.sql</a> define gatilhos para registrar operações de pagamento na tabela <code>auditoria_pagamento</code> e liberar os jogos na biblioteca quando o pedido passa para <code>PAGO</code>, sem duplicar registros.</p>

### 6.4 Perfis e privilégios

<p align="justify">O script <a href="sql/07_permissoes.sql">07_permissoes.sql</a> estabelece grupos e usuários para separar operações da aplicação, consultas e auditoria. As migrações complementares ajustam os privilégios necessários para o catálogo administrativo, as rotinas de auditoria e as operações da API. As permissões da conta da aplicação não incluem atualização direta dos estados de pedidos e pagamentos.</p>

### 6.5 Gerenciamento administrativo de jogos

<p align="justify">A área administrativa permite cadastrar, consultar, editar e desativar logicamente jogos. O endpoint <code>PUT /api/admin/jogos/{id}</code> permite alterar título, descrição, preço, imagem e categoria existente. A edição atualiza o jogo e seus vínculos de categoria de forma transacional. A desativação lógica preserva registros históricos de pedidos e biblioteca.</p>

<p align="justify">A migração <a href="sql/16_edicao_jogos.sql">16_edicao_jogos.sql</a> concede os privilégios específicos para a edição dos campos permitidos e a substituição dos vínculos de categoria. Em 20/11/2026, um teste positivo pelo painel ADMIN alterou o preço de Noite no Farol (ID 4) de R$ 39,90 para R$ 40,90, com resposta <code>PUT /api/admin/jogos/4</code> HTTP 200. A consulta PostgreSQL confirmou a atualização do catálogo e a preservação dos três preços históricos em <code>item_pedido</code>; em seguida, o preço original foi restaurado. O <a href="docs/evidencias/edicao-admin-preco.md">registro da evidência HTTP e SQL</a> descreve os resultados e os limites do teste.</p>

## 7. Dicionário de dados

<p align="justify">O dicionário descreve as <strong>48 colunas das nove tabelas</strong>, incluindo tipo de dado, possibilidade de <code>NULL</code>, chaves, padrões e regras de integridade.</p>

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


<p align="justify">O detalhamento de todos os campos, tipos, nulidade, chaves, padrões e regras está disponível no <a href="docs/dicionario-de-dados.md">dicionário de dados completo</a>, que permanece na pasta de documentação.</p>

## 8. Telas do sistema

<p align="justify">As capturas apresentam a interface React em seus principais fluxos: catálogo, pedidos, opções demonstrativas de pagamento, carrinho, confirmação simulada, biblioteca e área administrativa. As oito imagens originais permanecem na pasta de evidências.</p>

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

<p align="justify">As capturas comprovam os estados visuais apresentados. A comprovação de autorização, persistência, auditoria e comportamento do banco depende dos testes e consultas documentados separadamente.</p>

## 9. Testes e evidências

### 9.1 Testes automatizados Java

<p align="justify">A suíte Maven documentada registra <strong>24 testes executados, zero falhas, zero erros e zero testes ignorados</strong>, com resultado <code>BUILD SUCCESS</code>.</p>

| Classe de teste | Quantidade |
|---|---:|
| <code>UsuarioPooTest</code> | 3 |
| <code>UsuarioTest</code> | 2 |
| <code>JogoServiceAdminTest</code> | 9 |
| <code>PedidoServiceCancelamentoTest</code> | 3 |
| <code>UsuarioServiceApelidoTest</code> | 7 |
| **Total** | **24** |

<p align="justify">A suíte Maven foi executada no Eclipse em <strong>20/11/2026</strong>: <strong>24 testes executados, 0 falhas, 0 erros, 0 ignorados e BUILD SUCCESS</strong>. O log integral da execução não está anexado ao repositório. O JavaDoc está publicado em <a href="backend/docs/javadoc/index.html">backend/docs/javadoc</a>, com a documentação das classes e operações do backend.</p>

### 9.2 Testes de banco de dados e integração

<p align="justify">A documentação registra verificações de estrutura, consultas SQL, permissões, procedures, triggers, auditoria e operações administrativas. Em 20/11/2026, os nove testes de <code>sql/10_validar_modelo.sql</code> foram reexecutados no esquema atual de 48 colunas: os testes 1–3 e 5–8 não apontaram divergências, o teste 4 confirmou 9 PK, 9 FK, 7 UNIQUE e 10 CHECK, e o teste 9 listou as dez expressões CHECK esperadas.</p>

<p align="justify">As evidências de Banco de Dados II incluem capturas das nove tabelas, modelo relacional, consulta JOIN, VIEW de faturamento, auditoria, procedures, permissões, restauração e objetos restaurados.</p>

[Plano de testes e limites das evidências](docs/plano-testes.md) · [Galeria de evidências de Banco de Dados II](docs/evidencias/BDII/README.md) · [Evidências complementares de Programação II](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md).

### 9.3 Backup e restauração

<p align="justify">O procedimento documentado utiliza backup lógico do PostgreSQL e restauração em um banco separado. As capturas registram o arquivo de backup, os dados restaurados e a presença de views, triggers e procedures. O log integral da restauração não está anexado ao repositório. O procedimento detalhado está em <a href="docs/backup-restore.md">Backup e recuperação</a>.</p>

## 10. Resultados e discussão

<p align="justify">O KODA integra interface React, API Java/Spring Boot e banco de dados PostgreSQL em uma aplicação acadêmica funcional no ambiente local.</p>

**Programação II:** o backend demonstra organização em camadas e orientação a objetos. A hierarquia <code>Usuario</code>, <code>Cliente</code> e <code>Administrador</code> apresenta herança e polimorfismo. Services e repositories separam regras de negócio e persistência. A suíte Maven documentada registra 24 testes aprovados.

**Engenharia de Software I:** foram documentados requisitos funcionais e não funcionais, atores, casos de uso e cinco diagramas UML. A documentação contempla os fluxos de criação e cancelamento de pedidos, pagamento simulado e gerenciamento administrativo de jogos.

**Banco de Dados II:** foram implementadas nove tabelas, 48 colunas, índices, restrições, três views, duas procedures, duas triggers e perfis de acesso. Os scripts contemplam criação, relatórios, auditoria, permissões, validação, migrações e edição administrativa.

<p align="justify">Os resultados devem ser interpretados conforme os registros disponíveis. Capturas da interface comprovam estados visuais; testes de API e banco possuem seus próprios registros. Nem todos os cenários negativos e integrados possuem evidências individualizadas.</p>

## 11. Limitações

- O pagamento é inteiramente fictício e não possui integração financeira.
- O boleto e o QR Code de PIX são elementos demonstrativos, não instrumentos de cobrança.
- O projeto não está preparado para exposição em produção ou uso comercial.
- A política de privilégios é acadêmica e requer revisão adicional antes de qualquer exposição externa.
- Nem todos os cenários negativos de integração possuem evidências individualizadas.
- O log integral da restauração do PostgreSQL não está anexado ao repositório.
- A validação detalhada das nove consultas do modelo foi reexecutada em 20/11/2026 sobre a estrutura atual de 48 colunas, incluindo <code>usuario.apelido</code>, sem divergências nos resultados conferidos.

## 12. Conclusão

<p align="justify">O desenvolvimento do KODA integrou conteúdos de Programação II, Engenharia de Software I e Banco de Dados II em uma plataforma acadêmica de distribuição simulada de jogos digitais. A aplicação reúne interface React, API Java/Spring Boot e banco PostgreSQL, com operações de cadastro, autenticação, catálogo, pedidos, pagamento fictício, biblioteca e gerenciamento administrativo.</p>

<p align="justify">Os objetivos propostos foram contemplados no escopo acadêmico documentado: foram definidos requisitos, implementados os principais fluxos da aplicação, elaborados cinco diagramas UML, estruturado um modelo relacional com nove tabelas e 48 colunas, criados scripts SQL para índices, views, procedures, triggers e permissões, além de documentados testes e procedimentos de recuperação.</p>

<p align="justify">A integração entre as camadas exigiu manter permissões, regras de negócio e documentação alinhadas às funcionalidades. As limitações registradas delimitam os resultados: trata-se de um protótipo acadêmico, executado em ambiente local, com pagamentos simulados e sem preparação para uso comercial.</p>

<p align="justify">Conclui-se que o KODA atingiu seu propósito como projeto acadêmico integrado, permitindo aplicar conceitos de desenvolvimento web, orientação a objetos, modelagem relacional, SQL e documentação de software.</p>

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

<details>
<summary><strong>Exibir a estrutura resumida do repositório</strong></summary>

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

</details>

## Instalação e execução

<p align="justify">A execução local requer o <strong>PostgreSQL</strong> e o <strong>Spring Boot</strong>. Em desenvolvimento, o frontend utiliza caminhos relativos <code>/api</code>, encaminhados pelo proxy do Vite em <code>localhost:5500</code> para o Spring Boot em <code>localhost:8080</code>. Quando compilado e integrado ao backend, o frontend utiliza a mesma origem da API. A interface React pode ser executada de duas formas: (a) <strong>build estático servido pelo Spring Boot em <code>http://localhost:8080/</code></strong>, após a preparação inicial; ou (b) Vite em <code>http://localhost:5500/</code> para desenvolvimento.</p>

<details>
<summary><strong>Exibir pré-requisitos, instalação, execução e backup</strong></summary>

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

<p align="justify">Em uma <strong>instalação nova</strong>, execute o script 00 para criar o banco e, dentro de <code>koda</code>, os scripts 01 a 08 e depois 11 a 16 (perfil, capas, ADMIN, auditoria, permissões de pedidos e edição). Os scripts 09 e 10 são de <strong>testes e validação</strong>. Para um banco existente, não recrie tabelas: aplique somente as migrações de 11 a 16 que ainda faltarem. Use <code>postgres</code> para administração/migrações e <code>koda_api</code> para executar o backend.</p>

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

<p align="justify">Para conferir o modelo sem alterá-lo, use <a href="sql/10_validar_modelo.sql">10_validar_modelo.sql</a>, conectado ao banco <code>koda</code>. O <a href="docs/plano-testes.md">plano de testes</a> registra os resultados de validação local.</p>

### 3. Iniciar a API Spring Boot

<p align="justify">Configure as variáveis de ambiente indicadas em <a href=".env.example"><code>.env.example</code></a> e <strong><code>JWT_SECRET</code></strong>, que deve ser uma chave própria codificada em Base64, correspondente a <strong>32 bytes</strong>. No Eclipse, execute <code>KodaApplication.java</code> com as variáveis configuradas no ambiente de execução. Um exemplo alternativo de sessão de terminal Unix/macOS:</p>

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

<p align="justify">No Eclipse, configure <code>DB_USER=koda_api</code>, <code>DB_PASSWORD</code> e <code>JWT_SECRET</code> em <strong>Run Configurations → KodaApplication → Environment</strong>. Reserve <code>postgres</code> para a administração do DBeaver; não use o superusuário como conta da API. No PowerShell, as variáveis podem ser definidas com <code>$env:DB_HOST="localhost"</code> e assim por diante. Nunca publique senhas ou chaves no Git.</p>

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

<p align="justify">As rotas de cadastro, login e consulta ao catálogo, além de <code>GET /api/health</code>, são públicas. As demais rotas da API exigem autenticação JWT e as permissões previstas em <code>SecurityConfig.java</code>. A API usa, por padrão, <code>http://localhost:8080</code>. As consultas de jogos precisam de uma conexão PostgreSQL válida.</p>

### 4. Abrir a interface React

**Modo recomendado para demonstrar pelo Eclipse (sem PowerShell a cada uso):** na primeira preparação após atualizar os arquivos do GitHub, execute o arquivo [`PREPARAR-KODA-PARA-ECLIPSE.cmd`](PREPARAR-KODA-PARA-ECLIPSE.cmd) na raiz do projeto. Ele instala dependências se preciso, compila o React e copia `dist/` para recursos estáticos do Spring Boot. Em seguida, no Eclipse, atualize o projeto com **F5**, execute `KodaApplication.java` e abra **http://localhost:8080/**. É preciso manter o PostgreSQL funcionando. Após alterar o React ou suas capas, execute novamente o preparo. Consulte o [passo a passo](docs/abrir-interface-pelo-eclipse.md).

**Alternativa para desenvolvimento com Vite (porta 5500):** com PostgreSQL e Spring Boot ativos, execute:

```powershell
cd "frontend koda"
npm.cmd ci
npm.cmd run dev -- --port 5500 --strictPort
```

<p align="justify">No macOS/Linux, use <code>npm ci</code> e <code>npm run dev -- --port 5500 --strictPort</code> (sem <code>.cmd</code>). Depois, abra <strong>http://localhost:5500/</strong>.</p>

**Por que a porta 5500?** O Vite está configurado em `frontend koda/vite.config.ts` para iniciar na porta **5500** e encaminhar as chamadas relativas `/api` para `http://localhost:8080` via proxy de desenvolvimento. Por exemplo, o navegador acessa `/api/jogos` na origem do frontend e o Vite repassa a chamada ao Spring Boot. Quando servido pelo Java na porta 8080, não é preciso esse proxy.

**Conferência da integração:** acesse **http://localhost:8080/api/jogos** e compare os dados da API com o catálogo. As capas são armazenadas em [`frontend koda/public/capas/`](frontend%20koda/public/capas/), e seus caminhos são registrados no banco em `jogo.imagem_url`. O arquivo [`catalogoVisual.ts`](frontend%20koda/src/catalogoVisual.ts) não substitui títulos, descrições, categorias ou imagens fornecidos pela API; assim, as edições administrativas aparecem no catálogo. Para bancos existentes que ainda não possuem as capas e descrições configuradas, execute o [script SQL 12](sql/12_capas_descricoes_jogos.sql).

**Falha de integração:** se a API falhar, o React exibe a mensagem **“API indisponível. Não foi possível carregar os jogos.”**. Confira PostgreSQL, API Java em `8080` e o modo de execução usado.

**Interface oficial:** a pasta [`frontend koda/`](frontend%20koda/) contém o React e as capas JPEG em `public/capas/`. O build gerado localmente em `backend/src/main/resources/static/` é ignorado pelo Git e deve ser recompilado após alterações na interface.

### 5. Backup e restauração

<p align="justify">Há scripts de apoio em <a href="scripts/"><code>scripts/</code></a>, e também documentamos a execução pelo DBeaver. A restauração <strong>pode remover objetos no banco de destino</strong>; execute apenas em ambiente separado e descartável. Veja <a href="docs/backup-restore.md">Backup e recuperação</a> antes de realizar qualquer operação.</p>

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

</details>

## Documentação e entregas

<p align="justify">O relatório acadêmico integrado principal está apresentado neste README. O arquivo <a href="docs/artigo/ARTIGO-KODA.md">ARTIGO-KODA.md</a> é mantido como versão complementar de consulta e deve permanecer sincronizado com este relatório. Os arquivos técnicos, fontes editáveis, scripts e evidências permanecem organizados nas pastas originais do repositório.</p>

| Área | Arquivos e materiais |
|---|---|
| **Relatório acadêmico** | Conteúdo acadêmico nesta página, da seção Resumo até Referências. |
| **Programação II** | [Código Java](backend/src/main/java/br/edu/unoesc/koda/) · [Testes JUnit](backend/src/test/java/) · [JavaDoc](backend/docs/javadoc/index.html) · [Evidências](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| **Engenharia de Software I** | [Requisitos](docs/requisitos.md) · [Casos de uso](docs/casos-de-uso.md) · [Fontes UML](docs/uml/) · [Planejamento](docs/planejamento.md) · [Artigo complementar](docs/artigo/ARTIGO-KODA.md) |
| **Banco de Dados II** | [Modelo relacional](docs/modelo-relacional.md) · [Dicionário de dados](docs/dicionario-de-dados.md) · [Scripts SQL](sql/) · [Backup e restauração](docs/backup-restore.md) · [Evidências](docs/evidencias/BDII/README.md) |

## Documentação complementar

Os documentos abaixo auxiliam na compreensão, execução, manutenção e apresentação acadêmica do sistema KODA.

| Documento | Finalidade |
|---|---|
| [Glossário de termos técnicos](docs/glossario.md) | Compreensão dos principais termos utilizados no projeto. |
| [Guia de demonstração](docs/guia-demonstracao.md) | Orientação para a demonstração das funcionalidades. |
| [Solução de problemas](docs/solucao-de-problemas.md) | Identificação e resolução de possíveis problemas de execução. |
| [Melhorias futuras](docs/melhorias-futuras.md) | Propostas de evolução do sistema. |
| [Checklist de apresentação](docs/checklist-apresentacao.md) | Apoio à preparação da entrega e apresentação final. |

## Segurança e cuidados de execução

<p align="justify">O KODA é um projeto acadêmico com autenticação JWT, proteção de senhas por BCrypt e controle de acesso por perfis CLIENTE/ADMIN. As políticas de privilégios do PostgreSQL, os testes de autorização e a organização das credenciais estão documentados nos materiais técnicos. A aplicação deve ser submetida a verificações adicionais de segurança antes de qualquer utilização em produção.</p>

<p align="justify">Não devem ser enviados ao repositório senhas, arquivos <code>.env</code> reais, dados de cartão, backups contendo informações privadas ou outras credenciais. Consulte a <a href="docs/politicas-de-acesso.md">política de acesso</a> e os arquivos de exemplo de configuração.</p>

## Equipe

| Integrante | Responsabilidades no projeto |
|---|---|
| Gabriel Klein | Frontend React e backend |
| Pedro Belloli | Banco de dados PostgreSQL e backend |
| Alex De Bortoli | Artigo acadêmico, diagramas UML e README |
| Guilherme Bertol | Artigo acadêmico, diagramas UML e README |

<p align="justify">A divisão de responsabilidades e o planejamento das atividades da equipe estão documentados no arquivo <a href="docs/planejamento.md">Planejamento de atividades</a>, juntamente com o acompanhamento das tarefas e das entregas realizadas.</p>

---

<div align="center">

**KODA** · Trabalho Final Integrado · Ciência da Computação  
UNOESC — São Miguel do Oeste · 2026/02

</div>
