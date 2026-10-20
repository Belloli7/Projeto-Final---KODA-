# Plano de testes e evidências — KODA

**Status:** execução local parcial informada pela equipe em 20/10/2026; resultados ainda precisam de capturas de tela/logs para evidência de entrega. O assistente não executou PostgreSQL localmente.

## Como registrar uma execução
Para cada caso anotar: identificação, data, responsável, pré-condições, dados fictícios usados, comandos/passos, resultado esperado, observado e captura/log. Nunca incluir senhas nem dados pessoais reais.

| ID | Verificação | Esperado | Rubrica associada | Resultado |
|:--:|---|---|---|:--:|
| T01 | Cadastro/login e controle de acesso | Cadastro válido, e-mail repetido rejeitado e área admin protegida | PII-01, RNF05/06 | ⏳ |
| T02 | Catálogo, busca e detalhes | Consultas GET válidas e erro para jogo inexistente | PII-01/05 | ⏳ |
| T03 | Carrinho e pedido | Um ou mais itens, total consistente, preço histórico preservado | PII-01, BDII-03 | 🟡 Parcial: pedido 1 e Nebula Drift inseridos por SQL por R$ 79,90; carrinho Java não testado |
| T04 | Confirmar pagamento | Procedure aprova pendente, recusa duplicados e libera biblioteca | BDII-05/06 | 🟡 Parcial: CALL confirmou pagamento 1, pedido 1 PAGO e jogo na biblioteca; faltam casos de erro/duplicidade |
| T05 | Auditar pagamentos | Registra INSERT/UPDATE e não permite adulteração pelo operador | BDII-04/05 | 🟡 Parcial: auditoria de INSERT com status PENDENTE confirmada; UPDATE ainda precisa de consulta |
| T06 | Relatórios | JOINs e VIEWs refletem totais dos pedidos pagos | BDII-02 | 🟡 Parcial: JOIN jogos/categorias retornou 7 linhas; view de vendas consultada vazia antes da compra; relatórios pós-pagamento pendentes |
| T07 | Constraints/índices | Scripts criam esquema; FK/UNIQUE/CHECK rejeitam dados inválidos | BDII-01/03 | 🟡 Parcial: 9 tabelas e índices informados como criados; faltam testes de constraints |
| T08 | Roles e privilégios | Perfis só executam ações permitidas | BDII-04 | 🟡 Parcial: 3 grupos, 3 logins e consultas de ACL confirmados; faltam testes de sessão real por perfil |
| T09 | Backup e restauração | Dump criado e restaurado numa base separada | BDII-07 | ⏳ |
| T10 | Testes Java e JavaDoc | `mvn test` e `mvn javadoc:javadoc` executados | PII-02/03/04 | ⏳ |
| T11 | Responsividade/acessibilidade | Interfaces usam teclado, funcionam em desktop/mobile | RNF07 | ⏳ |
| T12 | Coerência documental | RF, UML, banco, artigo e README correspondentes à entrega | ESI-01–07, BDII-08 | ⏳ |

Comandos sugeridos, **não executados nem validados aqui**:

```bash
cd backend
mvn test
mvn javadoc:javadoc

# Na raiz do repositório, com PostgreSQL preparado
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
```

## Registro de execução informado pela equipe — 20/10/2026

**Ambiente:** DBeaver, PostgreSQL `koda`. Registro fundamentado nas respostas e capturas da equipe; não representa execução do banco local pelo assistente.

**Cenário de compra fictícia:**
- Usuário fictício de teste com e-mail reservado `cliente.teste@koda.invalid` e marcador de senha sem autenticação válida.
- Criado pedido **ID 1**, status `ABERTO`, valor total **79,90**.
- Adicionado jogo **Nebula Drift** (ID 1) como item por **79,90**.
- Criado pagamento fictício **ID 1**, status `PENDENTE`.
- Trigger `tg_auditar_pagamento`: equipe confirmou `INSERT` na auditoria com novo status `PENDENTE`.
- `CALL sp_confirmar_pagamento(1)`: equipe confirmou pedido `PAGO` e pagamento `APROVADO`.
- Trigger `tg_liberar_biblioteca`: equipe confirmou **Nebula Drift na biblioteca** do cliente fictício via JOIN.

**Próximos passos (consultas somente leitura, ainda não executadas):**

```sql
-- Confirmar o evento UPDATE que aprovou o pagamento.
SELECT operacao, status_anterior, status_novo
FROM auditoria_pagamento
WHERE pagamento_id = 1
ORDER BY id;

-- Validar faturamento após a compra.
SELECT mes, pedidos_pagos, faturamento
FROM vw_faturamento_mensal
ORDER BY mes DESC;

-- Validar ranking de jogos após a compra.
SELECT jogo, unidades_vendidas, receita
FROM vw_jogos_mais_vendidos
ORDER BY unidades_vendidas DESC;
```

**Não repetir** `CALL sp_confirmar_pagamento(1)`: o pagamento fictício já foi aprovado.

Antes da entrega, registrar resultados observados e incluir evidências verificáveis.
