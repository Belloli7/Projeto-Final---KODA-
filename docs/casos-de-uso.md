# Casos de uso — KODA

**Modelo proposto, não implementação concluída.** A referência gráfica inicial está em [UML](uml/casos-de-uso.puml).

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

O desenho atual de casos de uso é uma **versão resumida**. Deve ser revisado para refletir todos os atores/casos, incluindo cadastro, login, relatório e fluxos técnicos.
