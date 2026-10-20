# Planejamento de atividades

## Metodologia proposta
Kanban no GitHub Projects, com colunas **Backlog → A fazer → Em desenvolvimento → Em revisão → Concluído**. Cada tarefa deve ter responsável, critério de aceite e issue vinculada; usar pull requests para revisão.

## Fases
| Fase | Entregas | Critério de pronto |
|---|---|---|
| 1. Requisitos | Escopo, RF/RNF, casos de uso | Revisado pelos 4 integrantes |
| 2. Modelagem | Modelo normalizado e dicionário | Tabelas e chaves coerentes |
| 3. Banco | Scripts, índices, views, procedures, triggers e perfis | Testes SQL reproduzíveis |
| 4. Backend | CRUD, autenticação, compra, biblioteca, JavaDoc | Endpoints e testes |
| 5. Frontend | Catálogo, formulários, administração, biblioteca | Integração funcional |
| 6. ES I | 5 tipos de diagramas e planejamento | Diagramas correspondem à implementação |
| 7. Entrega | README, artigo UNOESC/ABNT, capturas e ensaio | Checklist validado e revisado |

## Como trabalhar em equipe
- **Alex, Gabriel, Guilherme e Pedro:** divisão de responsabilidades a ser definida em reunião.
- Registrar decisões em issues.
- Não publicar credenciais, arquivos .env nem backups com dados.
- Testar scripts primeiro em banco de desenvolvimento.
- Marcar somente entregas efetivamente validadas como concluídas.

## Convenção de commits
`docs: ...`, `feat: ...`, `fix: ...`, `test: ...`, `chore: ...`.
