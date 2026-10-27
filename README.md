<div align="center">

KODA
Sua próxima aventura começa aqui.
Plataforma de compra e gerenciamento de jogos digitais


Projeto final integrado de Programação II, Engenharia de Software I e Banco de Dados II
Ciência da Computação — UNOESC, São Miguel do Oeste

Visão geral · Tecnologias · Execução · Documentação
</div>

Visão geral
O KODA é uma plataforma web acadêmica inspirada em lojas de jogos digitais. O objetivo é reunir um catálogo pesquisável, compras simuladas, histórico de pedidos e uma biblioteca de jogos vinculada à conta do usuário. O projeto também prevê ferramentas administrativas para gerenciar o catálogo e consultar relatórios.

As licenças e os pagamentos são fictícios. A aplicação não processa transações financeiras reais nem solicita dados de cartão.
Estado do desenvolvimento
Área	Situação atual
Banco de dados	Modelo com 9 tabelas e 47 colunas; views, relatórios, índices, restrições, triggers, procedures e políticas de acesso trabalhados e testados localmente pela equipe.
API Java	Estrutura inicial em Spring Boot, com endpoints de saúde e consulta de jogos.
Interface web	Página inicial e catálogo em desenvolvimento.
Autenticação, carrinho, compras e biblioteca	Integração completa com a aplicação ainda pendente.
Documentação acadêmica	Requisitos, diagramas e documentação de BDII disponíveis; artigo final ainda pendente.


Acompanhamento de BDII: a equipe marcou os 8 critérios técnicos/documentais internos como concluídos, sem contar apresentação oral. Há dez capturas de evidências publicadas; o log integral da restauração ainda não foi localizado. Isso não representa nota atribuída pelos professores nem conclusão da aplicação. Os registros detalhados estão na [matriz de avaliação](docs/matriz-avaliacao.md) e no [plano de testes](docs/plano-testes.md).
Funcionalidades previstas
- Cadastro, autenticação e perfis de usuário.
- Catálogo de jogos, pesquisa e visualização de detalhes.
- Carrinho, pedidos e simulação de pagamento.
- Biblioteca de jogos adquiridos e histórico de compras.
- Administração do catálogo e relatórios gerenciais.
- Auditoria, regras de integridade e rotinas de backup do banco.
As funcionalidades acima descrevem o escopo do projeto, não uma lista de recursos já disponíveis. Os estados e critérios de aceite de cada requisito estão em [Requisitos do sistema](docs/requisitos.md).
Tecnologias
Camada	Tecnologias
Front-end	HTML5, CSS3 e JavaScript
Back-end	Java 17, Spring Boot 3.5.6 e Spring JDBC
Banco de dados	PostgreSQL 14+, SQL e PL/pgSQL
Build	Maven
Modelagem	PlantUML e Mermaid
Versionamento	Git e GitHub


Arquitetura
```mermaid
flowchart LR
    N["Navegador<br/>HTML / CSS / JavaScript"] -->|HTTP / JSON| A["API Java<br/>Spring Boot"]
    A --> R["Camada de persistência<br/>Spring JDBC"]
    R --> B[("PostgreSQL")]
```
O esquema relacional detalhado está no [modelo relacional](docs/modelo-relacional.md), com tipos e restrições descritos no [dicionário de dados](docs/dicionario-de-dados.md).
Estrutura do repositório
.
├── backend/      Aplicação Java e testes
├── frontend/     Interface HTML, CSS e JavaScript
├── sql/          Scripts de criação, regras, consultas e testes
├── scripts/      Backup e restauração
├── docs/         Requisitos, diagramas, evidências e artigo
└── README.md     Apresentação e acesso à documentação
Como executar
Pré-requisitos
- Java 17 ou superior e Maven 3.9 ou superior.
- PostgreSQL 14 ou superior, com acesso ao psql (ou DBeaver para executar os scripts).
- Python 3 ou outro servidor HTTP estático para servir o front-end.
1. Clonar o projeto
git clone https://github.com/Belloli7/Projeto-Final---KODA-.git
cd Projeto-Final---KODA-
O repositório é privado. É necessário ter acesso autorizado para cloná-lo.

2. Preparar o banco de dados
Crie o banco com sql/00_criar_banco.sql e execute os scripts 01 a 08 na ordem numérica, conectado ao banco koda. Use um usuário com permissões adequadas, especialmente para a criação de roles.
<details>
<summary>Ver comandos pelo terminal (psql)</summary>

psql -U postgres -d postgres -f sql/00_criar_banco.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/01_tabelas.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/02_indices.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/03_dados_exemplo.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/04_views.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/05_triggers.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/06_procedures.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/07_permissoes.sql
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
</details>

Para trabalhar pelo DBeaver, siga o [guia de execução SQL](docs/execucao-dbeaver.md). Os testes de verificação do modelo estão em [`sql/10_validar_modelo.sql`](sql/10_validar_modelo.sql).

O script de permissões exige configuração de senhas individuais para koda_leitor, koda_api e koda_auditor. No psql, use \password nome_do_usuario como administrador. Não inclua credenciais reais no GitHub.
3. Iniciar a API
Defina as variáveis de ambiente indicadas em .env.example, incluindo DB_HOST, DB_PORT, DB_NAME, DB_USER e DB_PASSWORD. Em seguida:
cd backend
mvn spring-boot:run
Endpoints disponíveis na implementação inicial:
GET http://localhost:8080/api/health
GET http://localhost:8080/api/jogos
GET http://localhost:8080/api/jogos/{id}
A consulta de jogos depende de uma conexão funcional com o banco.
4. Iniciar a interface
Em outro terminal, a partir da raiz do projeto:
cd frontend
python -m http.server 5500
Abra http://localhost:5500. Caso o seu sistema use o comando python3, substitua python por python3.

Para backup e restauração, consulte o [guia específico](docs/backup-restore.md) antes de executar os scripts.
Documentação e entregas
A documentação foi separada por assunto para manter este README legível e permitir acesso direto aos materiais exigidos no trabalho integrado.
Engenharia de Software I
Material	Arquivos
Requisitos funcionais e não funcionais	[Especificação](docs/requisitos.md)
Casos de uso	[Descrição](docs/casos-de-uso.md) · [Diagrama](docs/imagens/casos-de-uso-koda.svg)
Diagrama de classes	[Visualização](docs/imagens/koda-diagrama-de-classes.svg) · [Documentação](docs/diagrama-classes.md)
Diagrama de sequência	[Visualização](docs/imagens/koda-diagrama-de-sequencia.svg) · [Documentação](docs/diagrama-sequencia.md)
Diagrama de atividades	[Visualização](docs/imagens/koda-diagrama-de-atividades.svg) · [Documentação](docs/diagrama-atividades.md)
Diagrama de estados	[Visualização](docs/imagens/koda-diagrama-de-estados.svg) · [Documentação](docs/diagrama-estados.md)
Planejamento do projeto	[Planejamento e atividades](docs/planejamento.md)


Os arquivos-fonte dos diagramas estão em [`docs/uml/`](docs/uml/).
Banco de Dados II
Material	Arquivos
Modelo lógico e normalização	[Modelo relacional](docs/modelo-relacional.md)
Tabelas, atributos e restrições	[Dicionário de dados](docs/dicionario-de-dados.md)
Criação da base, índices, views, triggers e procedures	[Scripts SQL](sql/)
Relatórios com JOINs e VIEWs	[Relatórios](docs/relatorios.md)
Usuários, grupos e privilégios	[Políticas de acesso](docs/politicas-de-acesso.md)
Backup e restore	[Procedimentos](docs/backup-restore.md)
Testes e resultados	[Plano de testes](docs/plano-testes.md) · [Evidências](docs/evidencias/BDII/README.md)


Programação II e entrega integrada
Material	Arquivos / situação
Código Java, POO e persistência	[`backend/`](backend/) — implementação em andamento
Interface e telas do sistema	[`frontend/`](frontend/) — versão inicial
Modelo de negócio	Visão geral · [Requisitos](docs/requisitos.md)
Critérios das três disciplinas	[Matriz de avaliação](docs/matriz-avaliacao.md)
Artigo no modelo UNOESC/ABNT e conclusões	[Roteiro do artigo](docs/artigo/roteiro-artigo.md) — pendente


Nota sobre a avaliação: o enunciado oficial inclui apresentação oral nas três disciplinas; o checklist interno do repositório acompanha os critérios sem essa etapa. Essa diferença deve ser confirmada com os professores. A conclusão dos critérios técnicos não substitui o artigo, a avaliação docente nem eventuais exigências de apresentação.
Equipe
- Alex de Bortoli
- Gabriel Klein
- Guilherme Bertol
- Pedro Belloli
<div align="center">

KODA · Trabalho Final Integrado · UNOESC · 2026/02
</div>
