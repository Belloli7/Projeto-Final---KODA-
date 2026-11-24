# Guia de demonstração — KODA

Este documento apresenta uma sequência sugerida para a demonstração das principais funcionalidades do sistema KODA.

## 1. Preparação do ambiente

- Verificar se o PostgreSQL está em execução.
- Iniciar a aplicação Spring Boot.
- Acessar a interface web do KODA.
- Verificar a disponibilidade do catálogo de jogos.

## 2. Demonstração das funcionalidades

| Etapa | Funcionalidade | Resultado esperado |
|---|---|---|
| 01 | Consultar catálogo | Exibição dos jogos disponíveis. |
| 02 | Pesquisar e filtrar jogos | Exibição dos jogos correspondentes à pesquisa. |
| 03 | Cadastrar cliente | Criação de uma nova conta. |
| 04 | Realizar login | Autenticação do usuário. |
| 05 | Adicionar jogos ao carrinho | Exibição dos itens selecionados e do valor total. |
| 06 | Criar pedido | Registro do pedido com estado ABERTO. |
| 07 | Simular pagamento | Alteração do pedido para PAGO. |
| 08 | Consultar biblioteca | Exibição dos jogos adquiridos. |
| 09 | Consultar histórico | Exibição dos pedidos realizados. |
| 10 | Acessar área administrativa | Gerenciamento do catálogo por usuário ADMIN. |

## 3. Demonstração técnica

- Apresentar os diagramas UML.
- Explicar a arquitetura do sistema.
- Apresentar o modelo relacional do banco de dados.
- Demonstrar consultas SQL e relatórios.
- Explicar o funcionamento das procedures e triggers.
- Apresentar os registros de testes.

## 4. Cuidados durante a demonstração

- Utilizar contas e dados fictícios.
- Não expor senhas ou credenciais.
- Informar que os pagamentos são exclusivamente simulados.
- Verificar a integração entre frontend, backend e banco de dados antes da apresentação.

## Documentação relacionada

- [README principal](../README.md)
- [Requisitos do sistema](requisitos.md)
- [Plano de testes](plano-testes.md)
- [Modelo relacional](modelo-relacional.md)
- [Diagramas UML](uml/)
