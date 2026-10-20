# Requisitos e modelo de negócio — KODA

**Status: especificação inicial (sujeita à validação com a equipe e os professores).**

## Negócio
Plataforma acadêmica para comercialização simulada de jogos digitais. O visitante visualiza o catálogo; o cliente autenticado poderá realizar pedidos, ter pagamento simulado e consultar sua biblioteca; o administrador gerencia catálogo e relatórios.

## Requisitos funcionais
| ID | Regra/funcionalidade |
|---|---|
| RF01 | Cadastrar conta com e-mail único e senha armazenada como hash seguro. |
| RF02 | Autenticar cliente e administrador e proteger rotas por perfil. |
| RF03 | Listar jogos ativos e filtrar por título/categoria. |
| RF04 | Exibir preço, descrição, categorias e dados de um jogo. |
| RF05 | Criar pedido com jogos escolhidos e preço congelado por item. |
| RF06 | Simular pagamento: aprovar ou recusar sem transação bancária real. |
| RF07 | Liberar biblioteca após pedido pago, sem duplicar licenças. |
| RF08 | Exibir histórico de pedidos do usuário autenticado. |
| RF09 | Permitir CRUD controlado de catálogo ao administrador. |
| RF10 | Consultar faturamento, vendas e jogos mais vendidos com views/joins. |
| RF11 | Registrar auditoria de alterações de pagamento. |
| RF12 | Produzir backup, testar restauração e documentar recuperação. |

## Requisitos não funcionais
- RNF01 — Backend em Java com POO e JavaDoc.
- RNF02 — PostgreSQL com PK, FK, UNIQUE, CHECK, índices, views, duas triggers e duas procedures.
- RNF03 — Dados pessoais e senhas não devem ser expostos em respostas ou commits.
- RNF04 — Interface responsiva e textos acessíveis.
- RNF05 — Uso de commits Git e documentação rastreável no README.
- RNF06 — Validação da autorização no servidor; não confiar em controles de UI.

## Regras de negócio
1. Um usuário possui e-mail único; a senha é armazenada apenas como hash.
2. Cada pedido possui ao menos um jogo antes de ser pago.
3. O preço do pedido é preservado no item_pedido.
4. Somente pagamento simulado pendente correspondente a pedido aberto pode ser confirmado.
5. Confirmar pagamento marca pedido como pago e libera jogos na biblioteca.
6. Uma biblioteca não pode conter o mesmo jogo duplicado para um usuário.
7. Um pedido pago não pode ser cancelado pelo fluxo simples.
8. Apenas perfis administrativos gerenciam catálogo; cliente acessa apenas seus próprios dados.

**Situação:** as regras 1–7 possuem elementos estruturais SQL iniciais; a validação completa, sobretudo autorização e fluxos de API, permanece pendente.
