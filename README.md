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

[Sobre](#-sobre-o-koda) · [Funcionalidades](#-funcionalidades) · [Tecnologias](#-tecnologias) · [Estrutura](#-estrutura-do-repositório) · [Executar](#-como-executar) · [Documentação](#-documentação-e-entregas)

</div>

---

> [!IMPORTANT]
> **Situação atual:** repositório inicial organizado, com modelo relacional e scripts SQL propostos, API Java inicial de consulta de jogos e interface de catálogo. **Não é uma loja completa**: cadastro/login, carrinho, compra, biblioteca, administração e demais fluxos ainda precisam ser implementados e testados. As funcionalidades não foram validadas em execução neste ambiente.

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

## ✨ Funcionalidades

| Código | Funcionalidade | Estado |
|:--:|---|---|
| RF01 | Cadastro e autenticação de clientes | ⏳ Planejado |
| RF02 | Catálogo de jogos com informações e preços | 🧱 Base inicial |
| RF03 | Pesquisa de jogos por título no navegador | 🧱 Base inicial |
| RF04 | Página de detalhes de um jogo | ⏳ Planejado |
| RF05 | Carrinho e fechamento de pedido | ⏳ Planejado |
| RF06 | Pagamento simulado e atualização do pedido | 🧱 SQL inicial |
| RF07 | Biblioteca pessoal de jogos adquiridos | 🧱 SQL inicial |
| RF08 | Histórico de compras | ⏳ Planejado |
| RF09 | Gestão de catálogo por administradores | ⏳ Planejado |
| RF10 | Relatórios gerenciais de vendas | 🧱 SQL inicial |
| RF11 | Perfis de acesso e auditoria | 🧱 SQL inicial |
| RF12 | Rotina de backup e recuperação | 🧱 Scripts iniciais |

**Legenda:** 🧱 base criada (não significa requisito validado); ⏳ implementação pendente. Requisitos e regras detalhados em [docs/requisitos.md](docs/requisitos.md).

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
    PEDIDO ||--|{ ITEM_PEDIDO : contem
    JOGO ||--o{ ITEM_PEDIDO : vendido_em
    PEDIDO ||--o| PAGAMENTO : recebe
    USUARIO ||--o{ BIBLIOTECA : possui
    JOGO ||--o{ BIBLIOTECA : integra
    CATEGORIA ||--o{ JOGO_CATEGORIA : agrupa
    JOGO ||--o{ JOGO_CATEGORIA : pertence
    PAGAMENTO ||--o{ AUDITORIA_PAGAMENTO : gera
```

Modelo completo e dicionário: [modelo relacional](docs/modelo-relacional.md) · [dicionário de dados](docs/dicionario-de-dados.md).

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
│   └── 08_relatorios.sql
├── scripts/
│   ├── backup.sh
│   └── restore.sh
└── docs/
    ├── requisitos.md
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

**Atenção:** `07_permissoes.sql` requer um usuário com privilégios para criar roles. Após executá-lo, definir senhas individuais no `psql` usando `\password koda_api` e `\password koda_auditor`. **Não colocar senhas no Git.**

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
| Requisitos e modelo de negócio | [Requisitos](docs/requisitos.md) | 🧱 Inicial |
| Planejamento de atividades | [Planejamento](docs/planejamento.md) | 🧱 Inicial |
| Modelo lógico normalizado | [Modelo relacional](docs/modelo-relacional.md) | 🧱 Proposta |
| Dicionário de dados | [Dicionário](docs/dicionario-de-dados.md) | 🧱 Inicial |
| Diagrama de casos de uso | [PlantUML](docs/uml/casos-de-uso.puml) | 🧱 Inicial |
| Diagrama de classes | [PlantUML](docs/uml/classes.puml) | 🧱 Inicial |
| Diagrama de sequência | [PlantUML](docs/uml/sequencia.puml) | 🧱 Inicial |
| Diagrama de atividades | [PlantUML](docs/uml/atividades.puml) | 🧱 Inicial |
| Diagrama de estados | [PlantUML](docs/uml/estados.puml) | 🧱 Inicial |
| SQL de tabelas, índices e views | [sql/](sql/) | 🧱 Versão inicial |
| Triggers e stored procedures | [sql/](sql/) | 🧱 Versão inicial, testes pendentes |
| Perfis e privilégios | [Políticas de acesso](docs/politicas-de-acesso.md) | 🧱 Versão inicial |
| Relatórios com JOINs e views | [Relatórios](docs/relatorios.md) | 🧱 Versão inicial |
| Backup e restore | [Guia](docs/backup-restore.md) | 🧱 Scripts iniciais |
| Telas e artigo ABNT | [Roteiro do artigo](docs/artigo/roteiro-artigo.md) | ⏳ Pendente |
| JavaDoc e testes | [backend/](backend/) | ⏳ Em andamento |

### ✅ Checklist de avaliação por disciplina

<details><summary><b>Programação II</b></summary>

- [ ] Sistema integralmente implementado
- [ ] Encapsulamento, herança e polimorfismo aplicados e demonstrados
- [ ] JavaDoc completo e código legível conforme convenções Java
- [ ] Persistência dos dados
- [ ] Funcionalidades adicionais
- [ ] Versionamento no GitHub
- [ ] Apresentação oral e avaliações individuais

</details>

<details><summary><b>Engenharia de Software I</b></summary>

- [ ] Modelos de casos de uso
- [ ] Diagramas de sequência
- [ ] Diagramas de atividades
- [ ] Diagramas de estados
- [ ] Diagrama de classes
- [ ] Planejamento e gestão das atividades
- [ ] Git e GitHub
- [ ] Apresentação oral

</details>

<details><summary><b>Banco de Dados II</b></summary>

- [ ] Modelo lógico relacional desenhado e normalizado
- [ ] Relatórios implementados com JOINs e views
- [ ] Scripts de criação, índices, views e constraints
- [ ] Usuários, grupos/papéis e concessões de privilégios
- [ ] Dois ou mais triggers implementados e testados
- [ ] Duas ou mais stored procedures implementadas e testadas
- [ ] Políticas de backup e restore implementadas e testadas
- [ ] README organizado
- [ ] Apresentação oral

</details>

## 🗺 Planejamento

Etapas: **(1)** requisitos e modelagem → **(2)** banco de dados → **(3)** API Java → **(4)** interface web → **(5)** integração e testes → **(6)** diagramas, artigo e apresentação.

Detalhes, divisão sugerida de atividades e critérios de pronto estão em [docs/planejamento.md](docs/planejamento.md).

## 🔗 Repositórios de referência

- [Projeto-Final — Lu1srh](https://github.com/Lu1srh/Projeto-Final): organização por frente do trabalho.
- [BD2 Exemplo Hotel — robersonjfa](https://github.com/robersonjfa/bd2-exemplo-hotel): estrutura de documentação, UML, Java, SQL e regras de banco.

Os exemplos foram **referências de organização e abordagem acadêmica**. O modelo de dados e os artefatos do KODA foram elaborados para o domínio de jogos digitais.

---

<div align="center"><sub>Desenvolvido pela equipe KODA · UNOESC · 2026/02</sub></div>
