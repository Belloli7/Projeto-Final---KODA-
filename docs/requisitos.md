# 📋 Requisitos do Sistema — KODA

> **Versão inicial (2026/02).** Estes requisitos foram propostos a partir da descrição do KODA feita pela equipe. **Não são uma transcrição do enunciado dos professores**, que define os critérios das disciplinas. As funcionalidades precisam ser implementadas, testadas e revistas durante o desenvolvimento.

## 1. Visão do sistema e modelo de negócio

O **KODA** é uma plataforma web acadêmica para venda **simulada** de jogos digitais e gerenciamento de biblioteca pessoal. Não há pagamento real, armazenamento de dados de cartão nem distribuição de licenças reais.

**Atores:** Visitante (pesquisa produtos/cadastra conta); Cliente (consulta, compra e acessa biblioteca); Administrador (mantém catálogo e consulta relatórios); Operador técnico (backup/restore e auditoria do banco).

## 2. Requisitos funcionais (RF)

Os RFs especificam **o que o sistema deve fazer**. Esta seção preserva os critérios de aceite originais e não representa o andamento atual: consulte exclusivamente a [matriz de avaliação](matriz-avaliacao.md) para o progresso das disciplinas. O catálogo React já foi demonstrado com dados reais em 03/11/2026 ([evidência](evidencias/KODA-integracao-react-postgresql.webp)).

| Código | Requisito | Ator | Prioridade | Critério de aceite |
|:--:|---|---|:--:|---|
| RF01 | Cadastrar cliente com nome, e-mail e senha. | Visitante | Alta | Cadastro válido persiste; e-mail duplicado é recusado; senha armazenada apenas como hash. |
| RF02 | Autenticar e encerrar sessões conforme perfil. | Cliente/Admin | Alta | Login válido permite acesso; senha inválida é recusada; usuário comum não acessa área admin. |
| RF03 | Listar jogos ativos e pesquisar por título/categoria. | Todos | Alta | Listagem e busca retornam jogos esperados; jogos desativados não aparecem. |
| RF04 | Mostrar página de detalhes do jogo. | Todos | Alta | Título, preço, descrição, categorias e imagem são mostrados; ID inválido retorna erro adequado. |
| RF05 | Montar carrinho e registrar pedido com seus itens. | Cliente | Alta | Pedido tem ao menos 1 item e total calculado; preço histórico preservado. |
| RF06 | Simular aprovação ou recusa do pagamento. | Cliente | Alta | Aprovação altera pedido para PAGO; aprovação duplicada/inválida é recusada; sem cobrança real. |
| RF07 | Disponibilizar jogos comprados na biblioteca pessoal. | Cliente | Alta | Após pedido pago, jogos aparecem para o dono sem duplicar. |
| RF08 | Consultar histórico de pedidos com valores e status. | Cliente | Média | Cliente visualiza apenas seus próprios pedidos. |
| RF09 | Cadastrar, editar e desativar jogos no painel. | Administrador | Alta | Apenas administradores alteram catálogo; dados e preços são validados. |
| RF10 | Consultar relatórios de vendas, faturamento e jogos mais vendidos. | Administrador | Alta | Resultados coerentes com vendas pagas, usando **JOINs e VIEWs**. |
| RF11 | Registrar auditoria de inserção/alteração de pagamentos. | Auditor técnico | Média | Cada evento registra operação, status anterior/novo, data e usuário do banco. |
| RF12 | Gerar backup e restaurar banco de teste. | Operador técnico | Alta | Backup criado e restauração verificada em base separada. |

## 3. Requisitos não funcionais (RNF)

RNFs definem **qualidade, tecnologia, segurança, manutenção e evidências** do projeto. Para a avaliação de atendimento, use a [matriz de avaliação](matriz-avaliacao.md), sem duplicar aqui um painel de progresso.

| Código | Categoria | Requisito não funcional | Como verificar |
|:--:|---|---|---|
| RNF01 | Linguagem / POO | Backend em Java 17+, usando encapsulamento, herança e polimorfismo. | Revisão de classes, testes POO. |
| RNF02 | Manutenibilidade | Padrão de nomes Java, separação de camadas e documentação **JavaDoc**. | Análise do código e JavaDoc gerado. |
| RNF03 | Persistência | PostgreSQL, modelo normalizado, PK/FK, UNIQUE, CHECK, índices e VIEWs. | Execução e testes dos scripts. |
| RNF04 | Consistência | Duas ou mais triggers e duas procedures para regras de integridade/transações. | Testes de sucesso e erro. |
| RNF05 | Segurança | Senhas protegidas, nenhuma credencial no Git e dados sensíveis não expostos. | Testar autenticação, acesso e revisão. |
| RNF06 | Autorização | Acesso controlado na API e no banco por usuários, roles/grupos e privilégios. | Casos de acesso permitido/negado. |
| RNF07 | Interface | Interface responsiva, navegável por teclado, com mensagens claras. | Teste em desktop/mobile e acessibilidade básica. |
| RNF08 | Recuperação | Procedimento de backup e restore documentado e reproduzível. | Restore verificado em banco de teste. |
| RNF09 | Versionamento | GitHub com commits compreensíveis, README organizado e documentação rastreável. | Inspeção de histórico e arquivos. |
| RNF10 | Testabilidade | Testes de POO, banco, API e fluxos de compra com resultados documentados. | Evidências no [plano de testes](plano-testes.md). |
| RNF11 | Documentação | Casos de uso, sequência, atividades, estado, classes, artigo UNOESC/ABNT e anexos. | Inspeção dos artefatos e [rubrica](matriz-avaliacao.md). |

## 4. Regras de negócio

- **RN01:** e-mail de conta deve ser único, com senha armazenada como hash adequado.
- **RN02:** apenas jogos ativos podem ser vendidos; jogos inativos não aparecem no catálogo.
- **RN03:** pedido só pode ser confirmado se possuir um ou mais itens.
- **RN04:** o valor total deve coincidir com a soma dos preços registrados nos itens.
- **RN05:** apenas pagamento PENDENTE de pedido ABERTO pode ser aprovado.
- **RN06:** aprovação deve marcar o pedido PAGO e liberar jogos na biblioteca sem duplicatas.
- **RN07:** pedido PAGO não pode ser cancelado pela procedure de cancelamento simples.
- **RN08:** o cliente acessa apenas os próprios pedidos/biblioteca, e só o administrador altera o catálogo.

> As restrições SQL fornecem **parte** dessas garantias e o backend Java já possui endpoints de cadastro, login JWT, pedidos, pagamento simulado e biblioteca. A demonstração do React em 03/11/2026 cobriu o **catálogo**, não os fluxos de compra pela interface. A aceitação acadêmica depende do professor.

## 5. Rastreabilidade

- [Casos de uso textuais](casos-de-uso.md) e [diagrama UML](uml/casos-de-uso.puml).
- [Diagrama relacional](modelo-relacional.md), [dicionário](dicionario-de-dados.md), [tabelas](../sql/01_tabelas.sql).
- [Relatórios com JOIN e VIEW](relatorios.md), [triggers](../sql/05_triggers.sql), [procedures](../sql/06_procedures.sql).
- [Matriz de avaliação de **todas as disciplinas**](matriz-avaliacao.md).
- [Plano de testes e evidências](plano-testes.md).

A especificação mantém o escopo e os critérios de aceite, sem atribuir notas ou status de conclusão. As evidências de execução ficam no [plano de testes](plano-testes.md), e o acompanhamento dos critérios na [matriz única](matriz-avaliacao.md).
