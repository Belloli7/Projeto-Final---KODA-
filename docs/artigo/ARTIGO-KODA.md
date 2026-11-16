# KODA: DESENVOLVIMENTO DE UMA PLATAFORMA ACADÊMICA PARA DISTRIBUIÇÃO SIMULADA DE JOGOS DIGITAIS

**Gabriel Klein; Pedro Belloli; Alex De Bortoli; Guilherme Bertol**  
Universidade do Oeste de Santa Catarina (UNOESC) — Campus São Miguel do Oeste  
Curso de Ciência da Computação  
Trabalho Final Integrado — Programação II, Engenharia de Software I e Banco de Dados II  
São Miguel do Oeste — SC, 2026

> **Nota para finalização institucional:** este texto foi elaborado a partir do repositório do projeto. Antes da entrega, aplicar o arquivo-modelo oficial disponibilizado na trilha da UNOESC, conferir as regras ABNT exigidas pelos professores e completar eventuais dados de identificação acadêmica que o modelo solicitar. As imagens e os diagramas referenciados abaixo estão no próprio repositório.

## RESUMO

Este artigo apresenta o desenvolvimento do KODA, uma plataforma acadêmica destinada à distribuição simulada de jogos digitais, construída como trabalho integrado das disciplinas de Programação II, Engenharia de Software I e Banco de Dados II, do curso de Ciência da Computação da Universidade do Oeste de Santa Catarina (UNOESC), Campus São Miguel do Oeste. O sistema foi desenvolvido com interface React e TypeScript, API em Java com Spring Boot e banco de dados PostgreSQL. A aplicação reúne catálogo de jogos, pesquisa, filtros, cadastro e autenticação de usuários, carrinho, criação e acompanhamento de pedidos, pagamento fictício e biblioteca digital. Também disponibiliza funções administrativas para cadastro, edição e desativação lógica de jogos. Na camada de banco de dados foram implementados modelo relacional, restrições de integridade, índices, visões, procedimentos armazenados, gatilhos, auditoria e perfis de acesso. A documentação contempla cinco diagramas UML e procedimentos de backup e restauração. Os resultados registrados incluem a execução local de 24 testes automatizados Java, sem falhas ou erros, a conferência local de um esquema com nove tabelas e 48 colunas, testes de permissões e auditoria, consultas gerenciais e restauração de backup em banco separado. Os registros históricos de validação do modelo com 47 colunas são apresentados separadamente da conferência posterior das 48 colunas. O pagamento é exclusivamente demonstrativo, sem cobrança financeira ou integração bancária. Conclui-se que o projeto integrou conceitos de programação orientada a objetos, engenharia de software e banco de dados em uma aplicação funcional em ambiente acadêmico, embora ainda existam limitações de segurança, cobertura de testes integrados e adequação para produção.

**Palavras-chave:** desenvolvimento de software; Java; React; PostgreSQL; jogos digitais.

## ABSTRACT

This article presents the development of KODA, an academic platform for the simulated distribution of digital games, created as an integrated project for the Programming II, Software Engineering I and Database II courses of the Computer Science program at the University of Western Santa Catarina (UNOESC), São Miguel do Oeste campus. The system was built with a React and TypeScript web interface, a Java and Spring Boot API, and a PostgreSQL database. Its features include a game catalog, search and filters, user registration and authentication, a shopping cart, orders, fictitious payment confirmation and a digital library. The platform also provides administrative functions for registering, editing and logically deactivating games. The database layer includes a relational model, integrity constraints, indexes, views, stored procedures, triggers, auditing and access profiles. The project documentation contains five UML diagrams and backup and restore procedures. The recorded results include 24 automated Java tests executed locally, with no failures or errors; a local check of a schema containing nine tables and 48 columns; access-control and auditing checks; management queries; and restoration of a backup to a separate database. The historical validation tests performed when the schema had 47 columns are distinguished from the later check of the 48-column version. Payment is demonstrative only and does not involve actual charges or banking integration. The project integrated object-oriented programming, software engineering and database concepts in an academic application, while retaining limitations related to security, integrated test coverage and production readiness.

**Keywords:** software development; Java; React; PostgreSQL; digital games.


## 1 INTRODUÇÃO

A distribuição digital de jogos envolve diferentes operações, como apresentação de produtos, consulta de informações, gerenciamento de contas, registro de compras e disponibilização dos itens adquiridos. Mesmo em uma aplicação de finalidade acadêmica, essas operações exigem integração entre interface, regras de negócio e armazenamento persistente, além de mecanismos para controlar o acesso e preservar a consistência das informações.

Nesse contexto, foi desenvolvido o KODA, uma plataforma acadêmica de distribuição simulada de jogos digitais. A proposta consiste em reunir, em uma única aplicação, um catálogo de jogos, funcionalidades de conta de usuário, carrinho, pedidos, confirmação fictícia de pagamento e biblioteca digital. O projeto também contempla uma área administrativa para gerenciamento do catálogo e uma estrutura de banco de dados voltada ao registro das operações e à geração de relatórios.

O problema que orientou o desenvolvimento foi a necessidade de construir uma aplicação integrada que demonstrasse, na prática, os conteúdos trabalhados em três disciplinas do curso de Ciência da Computação: Programação II, Engenharia de Software I e Banco de Dados II. Para isso, não bastava criar somente telas de navegação. Era necessário estabelecer comunicação entre o frontend e uma API, persistir os dados em um banco relacional e implementar regras para pedidos, pagamentos simulados, permissões e auditoria.

A justificativa do projeto está na possibilidade de aplicar os conteúdos das disciplinas em um sistema com diferentes camadas e responsabilidades. A implementação permite exercitar programação orientada a objetos, organização em camadas, autenticação, modelagem relacional, consultas SQL, transações, procedimentos armazenados, gatilhos e documentação por diagramas UML.

O objetivo geral é desenvolver e documentar uma plataforma acadêmica para distribuição simulada de jogos digitais, integrando interface web, API Java e banco de dados PostgreSQL. Como objetivos específicos, definiram-se: (a) implementar catálogo, cadastro e autenticação de usuários; (b) permitir criação, consulta e cancelamento de pedidos dentro das regras estabelecidas; (c) simular a confirmação de pagamento e liberar os jogos na biblioteca; (d) oferecer operações administrativas de gerenciamento do catálogo; (e) modelar e implementar a estrutura relacional; (f) criar relatórios, rotinas de integridade e auditoria; (g) definir perfis e privilégios de acesso; e (h) documentar a arquitetura, os fluxos e os testes realizados.

O escopo é acadêmico. Os jogos, as compras e os pagamentos são fictícios. O sistema não realiza cobranças reais, não coleta dados de cartão e não possui integração com bancos ou instituições de pagamento. Portanto, a aplicação não deve ser considerada pronta para uso em produção.

## 2 MODELO DE NEGÓCIO E REQUISITOS DO SISTEMA

### 2.1 Proposta e atores

O KODA funciona como uma plataforma de catálogo e aquisição simulada de jogos digitais. O visitante pode consultar o catálogo e criar uma conta. Após autenticação, o cliente pode selecionar jogos, criar pedidos, visualizar as opções demonstrativas de pagamento, confirmar uma simulação, consultar o histórico e acessar sua biblioteca. O administrador pode verificar sua autorização e gerenciar os jogos disponíveis.

Foram definidos cinco atores na documentação de casos de uso:

- **Visitante:** consulta jogos disponíveis e realiza o cadastro de uma conta.
- **Cliente:** autentica-se, cria e cancela pedidos ainda abertos, simula pagamentos e consulta pedidos e biblioteca.
- **Administrador:** utiliza o perfil ADMIN para verificar a autorização e cadastrar, consultar, editar e desativar jogos.
- **Auditor técnico:** consulta os registros de auditoria e os relatórios autorizados no PostgreSQL.
- **Operador técnico:** realiza atividades de configuração de acesso, backup e restauração do banco de dados.

O modelo não representa uma operação comercial real. Não há processamento financeiro, emissão de boleto bancário ou liquidação de PIX. A interface apresenta um boleto de demonstração e um QR Code ornamental de PIX, que não é escaneável. A confirmação é feita por um botão que chama a API de pagamento fictício.

