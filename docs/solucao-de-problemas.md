# Solução de problemas — KODA

Este documento reúne possíveis problemas durante a execução local do sistema KODA e orientações para sua resolução.

## Problemas frequentes

| Problema | Possível causa | Solução sugerida |
|---|---|---|
| API não inicia | Configuração incorreta do ambiente | Verificar as variáveis de ambiente e as credenciais do banco. |
| Falha na conexão com o banco | PostgreSQL indisponível | Verificar se o serviço está em execução e se a porta 5432 está correta. |
| Porta 8080 ocupada | Outro processo utilizando a porta | Encerrar o processo conflitante. |
| Catálogo não carrega | API indisponível | Verificar o backend e acessar o endpoint /api/jogos. |
| Interface não inicia | Dependências ausentes | Executar npm ci na pasta do frontend. |
| Imagens não aparecem | Caminhos incorretos ou arquivos ausentes | Verificar a pasta de capas e os caminhos registrados no banco. |
| Falha na autenticação | Credenciais inválidas ou token expirado | Conferir os dados de acesso e realizar um novo login. |
| Acesso administrativo negado | Usuário sem perfil ADMIN | Verificar o perfil da conta e renovar a autenticação. |
| Pagamento simulado não aprovado | Pedido ou pagamento em estado inválido | Conferir o estado do pedido e as regras de negócio. |
| Interface desatualizada no Eclipse | Build antigo do frontend | Executar novamente o script de preparação do KODA para o Eclipse. |

## Verificação inicial

Antes de investigar um problema específico, recomenda-se:

- Verificar se o PostgreSQL está ativo.
- Conferir as configurações do ambiente.
- Verificar se o backend está em execução.
- Consultar o endpoint /api/health.
- Conferir as mensagens de erro no terminal ou console.
- Verificar se as migrações necessárias foram aplicadas.

## Documentação relacionada

- [Instalação e execução](../README.md#instalação-e-execução)
- [Plano de testes](plano-testes.md)
- [Requisitos do sistema](requisitos.md)
- [Backup e restauração](backup-restore.md)
