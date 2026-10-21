# Casos de uso — KODA

**Modelo de requisitos propostos; não significa que as funcionalidades já estejam implementadas.** O diagrama de casos de uso foi elaborado e conferido pela equipe em 20/10/2026.

![Diagrama de casos de uso do KODA](imagens/casos-de-uso-koda.svg)

**Arquivos:** [diagrama SVG para visualização](imagens/casos-de-uso-koda.svg) · [código PlantUML editável](uml/casos-de-uso.puml) · [requisitos RF01–RF12](requisitos.md).

| Caso | Requisitos | Ator | Pré-condição | Fluxo principal resumido | Alternativa / pós-condição |
|---|---|---|---|---|---|
| UC01 — Criar conta | RF01 | Visitante | Sem sessão | Informar nome, e-mail e senha → validar → gravar hash e conta | E-mail duplicado/dados inválidos impedem cadastro |
| UC02 — Login/logout | RF02 | Cliente/Admin | Conta existente | Informar credenciais → validar senha → iniciar sessão → encerrar quando solicitado | Credenciais inválidas não abrem sessão |
| UC03 — Navegar catálogo | RF03/RF04 | Todos | Nenhuma | Listar jogos ativos → buscar/filtrar → abrir detalhes | Não encontrado: mensagem clara, sem mudança de dados |
| UC04 — Comprar jogo | RF05/RF06 | Cliente | Autenticado e jogo ativo | Escolher itens → calcular pedido → pagamento fictício → confirmar compra | Valor inválido/pedido vazio/pagamento rejeitado: não liberar biblioteca |
| UC05 — Biblioteca | RF07 | Cliente | Autenticado | Listar títulos do próprio usuário, adquiridos em pedido pago | Biblioteca vazia: mensagem específica; outros usuários não visíveis |
| UC06 — Histórico | RF08 | Cliente | Autenticado | Consultar pedidos, datas, itens, valores e estado | Nenhum pedido: resultado vazio |
| UC07 — Gerenciar catálogo | RF09 | Admin | Autenticado como admin | Cadastrar/editar/desativar jogos | Clientes recebem acesso negado |
| UC08 — Emitir relatórios | RF10 | Admin | Autenticado como admin | Selecionar relatório → consultar JOIN/VIEW → exibir consolidação | Sem vendas: sem registros; cliente não autorizado |
| UC09 — Auditoria | RF11 | Auditor técnico | Acesso ao banco | Consultar histórico de pagamentos | Sem alterações: resultado vazio, logs preservados |
| UC10 — Backup/restore | RF12 | Operador técnico | Credenciais de banco | Gerar dump → restaurar banco de teste → verificar consistência | Banco inválido/falha não deve afetar banco principal |

**Rastreabilidade:** RF01–RF12 em [especificação](requisitos.md); avaliação ESI-01 em [matriz](matriz-avaliacao.md).

**Validação do critério de Engenharia de Software I — casos de uso:** a imagem exportada do PlantUML e o código-fonte representam os cinco atores (*Visitante*, *Cliente*, *Administrador*, *Auditor Técnico* e *Operador Técnico*) e os dez casos de uso documentados acima (UC01–UC10), além de **Encerrar sessão** e **Simular pagamento** (incluído em **Comprar jogos**). O caso UC02 contempla realizar login e encerrar sessão; UC03 agrupa navegação, filtros e detalhes do catálogo; UC04 compreende a compra e o pagamento fictício; UC10 cobre backup e restauração. O artefato UML está produzido e vinculado à especificação. Isso **não** constitui teste das funcionalidades da aplicação nem substitui a avaliação do professor.
