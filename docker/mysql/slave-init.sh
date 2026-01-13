#!/bin/bash

echo "Esperando a que MySQL local esté disponible..."
while ! mysqladmin ping -h localhost -u root -p"$MYSQL_ROOT_PASSWORD" --silent 2>/dev/null; do
  echo "MySQL local no disponible, esperando 5s..."
  sleep 5
done

echo "Esperando a que el Master esté disponible..."
while ! mysqladmin ping -h mysql-master -u root -proot123 --silent 2>/dev/null; do
  echo "Master no disponible, esperando 5s..."
  sleep 5
done

echo "Configurando replicación..."
mysql -u root -p"$MYSQL_ROOT_PASSWORD" <<EOF
STOP REPLICA;
RESET REPLICA ALL;
CHANGE REPLICATION SOURCE TO
  SOURCE_HOST='mysql-master',
  SOURCE_USER='repl_user',
  SOURCE_PASSWORD='repl_password123',
  SOURCE_AUTO_POSITION=1,
  GET_SOURCE_PUBLIC_KEY=1;
START REPLICA;
EOF

echo "Replicación configurada."
