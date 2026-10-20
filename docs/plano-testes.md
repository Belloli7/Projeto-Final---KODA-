# Plano de testes e evidências — KODA

**Status:** roteiro de validação; **ainda não há resultados executados e registrados neste arquivo**.

## Como registrar uma execução
Para cada caso anotar: identificação, data, responsável, pré-condições, dados fictícios usados, comandos/passos, resultado esperado, observado e captura/log. Nunca incluir senhas nem dados pessoais reais.

| ID | Verificação | Esperado | Rubrica associada | Resultado |
|:--:|---|---|---|:--:|
| T01 | Cadastro/login e controle de acesso | Cadastro válido, e-mail repetido rejeitado e área admin protegida | PII-01, RNF05/06 | ⏳ |
| T02 | Catálogo, busca e detalhes | Consultas GET válidas e erro para jogo inexistente | PII-01/05 | ⏳ |
| T03 | Carrinho e pedido | Um ou mais itens, total consistente, preço histórico preservado | PII-01, BDII-03 | ⏳ |
| T04 | Confirmar pagamento | Procedure aprova pendente, recusa duplicados e libera biblioteca | BDII-05/06 | ⏳ |
| T05 | Auditar pagamentos | Registra INSERT/UPDATE e não permite adulteração pelo operador | BDII-04/05 | ⏳ |
| T06 | Relatórios | JOINs e VIEWs refletem totais dos pedidos pagos | BDII-02 | ⏳ |
| T07 | Constraints/índices | Scripts criam esquema; FK/UNIQUE/CHECK rejeitam dados inválidos | BDII-01/03 | ⏳ |
| T08 | Roles e privilégios | Perfis só executam ações permitidas | BDII-04 | ⏳ |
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

Antes da entrega, preencher resultados observados e incluir evidências verificáveis.
