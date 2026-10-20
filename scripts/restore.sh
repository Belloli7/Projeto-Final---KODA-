#!/usr/bin/env bash
# ATENCAO: pg_restore --clean pode remover objetos existentes.
set -euo pipefail
: "$DB_HOST" "$DB_PORT" "$DB_USER" "$DB_NAME" "$CONFIRMAR_RESTAURACAO"
if [ "$CONFIRMAR_RESTAURACAO" != "SIM" ]; then
    echo "Restauracao bloqueada. Defina CONFIRMAR_RESTAURACAO=SIM." >&2
    exit 1
fi
if [ "$#" -ne 1 ] || [ ! -f "$1" ]; then
    echo "Uso: bash scripts/restore.sh backups/arquivo.dump" >&2
    exit 1
fi
pg_restore -h "$DB_HOST" -p "$DB_PORT" -U "$DB_USER" -d "$DB_NAME"   --clean --if-exists --no-owner --no-acl --exit-on-error "$1"
echo "Restauracao concluida. Revise permissoes e valide os dados."
