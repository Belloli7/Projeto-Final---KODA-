# Backup e recuperação

Scripts iniciais em [scripts/backup.sh](../scripts/backup.sh) e [scripts/restore.sh](../scripts/restore.sh).

## Política proposta
- Backup lógico PostgreSQL em formato custom `pg_dump -Fc`.
- Frequência recomendada durante desenvolvimento: antes de migrações e ao fim de alterações relevantes. Em uso real: agendamento, retenção e armazenamento seguro fora do Git.
- Teste de restauração sempre em ambiente separado, antes de usar um banco valioso.
- Os backups podem conter informações pessoais; criptografar/limitar acesso se existirem dados reais.

## Executar
```bash
export DB_HOST=localhost DB_PORT=5432 DB_USER=postgres DB_NAME=koda
export PGPASSWORD="senha_local" # preferir .pgpass em um ambiente real
bash scripts/backup.sh

# Em um banco DE TESTE previamente criado e descartável:
export DB_NAME=koda_teste_restauracao
export CONFIRMAR_RESTAURACAO=SIM
bash scripts/restore.sh backups/arquivo.dump
```

**Risco:** o restore usa `--clean --if-exists`, removendo objetos existentes do banco de destino. Não executar em banco com dados importantes. Validar integridade com contagens e consultas de relatório após a restauração.

**Pendente:** registrar evidências de backup, restore e métricas (tempos e resultado). O GitHub não deve receber arquivos de dump.
