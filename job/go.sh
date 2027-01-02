R=$PWD; . ./kit.sh; export NO_COLOR=1 MAVEN_OPTS=-Dstyle.color=never COMPOSE_PROGRESS=plain
r(){ echo "#### $1"; echo "\$ $2"; timeout 100 bash -c "$2" 2>&1; echo "exit $?"; }
kit_start; kit_code
# ---------- kafka images
mkdir -p ~/kafka; cd ~/kafka; cp $R/kaf/old.yaml compose.yaml
r bk-pull "docker pull bitnami/kafka:latest; docker pull bitnami/kafka:3.6"
ide docker-bitnami-kafka-not-found ~/kafka compose.yaml:3 "docker compose up -d" 900 640 30
r bk-legacy "docker pull -q bitnamilegacy/kafka:3.6; docker pull -q bitnamilegacy/kafka:4.0.0; docker pull -q apache/kafka:4.4.0"
docker image inspect bitnamilegacy/kafka:4.0.0 --format '{{.Created}} {{.Config.User}}'; docker run --rm --entrypoint id apache/kafka:4.4.0
sed -i 's#bitnami/kafka:3.6#bitnamilegacy/kafka:4.0.0#' compose.yaml
B="docker compose exec -T kafka"; export B
r bk-old-up "docker compose up -d; sleep 12; $B kafka-topics.sh --bootstrap-server localhost:9092 --create --topic orders; printf 'shoes\nlamp\n' | $B kafka-console-producer.sh --bootstrap-server localhost:9092 --topic orders; $B kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning --timeout-ms 8000 2>/dev/null; $B ls -ln /bitnami/kafka /bitnami/kafka/data; $B cat /bitnami/kafka/data/meta.properties; docker compose down"
# same file, other image: old names
cp compose.yaml /tmp/oldok.yaml; sed -i 's#bitnamilegacy/kafka:4.0.0#apache/kafka:4.4.0#' compose.yaml
r pr-cfg "docker compose up -d; sleep 9; docker compose ps -a --format '{{.Name}} {{.State}} {{.ExitCode}}'; docker compose logs --no-log-prefix 2>&1 | tail -12 | cut -c1-260; docker compose down"
v(){ # v name env...   start apache/kafka with these settings only
 n=$1; shift; echo "#### $n"; echo "$@"; a=(); for e in "$@"; do a+=(-e "$e"); done; docker rm -f k1 >/dev/null 2>&1; docker run -d --name k1 "${a[@]}" apache/kafka:4.4.0 >/dev/null; sleep 9; docker inspect k1 --format '{{.State.Status}} {{.State.ExitCode}}'; docker logs k1 2>&1 | grep -E 'Exception|require|must|unbound|Started|started' | tail -3 | cut -c1-330; docker rm -f k1 >/dev/null; }
v pr-none; v pr-unrelated KAFKA_AUTO_CREATE_TOPICS_ENABLE=false
v pr-zk KAFKA_BROKER_ID=1 KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181 KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092
v pr-s1 KAFKA_PROCESS_ROLES=broker,controller
v pr-s2 KAFKA_PROCESS_ROLES=broker,controller KAFKA_NODE_ID=1
v pr-s3 KAFKA_PROCESS_ROLES=broker,controller KAFKA_NODE_ID=1 KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER
v pr-s4 KAFKA_PROCESS_ROLES=broker,controller KAFKA_NODE_ID=1 KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093
v pr-s5 KAFKA_PROCESS_ROLES=broker,controller KAFKA_NODE_ID=1 KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093 KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093
v pr-s6 KAFKA_PROCESS_ROLES=broker,controller KAFKA_NODE_ID=1 KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093 KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093 KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT
r pr-shipped "docker run --rm --entrypoint cat apache/kafka:4.4.0 /etc/kafka/docker/server.properties | grep -vE '^#|^$'"
mkdir -p ~/roles; cp compose.yaml ~/roles/compose.yaml; cd ~/roles; sed -i '/volumes:/,$d' compose.yaml
ide kafka-missing-process-roles ~/roles compose.yaml:3 "docker compose up -d; sleep 9; docker compose logs --no-log-prefix | grep -o 'Missing.*'" 900 620 40; docker compose down >/dev/null 2>&1
# the new file, empty volume
mkdir -p ~/fresh; cd ~/fresh; cp $R/kaf/new.yaml compose.yaml; X=/opt/kafka/bin
r nk-up "docker compose up -d; sleep 9; docker compose ps --format '{{.Name}} {{.State}}'; docker compose logs 2>&1 | grep -iE 'error|exception|started' | tail -3; printf 'bag\n' | $B $X/kafka-console-producer.sh --bootstrap-server localhost:9092 --topic orders; $B $X/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning --timeout-ms 8000 2>/dev/null; docker compose down; docker compose up -d; sleep 8; $B $X/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning --timeout-ms 8000 2>/dev/null"
ide kafka-apache-image-running ~/fresh compose.yaml:3 "docker compose ps --format '{{.Name}}  {{.Image}}  {{.State}}'" 900 700 20; docker compose down -v >/dev/null 2>&1
# keep the old messages
cd ~/kafka; ID=$(docker run --rm -v kafka_kafka-data:/v alpine grep cluster.id /v/data/meta.properties | cut -d= -f2); echo "id $ID"
r mv-plain "sed 's#NODE_ID: 1#NODE_ID: 0#; s#1@localhost#0@localhost#; s#kafka-data:/var/lib/kafka/data#kafka-data:/var/lib/kafka#' $R/kaf/new.yaml > compose.yaml; docker compose up -d; sleep 9; docker compose logs --no-log-prefix 2>&1 | grep -iE 'exception|denied|cluster.id|valid' | tail -4 | cut -c1-300; docker compose down"
r mv-owner "docker run --rm -v kafka_kafka-data:/v alpine chown -R 1000:1000 /v; docker compose up -d; sleep 9; docker compose logs --no-log-prefix 2>&1 | grep -iE 'exception|denied|cluster.id|valid' | tail -4 | cut -c1-300; $B $X/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning --timeout-ms 8000 2>/dev/null; docker compose down"
r mv-id "sed -i 's#      KAFKA_NODE_ID: 0#      CLUSTER_ID: $ID\n      KAFKA_NODE_ID: 0#' compose.yaml; docker compose up -d; sleep 9; docker compose logs --no-log-prefix 2>&1 | grep -iE 'exception|denied|cluster.id|valid' | tail -4 | cut -c1-300; $B $X/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic orders --from-beginning --timeout-ms 8000 2>/dev/null; cat compose.yaml; docker compose down -v"
# ---------- postgres
docker run -d --name pg -e POSTGRES_PASSWORD=test -p 5432:5432 postgres:19 >/dev/null 2>&1 || docker run -d --name pg -e POSTGRES_PASSWORD=test -p 5432:5432 postgres:18 >/dev/null; for i in $(seq 30); do docker exec pg psql -U postgres -h localhost -c 'select 1' >/dev/null 2>&1 && break; sleep 1; done
p(){ docker exec -i pg psql -U postgres "$@"; }; export -f p; docker exec pg createdb -U postgres shop
cat > /tmp/q1.sql <<'Q'
select version();
create table "Orders" (id int, total int);
insert into "Orders" values (1, 90);
create schema stock;
create table stock.products (name text);
insert into stock.products values ('shoes');
Q
r pg-make "p -d shop < /tmp/q1.sql"
q(){ echo "## $2"; docker exec -i pg psql -U postgres -d $1 -c "$2" 2>&1; }; export -f q
r pg-case "q shop 'select * from Orders'; q shop 'select * from \"Orders\"'; q shop 'select * from orders'"
r pg-schema "q shop 'select * from products'; q shop 'show search_path'; q shop 'select * from stock.products'; q shop 'alter role postgres in database shop set search_path to stock, public'; q shop 'select * from products'; q shop 'alter role postgres in database shop reset search_path'"
r pg-db "q postgres 'select * from stock.products'; q postgres 'select * from products'; q postgres 'select current_database(), current_user, current_schemas(false)'"
F="select table_schema, table_name from information_schema.tables where table_name ilike 'products'"; G="select schemaname, tablename from pg_tables where tablename ilike 'orders'"
r pg-find "q shop \"$F\"; q shop \"$G\"; q shop \"$F or table_name ilike 'orders'\"; q postgres \"$F\"; p -d shop -c '\dt *.*orders*' -c '\dt *.products'"
r pg-user "q shop \"create role app login password 'x'\"; docker exec pg psql -U app -d shop -c \"$F\"; docker exec pg psql -U app -d shop -c 'select * from stock.products'; docker exec pg psql -U app -d shop -c \"select schemaname, tablename from pg_tables where tablename = 'products'\"; q shop 'alter role app set search_path to stock, public'; docker exec pg psql -U app -d shop -c 'select * from products'; q shop 'grant usage on schema stock to app'; q shop 'grant select on stock.products to app'; docker exec pg psql -U app -d shop -c 'select * from products'"
r pg-tx "printf 'begin;\ncreate table coupons(id int);\n\\\\! psql -U postgres -d shop -c \"select * from coupons\"\ncommit;\n\\\\! psql -U postgres -d shop -c \"select * from coupons\"\n' | p -d shop; q shop 'create temp table basket(id int)'; q shop 'select * from basket'"
r pg-rename "q shop 'alter table \"Orders\" rename to orders'; q shop 'select * from Orders'"
q shop 'alter table orders rename to "Orders"' >/dev/null
mkdir -p ~/pgj; cd ~/pgj; curl -sSLO https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.8/postgresql-42.7.8.jar
cat > Stock.java <<'J'
import java.sql.DriverManager;
import java.sql.SQLException;

class Stock {
    static void main(String[] args) throws SQLException {
        try (var db = DriverManager.getConnection(args[0], "postgres", "test");
             var rows = db.createStatement().executeQuery("select name from products")) {
            while (rows.next()) System.out.println(rows.getString(1));
        } catch (SQLException e) {
            System.out.println(e.getSQLState() + " " + e.getMessage());
        }
    }
}
J
r pg-jdbc "java -cp postgresql-42.7.8.jar Stock.java jdbc:postgresql://localhost/shop; java -cp postgresql-42.7.8.jar Stock.java 'jdbc:postgresql://localhost/shop?currentSchema=stock'"
mkdir -p ~/shopsql; printf 'select product, total\nfrom orders\nwhere total > 50;\n' > ~/shopsql/orders.sql; q shop 'alter table "Orders" add product text' >/dev/null; echo 'shop(){ docker exec -i pg psql -U postgres -d shop "$@"; }' >> $K/bashrc
ide postgresql-relation-does-not-exist ~/shopsql orders.sql:2 "shop < orders.sql; shop -c '\dt'" 860 520 20
# ---------- typescript
cp -r $R/tsu ~/tsu; cd ~/tsu; echo '{"type":"module"}' > package.json; npm i -s -D typescript @types/node 2>&1 | tail -2; npx tsc -v; echo '{"compilerOptions":{"module":"nodenext","target":"es2024","strict":true,"noEmit":true},"include":["src/orders.ts"]}' > tsconfig.json
echo "#### tsu"; bash all.sh; rm -f src/x.ts
ide typescript-object-possibly-undefined ~/tsu src/orders.ts:10 "npx tsc" 860 560 40
# ---------- prisma
mkdir -p ~/pris/src ~/pris/prisma; cd ~/pris; docker exec pg createdb -U postgres prisma1; docker exec pg createdb -U postgres prisma2
echo '{"name":"shop","private":true,"type":"module"}' > package.json; cp $R/pr/schema.prisma prisma/; cp $R/pr/prisma.config.ts .; cp $R/pr/bad.ts src/main.ts; echo 'DATABASE_URL="postgresql://postgres:test@localhost:5432/prisma1"' > .env
npm i -s -D prisma tsx typescript @types/node 2>&1 | tail -3; npm i -s @prisma/client dotenv 2>&1 | tail -3; npm ls --depth 0; node -v; export PRISMA_HIDE_UPDATE_MESSAGE=1 CHECKPOINT_DISABLE=1
r pm-migrate "npx prisma migrate dev --name first 2>&1 | tail -12; npx prisma generate 2>&1 | tail -6"
r pm-bad "npx tsx src/main.ts 2>&1 | grep -vE '^\s+at |^$' | head -20"
r pm-empty "sed 's/PrismaClient()/PrismaClient({})/' src/main.ts > src/e.ts; npx tsx src/e.ts 2>&1 | grep -vE '^\s+at |^$' | head -12; sed 's/PrismaClient()/PrismaClient({ datasourceUrl: process.env.DATABASE_URL } as any)/' src/main.ts > src/e.ts; npx tsx src/e.ts 2>&1 | grep -vE '^\s+at |^$' | head -12; rm src/e.ts; npx tsc --noEmit --strict --module nodenext --target es2024 --skipLibCheck --types node src/main.ts | head -5"
ide prisma-client-options-error ~/pris src/main.ts:3 "npx tsx src/main.ts 2>&1 | grep -E 'Error|PrismaClient'" 940 560 40
npm i -s @prisma/adapter-pg 2>&1 | tail -2; cp $R/pr/a.ts src/main.ts
r pm-good "npx tsx src/main.ts; npx tsx src/main.ts | tail -3; npm ls --depth 0 | grep prisma"
r pm-noenv "sed '/dotenv/d' src/main.ts > src/e.ts; npx tsx src/e.ts 2>&1 | grep -vE '^\s+at |^$' | head -14; rm src/e.ts; npx tsx --env-file=.env src/main.ts | tail -2"
r pm-url "cp prisma/schema.prisma /tmp/s; sed -i 's/provider = \"postgresql\"/provider = \"postgresql\"\n  url      = env(\"DATABASE_URL\")/' prisma/schema.prisma; npx prisma validate 2>&1 | head -14; cp /tmp/s prisma/schema.prisma"
r pm-js "sed 's/prisma-client\"/prisma-client-js\"/; /output/d' prisma/schema.prisma > /tmp/js.prisma; npx prisma generate --schema /tmp/js.prisma 2>&1 | tail -5; printf 'import { PrismaClient } from \"@prisma/client\";\nnew PrismaClient();\n' > src/j.ts; npx tsx src/j.ts 2>&1 | grep -vE '^\s+at |^$' | head -6; rm src/j.ts"
mkdir -p src/two; sed 's#src/generated/prisma#src/generated/reports#; s/model Product/model Report/' prisma/schema.prisma > prisma/reports.prisma; sed "s#prisma/schema.prisma#prisma/reports.prisma#; s#prisma/migrations#prisma/migrations-reports#; s#DATABASE_URL#REPORTS_URL#" prisma.config.ts > reports.config.ts; echo 'REPORTS_URL="postgresql://postgres:test@localhost:5432/prisma2"' >> .env
cat > src/both.ts <<'J'
import 'dotenv/config';
import { PrismaPg } from '@prisma/adapter-pg';
import { PrismaClient as Shop } from './generated/prisma/client.js';
import { PrismaClient as Reports } from './generated/reports/client.js';

const shop = new Shop({ adapter: new PrismaPg({ connectionString: process.env.DATABASE_URL }) });
const reports = new Reports({ adapter: new PrismaPg({ connectionString: process.env.REPORTS_URL }) });

await reports.report.create({ data: { name: 'January', price: 1 } });
console.log(await shop.product.count(), await reports.report.findMany());
await shop.$disconnect(); await reports.$disconnect();
J
r pm-two "npx prisma migrate dev --name first --config reports.config.ts 2>&1 | tail -4; npx prisma generate --config reports.config.ts 2>&1 | tail -3; npx tsx src/both.ts"
ide prisma-client-adapter-works ~/pris src/main.ts:6 "npx tsx src/main.ts" 940 620 40
# ---------- spring security test
mkdir -p ~/ordersec; cd ~/ordersec; pom . orders webmvc security org.springframework.security:spring-security-test webmvc-test; sed -i -E ':a;N;$!ba; s#(<artifactId>(spring-security-test|spring-boot-starter-webmvc-test)</artifactId>)#\1\n      <scope>test</scope>#g' pom.xml; cat pom.xml | sed -n 17,45p
J=src/main/java/com/example/orders; T=src/test/java/com/example/orders; mkdir -p $T; cp $R/sec/Orders.java $R/sec/SecurityConfig.java $J/; cp $R/sec/OrdersTest.java $T/; cp pom.xml /tmp/p1.xml
m(){ mvn -B -ntp test > /tmp/m.log 2>&1; grep -E 'Tests run|expected|ERROR.*(Status|COMP|java)|TokenFilter runs' /tmp/m.log | cut -c1-200 | awk '!a[$0]++' | head -14; }; export -f m
r sc-old "m"
ide spring-boot-4-withmockuser-401 ~/ordersec src/test/java/com/example/orders/OrdersTest.java:23 "mvn -q test 2>&1 | grep -E 'Status expected|Tests run' | tail -4" 940 700 90
sed 's#<groupId>org.springframework.security</groupId>#<groupId>org.springframework.boot</groupId>#; s#<artifactId>spring-security-test</artifactId>#<artifactId>spring-boot-starter-security-test</artifactId>#' /tmp/p1.xml > pom.xml
r sc-new "m; mvn -B -ntp dependency:tree -Dincludes='*:*security*test*' | grep security"
ide spring-boot-4-security-test-green ~/ordersec pom.xml:36 "mvn test 2>&1 | grep -E 'Tests run|BUILD' | tail -2" 940 600 90
r sc-noimport "sed -i '/@Import/d; /import.*Import;/d' $T/OrdersTest.java; m"; cp $R/sec/OrdersTest.java $T/
cp pom.xml /tmp/p2.xml; mkdir -p ~/tokensec; cd ~/tokensec; mkdir -p $J $T; cp ~/ordersec/$J/OrdersApplication.java $R/sec/Orders.java $R/sec/TokenFilter.java $J/; cp $R/sec/TokenConfig.java $J/SecurityConfig.java; cp $R/sec/TokenTest.java $T/; cp /tmp/p2.xml pom.xml
r sc-filter-new "m"; cp /tmp/p1.xml pom.xml; r sc-filter-old "m"; cp /tmp/p2.xml pom.xml
cat > $J/FilterOnce.java <<'X'
package com.example.orders;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class FilterOnce {
    @Bean
    FilterRegistrationBean<TokenFilter> onlyInTheChain(TokenFilter token) {
        var registration = new FilterRegistrationBean<>(token);
        registration.setEnabled(false);
        return registration;
    }
}
X
sed -i 's/TokenFilter.class}/TokenFilter.class, FilterOnce.class}/' $T/TokenTest.java; r sc-filter-off "m"; cp /tmp/p1.xml pom.xml; r sc-filter-off-old "m"
say end; exit 0
