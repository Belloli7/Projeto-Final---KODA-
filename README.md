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

O **KODA** é uma plataforma web de **distribuição digital simulada de jogos**. A proposta é concentrar a experiência de descoberta, compra e organização da biblioteca pessoal em uma interface única, com uma estrutura administrativa e um banco de dados relacional para apoiar as operações do sistema.

O projeto foi idealizado como trabalho integrado de três disciplinas da Ciência da Computação na UNOESC. A aplicação usa **HTML, CSS e JavaScript** na interface, **Java com Spring Boot** na API e **PostgreSQL** para persistência, consultas, regras de integridade e auditoria.

> **Escopo acadêmico:** os jogos, licenças e pagamentos são fictícios. O KODA não processa cobranças reais, não coleta dados de cartão e ainda **não está pronto para uso em produção**.

### O que o KODA pretende oferecer

| Para visitantes e clientes | Para administradores | Para a equipe técnica |
|---|---|---|
| Explorar o catálogo de jogos | Gerenciar títulos e categorias | Modelar e consultar dados relacionais |
| Buscar títulos e consultar detalhes | Acompanhar vendas e relatórios | Aplicar regras de integridade e auditoria |
| Criar conta e acessar sua biblioteca | Consultar indicadores de negócio | Testar usuários, permissões e recuperação |
| Montar carrinho e simular compras | Controlar disponibilidade do catálogo | Fazer backup e restauração controlada |

As funcionalidades completas representam o **escopo planejado**, não recursos inteiramente finalizados. A situação atual está discriminada a seguir.

## Estado atual do desenvolvimento

| Frente | Situação | Resumo |
|---|---|---|
| **Banco de Dados II** | Concluído no checklist interno | Modelo, índices, views, triggers, procedures, permissões, relatórios e restauração testados localmente pela equipe |
| **API Java** | Backend implementado | Catálogo, cadastro/login JWT, permissões CLIENTE/ADMIN, pedidos, pagamento simulado e biblioteca digital, com testes manuais registrados |
| **Interface web** | Em desenvolvimento | Landing page, catálogo e campo de pesquisa; depende da API |
| **Cadastro, login e autorização da aplicação** | Backend implementado | Cadastro, autenticação JWT, BCrypt, proteção de rotas e perfis CLIENTE/ADMIN; integração visual pendente |
| **Pedidos, pagamento e biblioteca via aplicação** | Backend implementado, frontend pendente | Fluxos demonstrados via API e PostgreSQL; interface/carrinho ainda sem integração final |
| **Documentação de Engenharia de Software** | Diagramas produzidos | Cinco tipos de diagramas e descrições documentados; avaliação docente pendente |
| **Artigo no modelo UNOESC/ABNT** | Pendente | Produzir versão final e reunir telas, scripts, diagramas e conclusões |

**Banco de Dados II:** os **8 critérios técnicos/documentais do checklist interno** foram marcados como concluídos pela equipe, **excluindo a apresentação oral**. Foram publicadas **10 capturas de evidência**; o log integral da restauração ainda precisa ser localizado. Os resultados foram informados a partir de testes locais realizados pela equipe e **não representam nota atribuída pelos professores**. Consulte [matriz de avaliação](docs/matriz-avaliacao.md), [plano de testes](docs/plano-testes.md) e [evidências BDII](docs/evidencias/BDII/README.md).

---

## Funcionalidades

### Requisitos funcionais

O projeto organiza suas funcionalidades em **12 requisitos funcionais (RF)**. A terminologia abaixo acompanha a especificação do repositório.

| ID | Requisito | Situação da aplicação |
|:---:|---|---|
| RF01 | Cadastro de usuários com e-mail único e senha protegida | Pendente |
| RF02 | Autenticação, sessão e controle de perfil | Pendente |
| RF03 | Catálogo de jogos ativos com busca e filtros | Parcial |
| RF04 | Página e API de detalhes de jogos | API inicial |
| RF05 | Carrinho e pedidos com itens e preços registrados | Pendente |
| RF06 | Simulação de pagamento e atualização de pedidos | SQL inicial |
| RF07 | Biblioteca dos jogos adquiridos por usuário | SQL inicial |
| RF08 | Histórico de pedidos e valores | Pendente |
| RF09 | Gerenciamento de jogos pelo administrador | Pendente |
| RF10 | Relatórios gerenciais com JOINs e VIEWs | SQL inicial |
| RF11 | Auditoria das alterações em pagamentos | Trigger inicial |
| RF12 | Backup e recuperação de dados | Scripts e testes locais |

**Nota:** um recurso que já possui implementação SQL **não é necessariamente uma funcionalidade finalizada na interface ou na API**. Os critérios de aceite, atores, prioridades e regras de negócio estão no documento de [requisitos completos](docs/requisitos.md).

### Requisitos não funcionais

| ID | Área | Diretriz |
|:---:|---|---|
| RNF01 | Programação | Java 17+ com encapsulamento, herança e polimorfismo |
| RNF02 | Qualidade do código | Organização em camadas, convenções Java e JavaDoc |
| RNF03 | Persistência | PostgreSQL normalizado, restrições, índices, views e SQL |
| RNF04 | Integridade | Uso de transações, triggers e stored procedures |
| RNF05 | Segurança | Senhas protegidas e credenciais fora do repositório |
| RNF06 | Autorização | Permissões na API e roles/grupos no banco |
| RNF07 | Interface | Responsividade, acessibilidade e mensagens claras |
| RNF08 | Recuperação | Backup e restore documentados e reproduzíveis |
| RNF09 | Versionamento | GitHub e documentação consistente em Markdown |
| RNF10 | Testes | Evidências de POO, SQL e funcionalidades |
| RNF11 | Entrega | Diagramas UML e artigo no modelo UNOESC/ABNT |

### Regras de negócio centrais

1. Cada usuário deve ter um e-mail único, e sua senha deve ser armazenada de maneira segura.
2. Apenas jogos ativos podem ser comercializados.
3. Um pedido só pode ser confirmado se possuir itens; seu total deve corresponder à soma dos preços registrados.
4. Apenas pagamentos elegíveis podem ser aprovados. Uma aprovação não pode ser repetida indevidamente.
5. Uma compra aprovada deve liberar o jogo na biblioteca do cliente, sem duplicar registros.
6. O acesso a pedidos, biblioteca e administração depende do perfil e do usuário autenticado.

As restrições do banco já cobrem **parte** dessas regras; a implementação na aplicação ainda necessita de autenticação, validação e controles adicionais. Mais detalhes em [requisitos e regras de negócio](docs/requisitos.md).

---

## Tecnologias

| Camada | Tecnologia | Uso no KODA |
|---|---|---|
| **Front-end** | HTML5, CSS3, JavaScript | Interface web, catálogo e interação com a API |
| **Back-end** | Java 17, Spring Boot 3.5.6 | Endpoints HTTP e regras de negócio |
| **Persistência** | Spring JDBC | Acesso aos dados PostgreSQL |
| **Banco de dados** | PostgreSQL 14+, SQL, PL/pgSQL | Tabelas, relatórios, permissões e rotinas |
| **Build** | Maven | Dependências e execução da aplicação Java |
| **Modelagem** | PlantUML e Mermaid | Diagramas de software e banco |
| **Gestão** | Git e GitHub | Versionamento, colaboração e documentação |

Estas são as tecnologias **adotadas inicialmente pela equipe**, sujeitas a revisão durante o desenvolvimento acadêmico.

## Arquitetura

O sistema utiliza uma arquitetura web em camadas. O navegador acessa a API via HTTP/JSON; a API concentra as regras do aplicativo e usa a camada de persistência para consultar e modificar o banco.

```mermaid
flowchart LR
    A["Navegador<br/>HTML, CSS e JavaScript"] -->|HTTP / JSON| B["API Java<br/>Spring Boot"]
    B --> C["Persistência<br/>Spring JDBC"]
    C --> D[("PostgreSQL")]
```

### Modelo de dados

O modelo relacional foi organizado em **9 tabelas e 47 colunas**, com chaves primárias, estrangeiras e restrições de integridade. A estrutura contempla contas, jogos, categorias, pedidos, pagamentos, biblioteca e auditoria.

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

O modelo implementa **9 PKs, 9 FKs, 7 restrições UNIQUE e 10 CHECKs**, conforme a validação documentada pela equipe. O pedido aberto pode existir sem itens, mas não deve ser aprovado enquanto estiver vazio.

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

A execução local é dividida em três partes: **banco de dados**, **API Java** e **interface web**. A API e o front-end estão em desenvolvimento; algumas funcionalidades ainda não estão integradas.

### Pré-requisitos

- Java **17 ou superior**.
- Maven **3.9 ou superior**.
- PostgreSQL **14 ou superior**, com `psql` ou DBeaver.
- Python 3 ou outro servidor HTTP para arquivos estáticos.
- Acesso autorizado ao repositório privado.

### 1. Clonar o projeto

```bash
git clone https://github.com/Belloli7/Projeto-Final---KODA-.git
cd Projeto-Final---KODA-
```

### 2. Preparar o PostgreSQL

Os scripts devem ser executados **na ordem numérica**. Primeiro, cria-se o banco usando a conexão administrativa; depois, os demais scripts rodam dentro de `koda`.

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
```

</details>

**Usando DBeaver:** a equipe pode executar cada script pelo cliente SQL. Consulte o [guia com instruções de execução](docs/execucao-dbeaver.md), com atenção ao banco selecionado e ao uso de `Alt+X` / `Ctrl+Enter`.

**Permissões:** `07_permissoes.sql` exige privilégios para criar usuários e grupos. As senhas de `koda_leitor`, `koda_api` e `koda_auditor` devem ser configuradas localmente por um administrador com `\password nome_do_usuario` no **psql**; este comando não é SQL para DBeaver. Não publique senhas no Git.

Para conferir o modelo sem alterá-lo, use [10_validar_modelo.sql](sql/10_validar_modelo.sql), conectado ao banco `koda`. O [plano de testes](docs/plano-testes.md) registra os resultados de validação local.

### 3. Iniciar a API Spring Boot

Configure as variáveis de ambiente indicadas em [`.env.example`](.env.example). Um exemplo de sessão de terminal Unix/macOS:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=koda
export DB_USER=postgres
export DB_PASSWORD="sua_senha_local"

cd backend
mvn spring-boot:run
```

No Windows PowerShell, as variáveis podem ser definidas com `$env:DB_HOST="localhost"` e assim por diante. Não inclua senhas reais em commits.

**Endpoints presentes na API inicial:**

| Método | Caminho | Propósito |
|---|---|---|
| `GET` | `/api/health` | Verificar o estado básico da API |
| `GET` | `/api/jogos` | Listar jogos a partir do banco |
| `GET` | `/api/jogos/{id}` | Consultar detalhes de um jogo |

A API usa, por padrão, `http://localhost:8080`. As consultas de jogos precisam de uma conexão PostgreSQL válida.

### 4. Abrir o front-end

Em outro terminal, na raiz do projeto:

```bash
cd frontend
python3 -m http.server 5500
```

No Windows, `python -m http.server 5500` pode ser a forma disponível. Abra **http://localhost:5500**. A página consulta a API em **http://localhost:8080**. Se a API estiver desligada ou indisponível, o front-end apresenta uma mensagem informativa.

### 5. Backup e restauração

Há scripts de apoio em [`scripts/`](scripts/), e a equipe também documentou execução por DBeaver. A restauração **pode remover objetos no banco de destino**; execute apenas em ambiente separado e descartável. Veja [Backup e recuperação](docs/backup-restore.md) antes de realizar qualquer operação.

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
| [`10_validar_modelo.sql`](sql/10_validar_modelo.sql) | Verificação física do modelo instalado |

</details>

---

## Documentação e entregas

O enunciado da UNOESC determina a entrega disponibilizada pelo **README do repositório**, com títulos e listas em Markdown, além de um **artigo no modelo da instituição**, conforme as normas metodológicas da ABNT. O conjunto deve contemplar telas, scripts, modelo relacional, UML, SQL dos relatórios, dicionário de dados, modelo de negócio e conclusões.

### Engenharia de Software I

| Documento | Material |
|---|---|
| Requisitos funcionais e não funcionais | [Especificação](docs/requisitos.md) |
| Casos de uso | [Descrições UC01–UC10](docs/casos-de-uso.md) · [Diagrama SVG](docs/imagens/casos-de-uso-koda.svg) · [PlantUML](docs/uml/casos-de-uso.puml) |
| Diagrama de classes | [Visualização SVG](docs/imagens/koda-diagrama-de-classes.svg) · [Fonte](docs/uml/classes.puml) · [Análise](docs/diagrama-classes.md) |
| Diagrama de sequência | [Visualização SVG](docs/imagens/koda-diagrama-de-sequencia.svg) · [Fonte](docs/uml/sequencia.puml) · [Análise](docs/diagrama-sequencia.md) |
| Diagrama de atividades | [Visualização SVG](docs/imagens/koda-diagrama-de-atividades.svg) · [Fonte](docs/uml/atividades.puml) · [Análise](docs/diagrama-atividades.md) |
| Diagrama de estados | [Visualização SVG](docs/imagens/koda-diagrama-de-estados.svg) · [Fonte](docs/uml/estados.puml) · [Análise](docs/diagrama-estados.md) |
| Planejamento e metodologia | [Plano de atividades](docs/planejamento.md) |

<details>
<summary><strong>Visualizar o diagrama de classes</strong></summary>

<br />

![Diagrama de classes do KODA](docs/imagens/koda-diagrama-de-classes.svg)

</details>

### Banco de Dados II

| Entrega | Arquivos e comprovações |
|---|---|
| Modelo lógico e normalização | [Modelo relacional](docs/modelo-relacional.md) · [Validação](sql/10_validar_modelo.sql) |
| Dicionário de dados | [Dicionário com as 47 colunas](docs/dicionario-de-dados.md) |
| Base de dados, índices, views e constraints | [Scripts SQL](sql/) |
| Relatórios com JOINs e VIEWs | [Consultas e documentação](docs/relatorios.md) |
| Duas triggers de integridade/auditoria | [SQL de triggers](sql/05_triggers.sql) |
| Duas stored procedures | [SQL de procedures](sql/06_procedures.sql) |
| Grupos, usuários e privilégios | [Política de acesso](docs/politicas-de-acesso.md) |
| Backup e restore | [Procedimentos](docs/backup-restore.md) |
| Testes e capturas | [Plano de testes](docs/plano-testes.md) · [Índice das 10 evidências](docs/evidencias/BDII/README.md) |

**Resumo dos testes locais relatados:** nove verificações físicas do modelo concluídas, três views conferidas, duas triggers e duas procedures testadas, três contas PostgreSQL autenticadas em testes de privilégio e backup restaurado em base separada. As evidências estão documentadas, mas o log integral de restauração ainda não foi localizado. Esse progresso não deve ser confundido com avaliação final da disciplina.

### Programação II e entrega integrada

| Item | Local ou situação |
|---|---|
| Código Java, POO e persistência | [Backend](backend/) — concluídos no acompanhamento técnico; integração frontend pendente |
| JavaDoc e testes automatizados | [JavaDoc](backend/docs/javadoc/index.html) · [testes JUnit](backend/src/test/java/br/edu/unoesc/koda/model/) — concluídos; saída local com 5 testes, 0 falhas e BUILD SUCCESS |
| Interface e telas do sistema | [Front-end](frontend/) — catálogo inicial |
| Critérios e evidências por disciplina | [Matriz de avaliação](docs/matriz-avaliacao.md) |
| Funcionalidades extras de Programação II — critério 6 | [JWT, permissões, pagamento e biblioteca: dez prints reais](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) — ✅ concluído |
| Modelo de negócio | [Sobre o KODA](#visão-geral) · [Requisitos](docs/requisitos.md) |
| Artigo em formato UNOESC/ABNT e conclusões | [Roteiro do artigo](docs/artigo/roteiro-artigo.md) — pendente |

### Acompanhamento dos critérios de avaliação

A equipe mantém uma [matriz com 24 critérios não orais acompanhados](docs/matriz-avaliacao.md): **9 de Programação II, 7 de Engenharia de Software I e 8 de Banco de Dados II**. Na revisão técnica de Programação II, 6 dos 7 critérios de implementação e versionamento (1–7) estão concluídos; o critério 1 depende da integração do frontend. Os critérios individuais 9 e 10 estão temporariamente fora do acompanhamento operacional.

> **Atenção ao enunciado:** o documento oficial lista **apresentação oral nas três disciplinas**, enquanto a matriz interna acompanha os demais itens. É preciso confirmar eventuais mudanças desse requisito diretamente com os professores. Nenhum status de implementação é equivalente a uma nota já atribuída.

<details>
<summary><strong>Programação II — critérios acompanhados</strong></summary>

| Critério | Situação de trabalho |
|---|---|
| Implementação do projeto proposto | Em desenvolvimento |
| POO: encapsulamento, herança e polimorfismo | ✅ Concluído — testes JUnit e classes Java publicados |
| Documentação com JavaDoc | ✅ Concluído — documentação gerada e publicada |
| Organização e convenções do código Java | ✅ Revisão concluída — [documentação](docs/programacao-ii-criterios-4-e-6.md) |
| Persistência de dados | ✅ Concluído — Spring JDBC/PostgreSQL, testes e evidências |
| Funcionalidades adicionais (critério 6) | ✅ Concluído — [10 evidências publicadas](docs/evidencias/evidencias%20-%20funcionalidades%20extras/README.md) |
| Versionamento pelo GitHub | ✅ Concluído no acompanhamento da equipe; histórico de commits disponível |
| Apresentação oral individual (critério 8) | Pendente — exigência oficial |

**Critérios 9 e 10:** autoavaliação e avaliação dos colegas estão temporariamente fora deste acompanhamento, sem deixar de constar do enunciado oficial.

</details>

<details>
<summary><strong>Engenharia de Software I — critérios acompanhados</strong></summary>

| Critério | Situação de trabalho |
|---|---|
| Casos de uso conforme requisitos | Artefato documentado |
| Diagrama de sequência | Artefato documentado |
| Diagrama de atividades | Artefato documentado |
| Diagrama de estados | Artefato documentado |
| Diagrama de classes | Artefato documentado |
| Metodologia de planejamento | Em andamento |
| Versionamento Git e GitHub | Em andamento |

</details>

<details>
<summary><strong>Banco de Dados II — critérios técnicos/documentais acompanhados</strong></summary>

| Critério | Situação informada pela equipe |
|---|---|
| Modelo lógico relacional e normalização | Testado localmente |
| JOINs e VIEWs para relatórios | Testados localmente |
| Scripts, índices, views e constraints | Testados localmente |
| Políticas de acesso, usuários e privilégios | Testados localmente |
| Duas triggers | Testadas localmente |
| Duas stored procedures | Testadas localmente |
| Backup e restauração | Conferidos em banco separado |
| Organização do README no GitHub | Documentado e em revisão editorial |

**Total do checklist interno de BDII: 8 de 8 critérios marcados.** A avaliação dos professores e a exigência de apresentação não estão incluídas nessa contagem.

</details>

---

## Segurança e limitações

O KODA é **uma implementação acadêmica**, não um serviço público pronto para hospedagem. O backend já inclui autenticação JWT, senhas com BCrypt e autorização por perfis CLIENTE/ADMIN, demonstradas em testes locais. Isso não representa uma auditoria completa de segurança nem a integração final do frontend.

Não devem ser enviados ao repositório senhas, arquivos `.env` reais, dados de cartão, backups contendo informações privadas ou outras credenciais. Consulte a [política de acesso](docs/politicas-de-acesso.md) e os arquivos de exemplo de configuração.

## Planejamento e próximos passos

A organização proposta usa **Kanban no GitHub Projects**, com tarefas distribuídas entre Backlog, A fazer, Em desenvolvimento, Em revisão e Concluído. A divisão individual entre integrantes ainda precisa ser definida pela equipe.

| Etapa | Próxima entrega |
|---|---|
| Banco de dados | Consolidar logs/evidências e preservar os scripts validados |
| Back-end | Recursos Java principais implementados; preservar testes e revisar apenas se surgir falha concreta |
| Front-end | Integrar catálogo, telas de usuário, carrinho e administração |
| Integração | Testar fluxos completos, permissões e cenários de erro |
| Programação II | Critérios 2–7 concluídos no acompanhamento técnico; integrar frontend (critério 1) e preparar apresentação oral (critério 8) |
| Entrega acadêmica | Finalizar artigo UNOESC/ABNT, telas, conclusões e revisão dos critérios |

A sequência detalhada, critérios de pronto e convenções de commits constam em [planejamento de atividades](docs/planejamento.md).

---

## Equipe

| Integrante | Projeto |
|---|---|
| Alex de Bortoli | Desenvolvimento e documentação |
| Gabriel Klein | Desenvolvimento e documentação |
| Guilherme Bertol | Desenvolvimento e documentação |
| Pedro Belloli | Desenvolvimento e documentação |

A divisão específica de responsabilidades está sujeita à organização interna do grupo.

### Referências de organização

A equipe consultou repositórios acadêmicos como referência de **estrutura de documentação e organização**, sem utilizar esses exemplos como substitutos da modelagem própria do KODA:

- [Projeto-Final — Lu1srh](https://github.com/Lu1srh/Projeto-Final)
- [BD2 Exemplo Hotel — robersonjfa](https://github.com/robersonjfa/bd2-exemplo-hotel)

---

<div align="center">

**KODA** · Trabalho Final Integrado · Ciência da Computação  
UNOESC — São Miguel do Oeste · 2026/02

</div>