# Plano de testes e evidências — KODA

**Capturas atuais da interface (11/11/2026):** [oito imagens do fluxo React/Spring Boot](evidencias/koda-interface-2026-11-11/README.md) ilustram catálogo, carrinho, pedido #54 ABERTO, boleto/PIX fictícios, pagamento #54 PAGO, biblioteca e painel ADMIN. As capturas documentam a interface; os testes de integração, autorização e persistência são descritos separadamente neste arquivo.

## Edição de jogos ADMIN — implementação e testes de 16/11/2026

**JavaDoc — geração e publicação em 16/11/2026:** Maven `javadoc:javadoc` pelo Eclipse às **12h26min24s (-03:00)** retornou `BUILD SUCCESS` em **2,660 segundos**, com aviso não bloqueante sobre a opção `-1.1`. A saída foi gerada em `backend/target/reports/apidocs/` e copiada para `backend/docs/javadoc/`. A equipe publicou os arquivos HTML na branch `main`, no [commit `f851e97`](https://github.com/Belloli7/Projeto-Final---KODA-/commit/f851e97fe02f2ce2d12a867cc97d79102b0c8f21); a presença do método `editarJogo` na página do `JogoService` foi conferida no repositório.


**Nova execução Maven pelo Eclipse, confirmada em 16/11/2026 às 12h22 (Brasília):** `Tests run: 24, Failures: 0, Errors: 0, Skipped: 0` e `BUILD SUCCESS` (5,419 segundos). Distribuição: `UsuarioPooTest` 3; `UsuarioTest` 2; `JogoServiceAdminTest` 9; `PedidoServiceCancelamentoTest` 3; `UsuarioServiceApelidoTest` 7. Os **quatro testes novos da edição de jogos passaram**, juntamente com os 20 anteriores. A saída foi compartilhada pela equipe na conversa; **ainda não anexamos arquivo de log ou print ao repositório**. Avisos de carregamento dinâmico do agente Mockito/Byte Buddy não impediram o resultado positivo. **JavaDoc da nova versão gerado com `BUILD SUCCESS` e publicado no GitHub em 16/11/2026**. A execução de 11/11 permanece como registro histórico.


**Estado atualizado em 16/11/2026:** publicamos o formulário React, o endpoint `PUT /api/admin/jogos/{id}`, quatro novos casos JUnit em `JogoServiceAdminTest` e a migração [SQL 16](../sql/16_edicao_jogos.sql). **A equipe executou o script 16 no PostgreSQL local e confirmou os seis privilégios como `true`.** Depois de uma tentativa de salvar com erro HTTP 500, confirmou que uma **edição de preço pelo painel ADMIN foi salva com sucesso** após a correção das permissões. A validação do fluxo básico de alteração de preço está registrada como concluída; isso não equivale à execução de todos os cenários de edição. **A suíte Maven ampliada foi executada e passou com 24/24 testes em 16/11/2026; o JavaDoc desta versão foi gerado e publicado.** Os 20 testes aprovados em 11/11 permanecem registrados como resultado histórico.

**Preparação para outras instalações:** no DBeaver, conectado ao banco `koda` como administrador, execute `sql/16_edicao_jogos.sql` com Alt+X. As seis verificações devem retornar `true`. **No ambiente local já testado pela equipe, essa etapa foi concluída.** Não recrie tabelas: o modelo mantém 9 tabelas e 48 colunas. Ao atualizar os arquivos da aplicação em outra máquina, reinicie o backend e refaça o build React para acessar pela porta 8080.

**Roteiro de teste, usando apenas um jogo fictício novo:**
1. Cadastrar um jogo como ADMIN e abrir **Editar**.
2. Alterar título, descrição, preço, imagem e categoria; salvar e atualizar a página para conferir persistência.
3. Conferir o registro em `SELECT id, titulo, descricao, preco, imagem_url, ativo FROM public.jogo WHERE id = <id_de_teste>;` e a categoria em `SELECT c.nome FROM public.jogo_categoria jc JOIN public.categoria c ON c.id = jc.categoria_id WHERE jc.jogo_id = <id_de_teste>;`. A edição substitui as categorias anteriores por uma categoria.
4. Verificar rejeição de preço zero, negativo ou com mais de duas casas, categoria inexistente, imagem inválida e jogo inativo/inexistente. Um CLIENTE não deve editar (403), nem visitante sem JWT (401).
5. Se o jogo de teste tiver compra anterior, confirmar que `item_pedido.preco_unitario`, pedido e biblioteca não mudaram após a edição.
6. Rodar `mvn test` na pasta `backend` e depois `mvn javadoc:javadoc`; guardar os resultados e evidências da nova operação.

**Limite da evidência:** o fluxo de salvar uma alteração de preço foi confirmado pela equipe no navegador após executar o script 16, mas **não foi anexada evidência da resposta HTTP, consulta SQL de antes/depois ou persistência após recarregar a página**. Os testes de edição de título, descrição, imagem, categoria, permissões negativas e preservação da compra histórica ainda não possuem resultado integrado específico documentado. Os quatro casos JUnit novos **foram aprovados na execução Maven de 16/11/2026**; o JavaDoc desta versão **foi gerado com `BUILD SUCCESS` em 16/11/2026 e seus arquivos HTML foram publicados no GitHub, no commit `f851e97`**.

## Últimos resultados locais — 11/11/2026

Confirmamos login ADMIN e CLIENTE, criação e pagamento de pedido simulado com `DB_USER=koda_api`, pedido `PAGO` no histórico e jogos adquiridos na Biblioteca. A auditoria do pagamento **15** retornou `INSERT` (`PENDENTE`) e `UPDATE` (`PENDENTE` → `APROVADO`) sob `usuario_banco=koda_api`. Uma captura mostrou o histórico com pedidos `PAGO` e `CANCELADO`; ela não demonstra cancelamento posterior de pedido já pago. A migração 15 retornou `true, true, true, false, true, true`.

Executamos Maven `test` em **11/11/2026 às 11h58**: **20 testes, 0 falhas, 0 erros, 0 ignorados, BUILD SUCCESS**. O JavaDoc atualizado foi gerado e publicado em 11/11. A geração mais recente retornou `BUILD SUCCESS` com **100 avisos** de documentação. Publicamos [oito capturas recentes da interface](evidencias/koda-interface-2026-11-11/README.md) e conferimos no PostgreSQL local o esquema atualizado com **48 colunas**. Alguns cenários negativos integrados adicionais não têm registro de execução específico no repositório; isso não invalida os testes unitários e de rejeição já concluídos. Os resultados listados foram obtidos em nosso ambiente local, sem execução independente em outro computador.


## Correcao de permissao no fluxo de criacao de pedidos — 11/11/2026

Revisao do codigo: `PedidoRepository.atualizarTotal()` faz `UPDATE pedido.valor_total` apos inserir itens; a politica `07_permissoes.sql` antiga nao concedia UPDATE dessa coluna para `koda_api`. Corrigidos os grants de novas instalacoes e criada a migracao [15_permissoes_api_pedidos.sql](../sql/15_permissoes_api_pedidos.sql) para o banco existente. O script 05 teve sua abertura `AS $` da funcao de auditoria corrigida para novas instalacoes, sem necessidade de reexecutar triggers no banco existente.

**Concluído localmente em 11/11/2026:** migração 15 aplicada, privilégios conferidos e compra simulada validada sob `koda_api`. Nesta etapa de documentação, não realizamos novas alterações no banco local.

## Diagnóstico da trigger de auditoria — 11/11/2026

Diagnóstico original: `has_table_privilege('koda_api', 'public.auditoria_pagamento', 'INSERT') = false`. Esse `false` permanece intencional. A migração [14](../sql/14_auditoria_privilegios.sql) foi aplicada por nós em 11/11/2026; o DBeaver confirmou proprietário `postgres`, `security_definer=true`, `search_path=pg_catalog, pg_temp` e trigger ativa. O pagamento 15 comprovou INSERT/UPDATE na auditoria sob `koda_api`, sem escrita direta do papel na tabela.


**Status (20/10/2026):** validação acadêmica de BDII concluída nos cenários relatados por nós; dez capturas dos resultados locais foram publicadas em 26/10/2026 na [pasta BDII](evidencias/BDII/README.md); o log integral da restauração ainda não foi localizado. A conferência documental não corresponde a uma nova execução do PostgreSQL.

## Resumo do progresso de Banco de Dados II — 20/10/2026

**Checklist de BDII sem apresentação oral: 8/8 objetivos concluídos (100%).** A [matriz de acompanhamento](matriz-avaliacao.md) considera apenas os critérios técnicos/documentais das três disciplinas, sem apresentação oral. O acompanhamento não substitui a avaliação oficial nem equivale a nota atribuída pelo professor.

- **Modelo relacional:** os 9 testes somente de leitura do [verificador físico](../sql/10_validar_modelo.sql) foram executados no DBeaver, banco `koda`, com resultados esperados. Testes 1, 2, 3, 5, 6, 7 e 8 retornaram **zero divergências**; teste 4 retornou **OK** para 9 PK, 9 FK, 7 UNIQUE e 10 CHECK; teste 9 apresentou 10 expressões CHECK, revisadas contra [`sql/01_tabelas.sql`](../sql/01_tabelas.sql) sem diferenças identificadas. Esquema: 9 tabelas e 47 colunas.
- **Relatórios, triggers, procedures e constraints:** JOINs e 3 VIEWs, 2 triggers, 2 procedures e testes positivos/negativos de regras de integridade confirmados no cenário de compra simulada.
- **Usuários e grupos:** os três perfis PostgreSQL (`koda_leitor`, `koda_api` e `koda_auditor`) autenticaram via SQL Shell (`psql`) e realizaram consultas permitidas e tentativas negadas conforme a matriz de privilégios, detalhadas abaixo.
- **Backup/restore:** backup Custom do banco `koda` restaurado em `koda_restauracao`, com conferência de 6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 triggers e 2 procedures.
- **README e documentação:** histórico local, limitações e referências aos arquivos SQL registrados no GitHub.

**Evidência de entrega:** dez capturas reais dos testes estão em [evidências BDII](evidencias/BDII/README.md), sem publicar o arquivo de backup. Ainda é necessário conferir o log integral da restauração, se disponível, e obter avaliação docente. **As confirmações refletem nossas execuções do PostgreSQL local.** Mantemos as capturas e saídas disponíveis como evidências dos resultados.

## Execução atualizada dos testes Java — 10/11/2026 às 23h50 (horário de Brasília)

**Resultado registrado em captura dos nossos testes:** execução Maven `test` pelo Eclipse, no projeto `backend`, com **20 testes executados, 0 falhas, 0 erros e 0 ignorados**, encerrando com **`BUILD SUCCESS`**. A captura mostra resultados positivos de `JogoServiceAdminTest`, `PedidoServiceCancelamentoTest` e `UsuarioServiceApelidoTest`, entre outras classes da suíte. A alteração do preço mínimo do cadastro ADMIN já estava versionada antes dessa execução.

**Limite da evidência:** o resultado foi lido no print apresentado na conversa. O arquivo PNG **ainda não foi anexado à pasta de evidências do repositório**; não equivale a uma nova execução independente. A geração e publicação do JavaDoc atualizado foram posteriormente concluídas em 11/11/2026.

## Geração local do JavaDoc — 10/11/2026 às 23h57 (horário de Brasília)

**Resultado registrado em nossa captura de tela:** o Maven `javadoc:javadoc`, executado pelo Eclipse no projeto `backend`, terminou com **`BUILD SUCCESS`** e **29 avisos (`warnings`)**. Os avisos não impediram a geração, mas devem ser revisados para melhorar a qualidade da documentação.

**Atualização histórica:** o JavaDoc inicialmente pendente foi regenerado e publicado em 11/11/2026 em [`backend/docs/javadoc/`](../backend/docs/javadoc/index.html). A execução de **11/11** registrou 100 avisos de documentação, mas `BUILD SUCCESS`; posteriormente, a edição ADMIN foi incorporada e o JavaDoc foi gerado e publicado novamente em **16/11**. A captura da geração inicial permanece histórica.

## Complemento de Programação II — 28/10/2026

**Critérios 2 a 7:** registrados como concluídos no acompanhamento interno. POO demonstrada em `Usuario`, `Cliente`, `Administrador` e nos testes `UsuarioPooTest` e `UsuarioTest`; JavaDoc gerado; código Java organizado por responsabilidades; persistência demonstrada em PostgreSQL; e os **dez prints reais do critério 6** publicados em [evidências das funcionalidades extras](evidencias/evidencias%20-%20funcionalidades%20extras/README.md), incluindo respostas HTTP 401, 403, pagamento aprovado e negado, biblioteca e auditoria. O histórico Git encontra-se disponível.

**Critério 1 (registro histórico e atualização):** em 03–05/11/2026, apenas o catálogo React havia sido demonstrado e registramos que a professora admite **interface simples, priorizando o backend**. Em 09/11/2026, acrescentamos e testamos as telas React de cadastro, login, carrinho, pedidos, boleto fictício, pagamento simulado, histórico e biblioteca. Essas telas chamam os endpoints Java existentes. **Critério 8:** apresentação oral individual pendente. Critérios 9 e 10 excluídos temporariamente do checklist operacional por solicitação da equipe, sem eliminação das exigências oficiais. Os testes aqui descritos são execuções anteriores relatadas e fotografadas por nós; nenhuma nova execução ocorreu nesta atualização documental.

## Registro complementar — catálogo React integrado (03/11/2026)

**Cenário dos nossos testes manuais:** PostgreSQL ativo, backend Spring Boot iniciado no Eclipse (porta `8080`) e frontend React iniciado com `npm.cmd run dev -- --port 5500 --strictPort` (porta `5500`). Abrimos `http://localhost:8080/api/jogos` e obtivemos resposta JSON com seis jogos ativos: Chrono Circuit, Forja do Norte, Lendas do Eclipse, Nebula Drift, Noite no Farol e Pixel Valley. Em seguida, acessamos o React em `http://localhost:5500/` e observamos os mesmos jogos, títulos, preços e categorias, sem mensagem de API indisponível.

**Resultado esperado:** a interface consumir `GET /api/jogos` e apresentar os registros reais do banco `koda`, sem fallback de jogos fictícios. **Resultado que registramos em 03/11:** seis jogos exibidos. **Evidências daquela etapa:** [captura inicial do catálogo](evidencias/KODA-integracao-react-postgresql.webp) e [captura com as seis capas locais](evidencias/koda_1200_20.webp). **Na data dessa captura antiga**, os campos `imagem_url` estavam nulos; posteriormente, em 09/11/2026, executamos no DBeaver a atualização de descrições e caminhos das seis imagens pelo script [`sql/12_capas_descricoes_jogos.sql`](../sql/12_capas_descricoes_jogos.sql) e confirmamos o resultado no banco local. O frontend também usa capas locais em `public/capas/`. Se a API falhar, mostra erro e catálogo vazio.

**Limite dessas capturas históricas:** elas não comprovam os fluxos ampliados em 09/11/2026; as telas de login, pedido, pagamento e biblioteca foram adicionadas depois e registramos testes locais positivos. Em 05/11/2026 havíamos registrado a orientação de que a professora aceitava uma interface simples, desde que o backend atendesse aos critérios. Posteriormente, publicamos [oito capturas atuais da interface em 11/11/2026](evidencias/koda-interface-2026-11-11/README.md), que complementam as evidências históricas desta seção. O status dos critérios fica **somente** na [matriz de avaliação](matriz-avaliacao.md).

## Complemento de execução pelo Eclipse (03/11/2026)

Registramos ter preparado o build React com [`PREPARAR-KODA-PARA-ECLIPSE.cmd`](../PREPARAR-KODA-PARA-ECLIPSE.cmd) e aberto a interface pela **porta 8080**, iniciando apenas `KodaApplication.java` no Eclipse, com PostgreSQL ativo. O primeiro acesso mostrou HTTP 401 porque o endereço do navegador continha caracteres extras; ao usar exatamente `http://localhost:8080/`, registramos que a página abriu. O procedimento foi testado em nosso ambiente Windows, sem nova execução em outro computador. As instruções estão em [abrir-interface-pelo-eclipse.md](abrir-interface-pelo-eclipse.md).

**Limites da etapa de 03/11 e situação atual:** quando o React foi servido pelo Eclipse nessa data, a captura apresentada era do catálogo. Em 09/11 a interface do repositório passou a incluir login, carrinho, compra simulada e biblioteca, relatados como testados por nós no ambiente local. Para visualizar a versão nova pela porta **8080** é necessário refazer o build estático conforme [preparo para Eclipse](abrir-interface-pelo-eclipse.md); na porta **5500** o Vite serve o desenvolvimento atualizado. Relatórios SQL continuam no DBeaver/psql; o painel ADMIN passou a permitir **cadastrar, consultar, editar e desativar jogos** (RF14) em 16/11/2026. A exclusão continua lógica, sem remoção física; o salvamento de uma edição de preço foi confirmado após executar o script de permissões 16. [Evidências de backend/API anteriores](evidencias/evidencias%20-%20funcionalidades%20extras/README.md).

## Registro complementar — testes locais do frontend ampliado (09/11/2026)

Registramos ter executado o catálogo com as seis novas capas e descrições, o fluxo de carrinho e pedido, a abertura do boleto demonstrativo, a confirmação de **pagamento fictício** e a biblioteca digital, com resultado satisfatório. Também conferimos no DBeaver as seis descrições e caminhos `imagem_url` atualizados em `public.jogo` e confirmamos que as imagens estavam publicadas no GitHub. **Evidências:** realizamos os testes locais, registramos conferências no DBeaver e publicamos posteriormente [oito capturas das telas do sistema](evidencias/koda-interface-2026-11-11/README.md). As capturas demonstram estados visuais, não todos os detalhes das respostas HTTP; verificações específicas adicionais podem ser documentadas quando necessárias à entrega. A avaliação docente permanece independente.

## Como registrar uma execução
Para cada caso anotar: identificação, data, responsável, pré-condições, dados fictícios usados, comandos/passos, resultado esperado, observado e captura/log. Nunca incluir senhas nem dados pessoais reais.

| ID | Verificação | Esperado | Rubrica associada | Resultado |
|:--:|---|---|---|:--:|
| T01 | Cadastro/login e controle de acesso | Cadastro válido, e-mail repetido rejeitado e área admin protegida | PII-01, RNF05/06 | 🟡 Login ADMIN/CLIENTE e bloqueios HTTP 401/403 registrados; teste específico de cadastro com e-mail duplicado não está individualizado nas evidências |
| T02 | Catálogo, busca e detalhes | Consultas GET válidas e erro para jogo inexistente | PII-01/05 | 🟡 Consulta `GET /api/jogos` + catálogo React demonstrados em 03/11/2026; falta comprovar teste de ID inexistente, responsividade e fluxos adicionais exigidos |
| T03 | Carrinho e pedido | Um ou mais itens, total consistente, preço histórico preservado | PII-01, BDII-03 | ✅ Fluxo positivo de carrinho/pedido testado localmente; [capturas atuais](evidencias/koda-interface-2026-11-11/README.md) mostram carrinho e pedidos, e testes SQL documentam persistência. Outros casos de erro são complementares |
| T04 | Confirmar pagamento | Procedure aprova pendente, recusa duplicados e libera biblioteca | BDII-05/06 | ✅ Fluxos principais e testes negativos documentados: pedido 1 PAGO/APROVADO com biblioteca liberada, pedido 2 CANCELADO, IDs inexistentes bloqueados, cancelamento de pago negado e confirmação repetida recusada; cenários integrados adicionais podem complementar a cobertura |
| T05 | Auditar pagamentos | Registra INSERT/UPDATE e não permite adulteração pelo operador | BDII-04/05 | ✅ INSERT/UPDATE de pagamentos 1 e 2 confirmados; acesso direto do auditor a UPDATE pagamento negado no psql; não é teste de todos os caminhos da API |
| T06 | Relatórios | JOINs e VIEWs refletem totais dos pedidos pagos | BDII-02 | ✅ Cenário simples confirmado por nós: JOIN de categorias (7 linhas), 3 VIEWs após compra e faturamento preservado em 1 pedido/R$ 79,90 após cancelamento |
| T07 | Constraints/índices | Scripts criam esquema; FK/UNIQUE/CHECK rejeitam dados inválidos | BDII-01/03 | ✅ 9/9 verificações detalhadas do modelo aprovadas por nós no DBeaver, incluindo PK/FK/UNIQUE/CHECK e DEFAULT; testes negativos de CHECK, UNIQUE e FK aprovados; índices informados como criados |
| T08 | Roles e privilégios | Perfis só executam ações permitidas | BDII-04 | ✅ 3 grupos/3 logins e verificações de catálogo; autenticação real dos três via psql, `SELECT current_user, current_database()` confirmado; leituras permitidas e ações negadas testadas com cada perfil (detalhes abaixo) |
| T09 | Backup e restauração | Dump criado e restaurado numa base separada | BDII-07 | ✅ Validação acadêmica do cenário: backup Custom restaurado em `koda_restauracao`; 6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 procedures confirmados por consultas; revisar log completo antes de declarar ausência de avisos |
| T10 | Testes Java e JavaDoc | `mvn test` e geração de JavaDoc | PII-02/03/04 | ✅ Histórico: 5 testes aprovados em 27/10. **Última execução Maven (16/11): 24 testes, 0 falhas, 0 erros, `BUILD SUCCESS`**; JavaDoc da edição ADMIN gerado e publicado em `backend/docs/javadoc/` em 16/11 |
| T11 | Responsividade/acessibilidade | Interfaces usam teclado, funcionam em desktop/mobile | RNF07 | ⏳ |
| T12 | Coerência documental | RF, UML, banco, artigo e README correspondentes à entrega | ESI-01–07, BDII-08 | 🟡 Requisitos, diagramas, testes e README técnico revisados até 11/11; artigo UNOESC/ABNT e conferência final da entrega permanecem em aberto |

Comandos sugeridos, **não executados nem validados aqui**:

```bash
cd backend
mvn test
mvn javadoc:javadoc

# Na raiz do repositório, com PostgreSQL preparado
psql -U postgres -d koda -v ON_ERROR_STOP=1 -f sql/08_relatorios.sql
```


## Scripts organizados a partir do editor do DBeaver — 20/10/2026

Reunimos o SQL do editor usado durante os testes para separacao dos arquivos `08_relatorios.sql` e `09_testes.sql`. O arquivo 08 preserva os relatorios anteriores e acrescenta a consulta de vendas detalhadas; o arquivo 09 contem SELECTs de verificacao, blocos DO de CHECK/UNIQUE/FK e inspecao de privilegios. As inserções de pedidos/pagamentos e as chamadas `CALL sp_confirmar_pagamento(1)` e `CALL sp_cancelar_pedido(2)` já executadas estão documentadas no histórico de resultados desta página, **não como comandos reexecutáveis no arquivo 09**. Os scripts 08 e 09 agora usam um comentário breve antes de cada consulta ou teste.

O texto recebido tinha fragmento solto de `AND p.status = 'ABERTO'` sem inicio de instrucao; o fragmento nao foi incluido como codigo executavel. A reorganizacao em GitHub nao significa nova execucao dos testes. 

## Revisão documental do modelo relacional — 20/10/2026

Revisados os arquivos `docs/modelo-relacional.md` e `docs/dicionario-de-dados.md` de acordo com `sql/01_tabelas.sql`. O diagrama agora descreve **9 tabelas**, seus campos e relacionamentos; corrigida a cardinalidade `pedido`–`item_pedido` para refletir que a tabela pode inicialmente não ter itens. O dicionário detalha **47 colunas** com tipos, nulidade, chaves, padrões e regras. Acrescentada justificativa de 1FN, 2FN e 3FN, explicitando os totais armazenados e o preço histórico. **Revisão documental apenas:** nenhuma alteração ou novo teste foi executado no PostgreSQL. A validação acadêmica final da normalização permanece sujeita à avaliação do professor; posteriormente os nove testes físicos foram concluídos, como registrado abaixo.

**Testes físicos de contagem no DBeaver (20/10/2026, registro histórico):** confirmamos no banco `koda` **9 tabelas, 47 colunas, 9 chaves estrangeiras** e os seguintes totais de restrições no esquema `public`: **9 PRIMARY KEY, 9 FOREIGN KEY, 7 UNIQUE e 10 CHECK**. Os SELECTs efetivamente executados foram registrados como testes 19 a 22 no `sql/09_testes.sql`. Essa foi a conferência de contagens de 20/10, anterior aos nove testes detalhados também concluídos naquela data. **Após a inclusão de `usuario.apelido`, conferimos novamente a contagem atual de 48 colunas**; não atribuímos os nove resultados históricos à nova versão.

**Validação de contagens do modelo no DBeaver (20/10/2026):** confirmamos **9 tabelas, 47 colunas, 9 PKs, 9 FKs, 7 UNIQUE e 10 CHECKs** no esquema `public` do banco `koda`. São contagens de objetos, não inspeção individual das definições. As nove consultas detalhadas de `sql/10_validar_modelo.sql` foram executadas por nós posteriormente, em 20/10/2026, com resultados registrados na seção de complemento de validação física abaixo.

**Auditoria estática complementar do modelo (20/10/2026):** conferidos por comparação automática os 47 nomes das colunas do diagrama e do dicionário em relação ao SQL, inclusive tipos e nulidade, sem divergências encontradas. Revisadas as 9 FKs, cardinalidades, 7 UNIQUE adicionais, 9 PKs e 10 CHECKs esperados. Ampliado `sql/10_validar_modelo.sql` com testes somente de leitura de tabelas, colunas, tipos, NOT NULL, identidade, PK/UNIQUE por coluna, FK, ações de exclusão/atualização, CHECK por tabela e presença de DEFAULTs. **Situação histórica do momento da revisão estática:** ainda não havia sido executado no DBeaver. **Atualização de 20/10/2026:** executamos todos os nove testes e registramos resultados satisfatórios abaixo.

## Registro das nossas execuções — 20/10/2026

**Ambiente:** DBeaver, PostgreSQL `koda`. Registramos os resultados das nossas execuções locais e preservamos as capturas disponíveis; a organização deste documento não constitui uma nova execução do banco.

**Cenário de compra fictícia:**
- Usuário fictício de teste com e-mail reservado `cliente.teste@koda.invalid` e marcador de senha sem autenticação válida.
- Criado pedido **ID 1**, status `ABERTO`, valor total **79,90**.
- Adicionado jogo **Nebula Drift** (ID 1) como item por **79,90**.
- Criado pagamento fictício **ID 1**, status `PENDENTE`.
- Trigger `tg_auditar_pagamento`: confirmamos os eventos `INSERT` (NULL → PENDENTE) e `UPDATE` (PENDENTE → APROVADO) para o pagamento 1.
- `CALL sp_confirmar_pagamento(1)`: equipe confirmou pedido `PAGO` e pagamento `APROVADO`.
- Trigger `tg_liberar_biblioteca`: equipe confirmou **Nebula Drift na biblioteca** do cliente fictício via JOIN.
- Views `vw_faturamento_mensal`, `vw_jogos_mais_vendidos` e `vw_vendas_detalhadas`: equipe confirmou um pedido pago, o jogo Nebula Drift e a receita de R$ 79,90.

**Consultas executadas para o pedido 1 (resultados confirmados por nós):**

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

**Teste de erro da Stored Procedure de confirmação (20/10/2026):** executamos no PostgreSQL `DO $$` com `CALL sp_confirmar_pagamento(-9999)` e conferência da mensagem de erro `Pagamento -9999 nao existe.`. Foi confirmado o NOTICE `TESTE APROVADO: pagamento inexistente bloqueado!`. Teste negativo não alterou pedidos/pagamentos existentes e foi acrescentado a `sql/09_testes.sql`.

**Teste negativo da procedure de cancelamento (20/10/2026):** executamos bloco `DO $` com `CALL sp_cancelar_pedido(-9999)` e confirmamos o NOTICE `TESTE APROVADO: pedido inexistente bloqueado!`. A procedure rejeitou o ID inexistente e o teste não alterou os pedidos válidos. Registrado em `sql/09_testes.sql`.

**Teste de pedido pago (20/10/2026):** confirmamos no DBeaver a mensagem `TESTE APROVADO: cancelamento de pedido pago bloqueado!` ao executar bloco `DO $$` com `CALL sp_cancelar_pedido(1)`. O pedido 1 já estava pago e a procedure impediu o cancelamento. Código adicionado como teste 15 em `sql/09_testes.sql`.

**Teste de confirmação repetida (20/10/2026):** registramos sucesso ao executar bloco `DO $$` com `CALL sp_confirmar_pagamento(1)` e tratamento do erro `Pagamento e pedido precisam estar pendente e aberto.`. Confirmamos a mensagem `TESTE APROVADO: confirmação repetida bloqueada!`; o pagamento 1 já estava aprovado. Código registrado no teste 16 do `sql/09_testes.sql`.

**Cenário de cancelamento fictício:**
- Criado pedido **ID 2**, com **Pixel Valley** (jogo ID 5) e valor **R$ 49,90**.
- Inserido pagamento pendente vinculado ao pedido 2.
- Executado `CALL sp_cancelar_pedido(2)`; confirmamos pedido e pagamento no status `CANCELADO`.
- Consulta à auditoria do pagamento do pedido 2 mostrou `INSERT` (NULL → PENDENTE) e `UPDATE` (PENDENTE → CANCELADO).
- Após o cancelamento, consultamos `vw_faturamento_mensal` e confirmamos **1 pedido pago** e **faturamento R$ 79,90**: o pedido cancelado não foi somado.
- Consulta à biblioteca do cliente após o cancelamento: apareceu **somente Nebula Drift**; **Pixel Valley não apareceu**, conforme nossa conferência.

**Teste de restrições do pedido confirmado em 20/10/2026:**
- Consulta `pg_constraint` para a tabela `pedido` retornou restrições cadastradas.
- Execução do bloco `DO` com `INSERT INTO pedido (usuario_id, valor_total)` usando valor negativo `-10.00` foi bloqueada pela restrição `CHECK`; confirmamos a mensagem `TESTE APROVADO: valor negativo bloqueado!`.
- O bloco possui captura de exceção `check_violation` e erro explícito caso o banco aceitasse o valor; não há inserção inválida persistida no cenário de sucesso.
- Teste de `UNIQUE` em `pagamento(pedido_id)`: confirmamos a mensagem `TESTE APROVADO: pagamento duplicado bloqueado!` ao tentar cadastrar outro pagamento para o pedido 1 usando bloco `DO` e captura `unique_violation`. Nenhum pagamento duplicado foi persistido.
- Teste de `FOREIGN KEY` em `item_pedido(pedido_id)`: confirmamos a mensagem `TESTE APROVADO: chave estrangeira bloqueou o pedido inexistente!` ao tentar inserir item apontando para pedido `-9999` em um bloco `DO` com tratamento `foreign_key_violation`. Nenhum item inválido foi persistido.

**Permissão de leitura validada em 20/10/2026:** confirmamos a consulta `has_table_privilege('koda_leitor','public.jogo','SELECT') = true` e `has_table_privilege('koda_leitor','public.pedido','SELECT') = false`. Esta consulta verifica privilégios cadastrados, **não** autenticação numa sessão real com esse usuário.

**Permissão de auditoria validada em 20/10/2026:** confirmamos `has_table_privilege('koda_auditor', 'public.auditoria_pagamento', 'SELECT') = true` e `has_table_privilege('koda_auditor', 'public.auditoria_pagamento', 'UPDATE') = false`. É teste de privilégios cadastrados; não é teste de login efetivo.

**EXECUTE das Stored Procedures validado em 20/10/2026:** confirmamos via `has_function_privilege` o resultado `true, true, false` para: `koda_api` executar `sp_confirmar_pagamento(bigint)`, `koda_api` executar `sp_cancelar_pedido(bigint)` e `koda_leitor` executar `sp_confirmar_pagamento(bigint)`, respectivamente. Este teste verifica as ACLs, não autenticação/login real nem execução com a identidade da aplicação.

**Teste de permissões do operador (20/10/2026):** confirmamos com `has_table_privilege` que `koda_api` tem `INSERT` na tabela `pedido` (`true`), não tem `UPDATE` direto em `pedido` (`false`) nem em `pagamento` (`false`). Registrado como teste 17 em `sql/09_testes.sql`. Trata-se de verificação de privilégios cadastrados, não de login real autenticado.

**Teste de conexão dos roles (20/10/2026):** confirmamos que os usuários `koda_leitor`, `koda_api` e `koda_auditor` aparecem com `rolcanlogin = true` e `has_database_privilege(..., 'CONNECT') = true` no banco `koda`. O teste foi incluído no `sql/09_testes.sql` como teste 18. É conferência das permissões no catálogo, **não** prova de autenticação efetiva nem de senha configurada.

**Login real do usuário de leitura (20/10/2026):** abrimos o SQL Shell (`psql`), conectamo-nos como administrador e definimos a senha privada do usuário `koda_leitor` via `\\password koda_leitor` e confirmamos uma conexão autenticada bem-sucedida ao banco `koda` usando `\\c koda koda_leitor localhost 5432`, exibindo o prompt `koda=>`. A senha não foi coletada ou versionada. **Atualização posterior em 20/10/2026:** confirmamos SELECT permitido em `jogo`, SELECT negado em `pedido` e autenticação de `koda_api` e `koda_auditor`, conforme tabela de testes autenticados abaixo.

**Backup informado como concluído (20/10/2026 às 15:38:15, GMT-03:00):**
- No DBeaver, selecionamos backup completo e formato **Custom** (`pg_dump`), com extensão sugerida `.backup` para o arquivo.
- Captura de tela do progresso mostra `pg_dump: saving database definition`, operações `dumping contents` nas nove tabelas (`auditoria_pagamento`, `biblioteca`, `categoria`, `item_pedido`, `jogo`, `jogo_categoria`, `pagamento`, `pedido` e `usuario`) e a mensagem de conclusão da tarefa.
- Localizamos o arquivo `C:\\Users\\USUARIO\\dump-koda-202610201538.backup` no Windows. O formato selecionado foi **Custom**. Em 26/10/2026, conferimos nas propriedades do arquivo tamanho de 36,0 KB (36.914 bytes), evidenciado no print BD10.
- Criamos o banco separado `koda_restauracao` e confirmamos que iniciou o assistente de restauração sobre ele, sem opções `DROP` ou `CREATE DATABASE` e com o arquivo indicado.
- Captura do log de `pg_restore` mostra restauração de ACLs (inclusive para as três views) e a mensagem **"Tarefa 'Restauração do PostgreSQL' completa" em 20/10/2026 às 15:55:46 GMT-03:00**.
- **Verificação dos dados concluída por nós:** SELECT executado no banco `koda_restauracao` confirmou `current_database() = 'koda_restauracao'`, 6 linhas em `jogo`, 2 em `pedido` e 2 em `pagamento`.
- **Verificação de objetos concluída por nós:** no banco `koda_restauracao`, consulta ao catálogo confirmou **3 VIEWs**, **2 TRIGGERs não internas** e **2 Stored Procedures** com os nomes esperados.
- O requisito de demonstração do fluxo de **backup e restore** tem evidência de recuperação dos dados e principais objetos. Ainda convém inspecionar o log completo de `pg_restore` para eventuais avisos e guardar os prints para a apresentação; as permissões de login globais não fazem parte do backup do banco.
- O `pg_dump` de um banco não faz backup dos usuários/grupos globais do cluster PostgreSQL. Os comandos de criação de roles estão documentados separadamente em `sql/07_permissoes.sql`.

**Próximas ações de entrega:** preservar o arquivo `.backup` fora do GitHub; revisar, se recuperável, o log integral da restauração e complementar os dez prints já publicados com outras evidências que o professor solicitar. O banco original `koda` permanece como ambiente de trabalho. Casos negativos adicionais das procedures são recomendáveis para ampliar cobertura, mas não foram exigidos para considerar o cenário acadêmico testado.

**Não repetir** `CALL sp_confirmar_pagamento(1)` ou `CALL sp_cancelar_pedido(2)`: ambos os pedidos já foram processados.

Antes da entrega, registrar resultados observados e incluir evidências verificáveis.

## Complemento de validação física do modelo — 20/10/2026

**Ambiente:** banco `koda`, PostgreSQL acessado pelo DBeaver. Executamos os nove testes do [`sql/10_validar_modelo.sql`](../sql/10_validar_modelo.sql) em 20/10/2026, na versão histórica de 47 colunas, e confirmamos os resultados. Posteriormente, a contagem atual de 48 colunas também foi conferida:

| Teste | Validação | Resultado informado |
|---|---|---|
| 1 | Existência das 9 tabelas | 0 divergências |
| 2 | 47 nomes de colunas, tipos, NOT NULL e identidade | 0 divergências |
| 3 | 9 relacionamentos de chaves estrangeiras | 0 divergências |
| 4 | Contagem de restrições | OK: 9 PK, 9 FK, 7 UNIQUE, 10 CHECK |
| 5 | Colunas integrantes das PK e UNIQUE | 0 divergências |
| 6 | Ações e validação das FKs | 0 divergências |
| 7 | Quantidade de CHECK por tabela | 0 divergências |
| 8 | Presença de DEFAULTs por coluna | 0 divergências |
| 9 | Conteúdo das expressões CHECK | 10 expressões listadas; confronto com o SQL sem diferença identificada |

**Limite:** isso confirma a correspondência do modelo instalado com o esquema esperado nos nove testes realizados, mas não substitui a análise de normalização pelo professor. Esses testes não alteraram dados.

## Complemento de testes autenticados de acesso — 20/10/2026

**Ambiente:** SQL Shell (`psql`), banco `koda`, logins reais com senhas definidas privadamente via `\password` pelo administrador `postgres`. **Nenhuma senha foi compartilhada ou versionada.** As saídas e confirmações abaixo foram fornecidas por nós.

| Usuário autenticado | Comando / ação | Resultado observado |
|---|---|---|
| `koda_leitor` | `SELECT current_user, current_database();` | `koda_leitor / koda` |
| `koda_leitor` | `SELECT id, titulo, preco FROM jogo;` | Permitido; 6 jogos |
| `koda_leitor` | `SELECT * FROM pedido;` | Negado: permissão negada para `pedido` |
| `koda_api` | `SELECT current_user, current_database();` | `koda_api / koda` |
| `koda_api` | `SELECT id, status, valor_total FROM pedido;` | Permitido; pedido 1 PAGO/R$ 79,90 e pedido 2 CANCELADO/R$ 49,90 |
| `koda_api` | `UPDATE pedido SET status = 'ABERTO' WHERE id = -9999;` | Negado: permissão negada para `pedido` |
| `koda_auditor` | `SELECT current_user, current_database();` | `koda_auditor / koda` |
| `koda_auditor` | `SELECT * FROM auditoria_pagamento;` | Permitido; 4 linhas de auditoria (INSERT/UPDATE dos pagamentos 1 e 2) |
| `koda_auditor` | `SELECT * FROM pedido;` | Negado: permissão negada para `pedido` |
| `koda_auditor` | `SELECT * FROM vw_faturamento_mensal;` | Permitido; outubro/2026: 1 pedido pago, faturamento R$ 79,90 |
| `koda_auditor` | `UPDATE pagamento SET status = 'PENDENTE' WHERE id = -9999;` | Negado: permissão negada para `pagamento` |

Os dois comandos de UPDATE negativo usaram `id = -9999` para não atingir os registros reais; ambos foram bloqueados pelo controle de privilégios. Os testes positivos comprovam o acesso consultivo; não foi realizada operação de INSERT real com a identidade `koda_api` nem execução das procedures sob esse login — os respectivos privilégios foram conferidos por consultas ao catálogo.

**Conclusão:** os três perfis autenticados respeitaram a política acadêmica de acesso nos cenários positivos e negativos testados. A separação de acesso **não constitui endurecimento de segurança suficiente para produção**; consultar [políticas de acesso](politicas-de-acesso.md).


## Novo cenário — apelido do usuário (09/11/2026)

**Situação atual:** `UsuarioServiceApelidoTest` integrou a suíte Maven de **20 testes aprovados** em 11/11/2026, e confirmamos **48 colunas** no banco local após a migração `sql/11_apelido_usuario.sql`. Como verificação manual adicional do formulário, podemos conferir no navegador o fluxo de editar um apelido e entrar novamente, sem afirmar que esse roteiro específico foi reexecutado nesta revisão. Esperado: o nickname aparece no cabeçalho, enquanto nome de cadastro, email, perfil e senha não mudam. Salvar o apelido vazio deve remover o nickname. Tentativas com espaços internos ou acima de 32 caracteres devem ser rejeitadas pela API. O verificador `sql/10_validar_modelo.sql` foi atualizado para **48 colunas**; a contagem atual já foi conferida no PostgreSQL local. Os nove testes detalhados publicados no histórico correspondem à versão anterior de 47 colunas, sem log completo atualizado anexado.


## Complemento — nome e nickname de qualquer conta

**Roteiro complementar sem registro de execução manual específico:** criar duas contas novas com nomes diferentes, fazer login em cada uma e usar **Meu perfil → Nome de cadastro e Apelido → Salvar alterações**. O endpoint `PATCH /api/usuarios/me` deve atualizar somente a conta identificada pelo JWT, sem aceitar um ID fornecido pelo cliente. Conferir após logout/login que nome e nickname persistem. Testar apelido vazio, nome com menos de 2 caracteres, nome acima de 120 caracteres, apelido com espaços, apelido acima de 32 caracteres e tentativa sem token. Confirmar que e-mail, senha e perfil permanecem inalterados. O script `sql/11_apelido_usuario.sql` deve ser reexecutado de forma segura para conceder privilégios de atualização quando aplicável. A implementação foi adicionada, mas este cenário **não está declarado como executado por nós**.


## Cenários novos — PIX por botão, cancelamento e jogos ADMIN (10/11/2026)

**Status: fluxos básicos verificados localmente, com evidências visuais publicadas.** Em 10/11/2026, abrimos o painel ADMIN em nosso computador, com seis jogos ativos visíveis, e a verificação de autorização exibiu `Acesso administrativo autorizado.`. A [galeria publicada em 11/11](evidencias/koda-interface-2026-11-11/README.md) também documenta visualmente a área administrativa. Em atualização posterior, confirmamos o funcionamento local da simulação de PIX e do cancelamento de pedidos (N01–N03), bem como o cadastro e a desativação de jogos pelo painel ADMIN (N06–N07). A [galeria atual](evidencias/koda-interface-2026-11-11/README.md) documenta essas telas; logs HTTP específicos de algumas operações podem ser acrescentados, se solicitados. A preservação de biblioteca após desativação de jogo ainda não possui uma evidência individualizada. O bloqueio de cancelamento de pedido PAGO já foi demonstrado na procedure SQL; os cenários negativos N04–N05, N08–N09 e N12 não possuem documentação completa da execução integrada de todas as rotas. Use apenas dados fictícios de teste, nunca remova os seis jogos originais para validar N07.

| ID | Cenário de verificação | Resultado esperado |
|---|---|---|
| N01 | CLIENTE cria pedido ABERTO e abre PIX simulado | Exibe QR Code demonstrativo não escaneável, número e valor do pedido; pedido permanece ABERTO até clicar no botão. **Fluxo básico testado localmente; a [galeria atual](evidencias/koda-interface-2026-11-11/README.md) inclui a tela de PIX demonstrativo.** |
| N02 | CLIENTE confirma PIX demonstrativo | POST /api/pedidos/{id}/pagamento retorna sucesso; pedido PAGO; jogo aparece na biblioteca. **Confirmação manual testada localmente; a galeria registra estados da interface e não substitui logs específicos da API.** |
| N03 | CLIENTE cria outro pedido ABERTO e clica em Cancelar pedido | POST /api/pedidos/{id}/cancelar retorna status CANCELADO. **Cancelamento funcional nos testes locais; pode-se anexar log específico da requisição, se exigido.** |
| N04 | CLIENTE tenta cancelar pedido PAGO ou CANCELADO | API rejeita a solicitação; status e biblioteca não mudam |
| N05 | CLIENTE tenta cancelar pedido de outra conta | API rejeita operação; nenhuma alteração no banco |
| N06 | ADMIN cadastra jogo com título, descrição, preço e categoria existentes | POST /api/admin/jogos retorna HTTP 201 e o jogo aparece no catálogo. **Cadastro testado localmente; a galeria atual mostra o formulário ADMIN, mas não um log HTTP de criação nem um teste específico de persistência após recarregar a página.** |
| N07 | ADMIN desativa jogo de teste e consulta a biblioteca de comprador anterior | Jogo desaparece do catálogo ativo; pedido e biblioteca anteriores continuam preservados. **Desativação testada localmente; a galeria mostra a área ADMIN, mas não um log HTTP específico. A preservação das compras de um jogo desativado ainda não possui evidência própria.** |
| N08 | CLIENTE ou visitante tenta acessar rotas /api/admin/jogos | HTTP 403 com CLIENTE e HTTP 401 sem JWT |
| N09 | Cadastro ADMIN com categoria inexistente, imagem inválida, preço zero, inferior a R$ 0,01 ou negativo | API rejeita os dados sem criar jogo; o formulário exige R$ 0,01 ou mais e o backend aplica a mesma regra |
| N10 | Verificação de privilégios do papel koda_api depois de sql/13_admin_catalogo.sql | INSERT/UPDATE(ativo) em jogo permitidos; UPDATE direto em pedido/pagamento continua negado |
| N11 | Conta de teste promovida a ADMIN por responsável autorizado, logout/login, tela ADMIN e botão Verificar autorização | Painel administrativo carregado e API `/api/admin/status` responde com autorização. **Resultado de autorização confirmado localmente; o painel ADMIN está na galeria publicada, mas a captura da resposta específica de `/api/admin/status` não está anexada separadamente.** |
| N12 | Cadastro normal de novo usuário e tentativa de acessar funções ADMIN | Novo cadastro permanece CLIENTE; API recusa requisições administrativas sem JWT ADMIN |

Executar `./mvnw test` caso haja wrapper Maven; em instalações Eclipse com Maven instalado, usar `mvn test` na pasta `backend`. Também é possível executar os testes JUnit em `backend/src/test/java/br/edu/unoesc/koda/service/` pelo Eclipse.

**Testes de preço mínimo (11/11/2026):** `JogoServiceAdminTest.java` inclui casos unitários para aceitar R$ 0,01 e rejeitar R$ 0,00, R$ -0,01 e R$ 0,001. Esses testes fazem parte da suíte Maven executada com **20/20 aprovações**. Uma eventual conferência manual específica do formulário ADMIN é complementar; os testes unitários não modificam o banco de dados.

**Arquivos de teste adicionados:** `PedidoServiceCancelamentoTest.java` e `JogoServiceAdminTest.java`. Os testes usam mocks e não alteram o PostgreSQL. Registramos resultado positivo nos fluxos básicos de PIX, cancelamento e cadastro/desativação ADMIN (N01–N03, N06–N07). As [capturas atuais](evidencias/koda-interface-2026-11-11/README.md) foram publicadas, mas não substituem logs individuais de todas as rotas. N04–N05, N08–N09 e N12 permanecem como cenários de cobertura integrada ainda sem resultados específicos documentados; o bloqueio de cancelamento de pedido PAGO já consta nos testes SQL. A preservação de compras anteriores após desativação também não possui evidência individualizada. N11 possui registro visual da área ADMIN na galeria publicada; o resultado específico da requisição de autorização foi confirmado nos testes locais, mas não aparece isoladamente na captura da galeria. O JavaDoc já foi regenerado e publicado em `backend/docs/javadoc/` após a validação do Java.
