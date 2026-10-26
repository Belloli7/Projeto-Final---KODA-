<div align="center">

# 🎮 KODA
### Sua próxima aventura começa aqui.

**Plataforma web de venda e gerenciamento de jogos digitais**

![Status](https://img.shields.io/badge/STATUS-EM%20DESENVOLVIMENTO-7c3aed?style=for-the-badge)
![Java](https://img.shields.io/badge/JAVA-17-ef4444?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/POSTGRESQL-BDII-2563eb?style=for-the-badge)
![UNOESC](https://img.shields.io/badge/UNOESC-2026%2F02-111827?style=for-the-badge)

**Trabalho Final Integrado — Programação II • Engenharia de Software I • Banco de Dados II**  
Universidade do Oeste de Santa Catarina (UNOESC) — Ciência da Computação — São Miguel do Oeste

[Sobre](#-sobre-o-koda) · [Requisitos](#-requisitos-funcionais-e-não-funcionais) · [Tecnologias](#-tecnologias) · [Estrutura](#-estrutura-do-repositório) · [Executar](#-como-executar) · [Documentação](#-documentação-e-entregas)

</div>

---

> [!IMPORTANT]
> **Situação atual (20/10/2026):** **Banco de Dados II — 8 de 8 objetivos técnicos/documentais concluídos**, conforme testes locais informados pela equipe: modelo de 9 tabelas e 47 colunas validado em 9 testes físicos; JOINs e 3 views; índices e restrições; 2 triggers; 2 procedures; três usuários com login real e verificações de acesso; backup e restauração isolada; documentação atualizada. No **checklist de acompanhamento sem apresentação oral**, são **8 de 8 critérios técnicos/documentais concluídos (100%)**. Dez capturas de evidências foram publicadas em 26/10/2026; o log integral da restauração ainda não foi localizado e a avaliação do professor continua pendente. **A aplicação Java/web continua incompleta** (cadastro/login do aplicativo, carrinho, compras, biblioteca e administração). Os testes do PostgreSQL local foram executados pela equipe, não pelo assistente. Veja a [matriz](docs/matriz-avaliacao.md) e o [plano de testes](docs/plano-testes.md).

## 📖 Sobre o KODA

O **KODA** é uma aplicação web pensada para **comprar e gerenciar jogos digitais** em um só lugar. Clientes poderão se cadastrar, navegar pelos jogos disponíveis, realizar **compras simuladas**, consultar seu histórico e acessar a biblioteca pessoal de títulos adquiridos. Administradores poderão manter o catálogo e consultar relatórios gerenciais.

**Modelo de negócio:** venda digital de licenças fictícias para fins acadêmicos, sem processamento de pagamentos reais e sem coleta de dados de cartão. O direito de acesso a um jogo será registrado na **biblioteca** após a confirmação simulada do pagamento.

### 👥 Equipe

| Integrante | Participação |
|---|---|
| Alex de Bortoli | Desenvolvimento e documentação (divisão de tarefas a definir) |
| Gabriel Klein | Desenvolvimento e documentação (divisão de tarefas a definir) |
| Guilherme Bertol | Desenvolvimento e documentação (divisão de tarefas a definir) |
| Pedro Belloli | Desenvolvimento e documentação (divisão de tarefas a definir) |

## 📋 Requisitos funcionais e não funcionais

Os requisitos do **KODA** foram especificados a partir da descrição do negócio. Eles são diferentes dos **critérios oficiais de nota das disciplinas**, detalhados separadamente na [matriz de avaliação](docs/matriz-avaliacao.md).

### ✅ Requisitos funcionais (RF)

O que o sistema **deve fazer**:

| Código | Descrição | Estado |
|:--:|---|---|
| **RF01** | Cadastrar clientes, com e-mail único e senha protegida | ⏳ Pendente |
| **RF02** | Autenticar usuários e restringir acesso conforme perfil | ⏳ Pendente |
| **RF03** | Listar jogos ativos e permitir pesquisa/filtros | 🧱 Parcial |
| **RF04** | Apresentar detalhes completos dos jogos | 🧱 API inicial |
| **RF05** | Criar carrinho/pedido com jogos e valores registrados | ⏳ Pendente |
| **RF06** | Simular pagamento e atualizar o estado do pedido | 🧱 SQL inicial |
| **RF07** | Disponibilizar biblioteca pessoal com jogos adquiridos | 🧱 SQL inicial |
| **RF08** | Consultar histórico de pedidos | ⏳ Pendente |
| **RF09** | Gerenciar jogos no painel administrativo | ⏳ Pendente |
| **RF10** | Emitir relatórios com JOINs e VIEWs | 🧱 SQL inicial |
| **RF11** | Auditar alterações em pagamentos | 🧱 Trigger inicial |
| **RF12** | Gerar backup e restaurar dados de maneira controlada | 🧱 Scripts iniciais |

### 🔒 Requisitos não funcionais (RNF)

Como o sistema **deve ser construído e funcionar**:

| Código | Descrição |
|:--:|---|
| **RNF01** | Java 17+ com encapsulamento, herança e polimorfismo |
| **RNF02** | Código organizado, seguindo convenções Java e JavaDoc |
| **RNF03** | PostgreSQL, normalização, constraints, índices, views e persistência |
| **RNF04** | Transações íntegras com triggers e stored procedures |
| **RNF05** | Senhas protegidas e credenciais fora do repositório |
| **RNF06** | Controle de permissões na API e por roles/grupos no banco |
| **RNF07** | Interface responsiva, acessível e com mensagens claras |
| **RNF08** | Backup e restore reproduzíveis, com testes |
| **RNF09** | Versionamento no GitHub e documentação em Markdown |
| **RNF10** | Testes com evidências para funcionalidades, SQL e POO |
| **RNF11** | Diagramas UML e artigo conforme modelo UNOESC/ABNT |

📑 [**Especificação completa com prioridades, atores, regras de negócio e critérios de aceite**](docs/requisitos.md)  
🔀 [**Casos de uso do sistema**](docs/casos-de-uso.md)  
🎯 [**24 critérios acompanhados nas três disciplinas, sem apresentação oral, com pesos e evidências**](docs/matriz-avaliacao.md)  
🧪 [**Plano de testes**](docs/plano-testes.md)

**Legenda:** 🧱 existe base inicial ainda não validada; ⏳ pendente de implementar. Nenhum requisito foi declarado totalmente concluído.

## 🛠 Tecnologias

| Camada | Ferramentas |
|---|---|
| Front-end | HTML5, CSS3, JavaScript |
| Back-end | Java 17, Spring Boot 3.5.6, Spring JDBC |
| Banco de dados | PostgreSQL 14+, SQL e PL/pgSQL |
| Build | Maven |
| Diagramas | PlantUML e Mermaid |
| Gestão de código | Git e GitHub |

Estas tecnologias são a **escolha inicial da equipe**, e não uma imposição integral do enunciado. Podem ser revistas conforme orientação dos professores.

## 🏗 Arquitetura proposta

```mermaid
flowchart LR
    A["Navegador<br/>HTML, CSS e JavaScript"] -->|HTTP/JSON| B["API Java<br/>Controller / Service"]
    B --> C["Repository / Spring JDBC"]
    C --> D[("PostgreSQL<br/>tabelas, views, triggers, procedures")]
```

### Modelo lógico relacional (visão resumida)

```mermaid
erDiagram
    USUARIO ||--o{ PEDIDO : realiza
    PEDIDO ||--o{ ITEM_PEDIDO : contem
    JOGO ||--o{ ITEM_PEDIDO : vendido_em
    PEDIDO ||--o| PAGAMENTO : recebe
    USUARIO ||--o{ BIBLIOTECA : possui
    JOGO ||--o{ BIBLIOTECA : integra
    CATEGORIA ||--o{ JOGO_CATEGORIA : agrupa
    JOGO ||--o{ JOGO_CATEGORIA : pertence
    PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : gera
```

Modelo completo, normalização e verificação: [modelo relacional](docs/modelo-relacional.md) · [dicionário de dados](docs/dicionario-de-dados.md) · [SQL para validar o modelo instalado](sql/10_validar_modelo.sql). O pedido pode existir inicialmente sem itens; a regra de não confirmar pedido vazio é implementada na procedure.

## 📁 Estrutura do repositório

```text
KODA/
├── README.md
├── .gitignore
├── .env.example
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/br/edu/unoesc/koda/
│       │   │   ├── KodaApplication.java
│       │   │   ├── controller/
│       │   │   ├── model/
│       │   │   ├── repository/
│       │   │   └── service/
│       │   └── resources/application.properties
│       └── test/
├── frontend/
│   ├── index.html
│   ├── css/styles.css
│   └── js/app.js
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
│   └── 10_validar_modelo.sql
├── scripts/
│   ├── backup.sh
│   └── restore.sh
└── docs/
    ├── requisitos.md
    ├── matriz-avaliacao.md
    ├── casos-de-uso.md
    ├── plano-testes.md
    ├── execucao-dbeaver.md
    ├── planejamento.md
    ├── modelo-relacional.md
    ├── dicionario-de-dados.md
    ├── relatorios.md
    ├── politicas-de-acesso.md
    ├── backup-restore.md
    ├── artigo/roteiro-artigo.md
    ├── imagens/
    └── uml/
        ├── casos-de-uso.puml
        ├── classes.puml
        ├── sequencia.puml
        ├── atividades.puml
        └── estados.puml
```

## 🚀 Como executar

**Pré-requisitos:** Java 17+, Maven 3.9+, PostgreSQL 14+, `psql`. Para a página web, Python 3 (ou outro servidor HTTP estático).

### 1 — Baixar

```bash
git clone https://github.com/Belloli7/Projeto-Final---KODA-.git
cd Projeto-Final---KODA-
```

> O repositório é privado: quem clonar precisa ter acesso autorizado.

### Guia de execução pelo DBeaver

Se a equipe estiver usando o **DBeaver** em vez do terminal, seguir as instruções de [execução SQL passo a passo](docs/execucao-dbeaver.md), conferindo o banco selecionado e os comandos executados. A inserção de jogos e categorias usa comandos separados por `;`, para permitir tanto **Alt+X** (tudo) quanto **Ctrl+Enter** (um bloco).

### 2 — Preparar o PostgreSQL

```bash
# Primeiro comando conectado ao banco padrão para criar o banco koda:
psql -U postgres -d postgres -f sql/00_criar_banco.sql

# Os demais scripts são executados dentro de koda:
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/01_tabelas.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/02_indices.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/03_dados_exemplo.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/04_views.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/05_triggers.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/06_procedures.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/07_permissoes.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
```

**Atenção:** `07_permissoes.sql` requer um usuário com privilégios para criar roles. Após executá-lo, configurar senhas individuais no `psql` como administrador com `\password koda_leitor`, `\password koda_api` e `\password koda_auditor`. Não executar `\password` como SQL no DBeaver. **Não colocar senhas no Git.**

Para conferir a instalação, executar os 9 testes apenas de leitura de [`sql/10_validar_modelo.sql`](sql/10_validar_modelo.sql) com conexão ao banco `koda`. Os resultados locais confirmados em 20/10/2026 estão no [plano de testes](docs/plano-testes.md).

### 3 — Iniciar a API Java

Definir as variáveis do ambiente (o arquivo `.env.example` explica as opções):

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=koda
export DB_USER=postgres
export DB_PASSWORD="sua_senha_local"

cd backend
mvn spring-boot:run
```

A API inicial disponibiliza `GET http://localhost:8080/api/health`, `GET http://localhost:8080/api/jogos` e `GET http://localhost:8080/api/jogos/{id}`. O endpoint de jogos depende de um banco preparado e acessível.

### 4 — Abrir o front-end

Em outro terminal, na raiz do projeto:

```bash
cd frontend
python3 -m http.server 5500
```

Acessar **http://localhost:5500**. A página consulta a API em `http://localhost:8080` e exibe erro amigável quando o backend não está iniciado.

### 5 — Backup e restore

Consultar [instruções e cuidados](docs/backup-restore.md). A restauração sobrescreve objetos do banco e exige confirmação explícita.

## 📚 Documentação e entregas

O **enunciado oficial** pede artigo no modelo da UNOESC e normas ABNT, contendo telas, scripts SQL, modelo relacional, diagramas UML, SELECTs dos relatórios, dicionário de dados, modelo de negócio e conclusões. O artigo final **ainda precisa ser produzido no modelo disponibilizado pela instituição**.

| Entrega | Local | Situação |
|---|---|---|
| Requisitos funcionais e não funcionais | [Especificação](docs/requisitos.md) | 🧱 Documentados; implementar e testar |
| Critérios de avaliação das três disciplinas | [Matriz](docs/matriz-avaliacao.md) | 🧱 Mapeados |
| Descrição dos casos de uso | [Casos de uso](docs/casos-de-uso.md) | 🧱 Primeira versão |
| Plano de testes e evidências | [Plano](docs/plano-testes.md) · [Índice das evidências BDII](docs/evidencias/BDII/README.md) | ✅ Dez capturas reais de BDII publicadas e indexadas; log integral de restauração ainda não localizado |
| Planejamento de atividades | [Planejamento](docs/planejamento.md) | 🧱 Inicial |
| Modelo lógico normalizado | [Modelo relacional](docs/modelo-relacional.md) | ✅ Revisão documental e 9/9 testes físicos detalhados sem divergência |
| Dicionário de dados | [Dicionário](docs/dicionario-de-dados.md) | ✅ 47 colunas, tipos, nulidade e restrições documentados |
| Diagrama de casos de uso | [PlantUML](docs/uml/casos-de-uso.puml) | 🧱 Inicial |
| Diagrama de classes | [PlantUML](docs/uml/classes.puml) · [SVG](docs/imagens/koda-diagrama-de-classes.svg) | ✅ Modelo Java existente e domínio de compra planejado documentados |
| Diagrama de sequência | [PlantUML](docs/uml/sequencia.puml) · [SVG](docs/imagens/koda-diagrama-de-sequencia.svg) | ✅ Fluxo de compra simulada modelado e documentado |
| Diagrama de atividades | [PlantUML](docs/uml/atividades.puml) · [SVG](docs/imagens/koda-diagrama-de-atividades.svg) | ✅ Fluxo de compra modelado, revisado e documentado |
| Diagrama de estados | [PlantUML](docs/uml/estados.puml) · [SVG](docs/imagens/koda-diagrama-de-estados.svg) | ✅ Ciclo de vida do pedido modelado, revisado e documentado |
| SQL de tabelas, índices e views | [sql/](sql/) | ✅ Scripts de BDII executados e verificados em cenário local |
| Triggers e stored procedures | [sql/](sql/) | ✅ 2 triggers e 2 procedures com testes de sucesso e erro |
| Perfis e privilégios | [Políticas de acesso](docs/politicas-de-acesso.md) | ✅ Três logins reais e testes positivos/negativos de privilégios concluídos |
| Relatórios com JOINs e views | [Relatórios](docs/relatorios.md) | ✅ JOINs e 3 views conferidos em compra/cancelamento |
| Backup e restore | [Guia](docs/backup-restore.md) | ✅ Backup e restauração em banco separado confirmados; guardar evidências |
| Telas e artigo ABNT | [Roteiro do artigo](docs/artigo/roteiro-artigo.md) | ⏳ Pendente |
| JavaDoc e testes | [backend/](backend/) | ⏳ Em andamento |

### 🎯 Checklist de acompanhamento das três disciplinas — sem apresentação oral

Acompanhamos **24 critérios** nas três disciplinas (**9 de Programação II, 7 de Engenharia de Software I e 8 de Banco de Dados II**), com pesos originais, evidências e pendências na [**matriz de avaliação**](docs/matriz-avaliacao.md). A apresentação oral foi retirada dos três checklists a pedido da equipe; **isso não modifica as obrigações do enunciado oficial**. Os itens só são marcados como concluídos quando houver validação.

<details><summary><b>Programação II — 9 critérios acompanhados (sem apresentação)</b></summary>

- [ ] **1,0** — Implementação do projeto proposto
- [ ] **1,0** — Encapsulamento, herança e polimorfismo (POO)
- [ ] **1,0** — Documentação do código-fonte com JavaDoc
- [ ] **1,0** — Legibilidade, organização e convenções Java
- [ ] **1,0** — Persistência dos dados
- [ ] **1,0** — Recursos e funcionalidades adicionais
- [ ] **1,0** — Versionamento do código no GitHub
- [ ] **1,0** — Autoavaliação (individual)
- [ ] **1,0** — Avaliação dos colegas da equipe (individual)

</details>

<details><summary><b>Engenharia de Software I — 7 critérios acompanhados (sem apresentação)</b></summary>

- [x] **1,0** — Modelos de casos de uso conforme os requisitos: ✅ [diagrama SVG](docs/imagens/casos-de-uso-koda.svg), [PlantUML](docs/uml/casos-de-uso.puml) e [descrições UC01–UC10](docs/casos-de-uso.md) revisados
- [x] **1,0** — Diagramas de sequência: ✅ [SVG](docs/imagens/koda-diagrama-de-sequencia.svg), [PlantUML](docs/uml/sequencia.puml) e [descrição do fluxo de compra](docs/diagrama-sequencia.md) concluídos
- [x] **1,0** — Diagramas de atividades: ✅ [SVG](docs/imagens/koda-diagrama-de-atividades.svg), [PlantUML](docs/uml/atividades.puml) e [documentação](docs/diagrama-atividades.md) concluídos
- [x] **1,0** — Diagramas de estado: ✅ [SVG](docs/imagens/koda-diagrama-de-estados.svg), [PlantUML](docs/uml/estados.puml) e [documentação](docs/diagrama-estados.md) concluídos
- [x] **1,0** — Diagrama de classes: ✅ [SVG](docs/imagens/koda-diagrama-de-classes.svg), [PlantUML](docs/uml/classes.puml) e [documentação](docs/diagrama-classes.md) concluídos
- [ ] **1,5** — Metodologia de planejamento de atividades
- [ ] **1,0** — Versionamento usando Git e GitHub

</details>

<details><summary><b>Banco de Dados II — 8 critérios acompanhados: 100% concluído (8/8 ✅)</b></summary>

- [x] **1,0** — Modelo lógico relacional e normalização: ✅ revisão documental e 9 testes físicos concluídos
- [x] **1,0** — Relatórios com JOINs e VIEWs: ✅ implementados e testados
- [x] **1,0** — Tabelas, índices, views e constraints: ✅ implementados e testados
- [x] **1,0** — Usuários, grupos e privilégios: ✅ 3 logins reais, leituras permitidas e operações negadas conferidas
- [x] **1,0** — Duas triggers: ✅ testadas
- [x] **1,0** — Duas stored procedures: ✅ testadas em cenários de sucesso e erro
- [x] **1,0** — Backup e restore: ✅ restauração em banco separado verificada
- [x] **1,0** — README GitHub: ✅ documentação dos resultados de BDII organizada e atualizada

**Status do checklist técnico de BDII: 100% (8 de 8 itens marcados).** Testes locais informados pela equipe; dez capturas publicadas para a entrega. O log integral da restauração e a avaliação docente continuam pendentes.

**Escopo:** 100% refere-se aos oito critérios de BDII acompanhados, sem apresentação oral. Embora dez capturas estejam publicadas, outros logs/evidências e a avaliação docente ainda podem ser exigidos na entrega.

</details>

**O artigo também é exigido:** modelo UNOESC/ABNT, contendo telas do sistema, scripts de criação, diagrama relacional, diagramas UML, SELECTs dos relatórios, dicionário de dados, descrição do modelo de negócio e conclusões. Esses itens são controlados na [matriz](docs/matriz-avaliacao.md).

## 🗺 Planejamento

Etapas: **(1)** requisitos e modelagem → **(2)** banco de dados → **(3)** API Java → **(4)** interface web → **(5)** integração e testes → **(6)** diagramas, artigo e apresentação.

Detalhes, divisão sugerida de atividades e critérios de pronto estão em [docs/planejamento.md](docs/planejamento.md).

## 🔗 Repositórios de referência

- [Projeto-Final — Lu1srh](https://github.com/Lu1srh/Projeto-Final): organização por frente do trabalho.
- [BD2 Exemplo Hotel — robersonjfa](https://github.com/robersonjfa/bd2-exemplo-hotel): estrutura de documentação, UML, Java, SQL e regras de banco.

Os exemplos foram **referências de organização e abordagem acadêmica**. O modelo de dados e os artefatos do KODA foram elaborados para o domínio de jogos digitais.

---

<div align="center"><sub>Desenvolvido pela equipe KODA · UNOESC · 2026/02</sub></div>
