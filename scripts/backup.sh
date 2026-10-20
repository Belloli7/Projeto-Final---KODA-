#!/usr/bin/env bash
# Backup em formato customizado PostgreSQL. Execute na raiz do repositorio.
set -euo pipefail
: "$DB_HOST" "$DB_PORT" "$DB_USER" "$DB_NAME"
mkdir -p backups
destino="backups/koda_$(date +%Y%m%d_%H%M%S).dump"
pg_dump -h "$DB_HOST" -p "$DB_PORT" -U "$DB_USER" -d "$DB_NAME"   --format=custom --no-owner --no-acl --file="$destino"
echo "Backup criado em: $destino"
