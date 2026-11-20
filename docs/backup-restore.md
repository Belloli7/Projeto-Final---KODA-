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

## Resultado documentado da restauração

O backup lógico do banco `koda` foi realizado pelo DBeaver em formato **Custom** (`pg_dump`) e restaurado em um banco de teste separado, `koda_restauracao` (`pg_restore`). Esse resultado se refere ao procedimento local documentado, não à execução dos scripts alternativos de terminal.

A conferência do banco restaurado registrou **6 jogos, 2 pedidos, 2 pagamentos, 3 VIEWs, 2 TRIGGERs e 2 Stored Procedures**, conforme as evidências locais.

**Complemento documental, se recuperável:** anexar ou arquivar o log integral do `pg_restore` para permitir a conferência de eventuais avisos. As capturas BD08, BD09 e BD10 já estão versionadas e registram os dados, os objetos restaurados e as propriedades do backup. A ausência do log integral não invalida as consultas de conferência realizadas no banco separado, mas impede afirmar que a execução terminou sem avisos. Não enviar o arquivo de backup ao GitHub; o dump de um único banco também não inclui senhas e roles globais do cluster PostgreSQL.

**Atenção:** o procedimento acima ocorreu pela interface do DBeaver. Os scripts de terminal `backup.sh` e `restore.sh` continuam como alternativa documentada; **não há confirmação de execução local desses dois arquivos**.

## Evidências disponíveis

- [BD08 — dados encontrados no banco restaurado](evidencias/BDII/BD08-restauracao-koda.png): seis jogos, dois pedidos e dois pagamentos.
- [BD09 — objetos encontrados no banco restaurado](evidencias/BDII/BD09-objetos-restaurados-koda.png): três VIEWs, duas triggers e duas procedures.
- [BD10 — propriedades do arquivo de backup](evidencias/BDII/BD10-arquivo-backup-koda.png): arquivo de 36,0 KB.

As capturas documentam o arquivo e o conteúdo restaurado, mas não substituem o log integral de execução do `pg_restore`, não localizado. O arquivo `.backup` permanece fora do repositório.
