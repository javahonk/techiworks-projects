JOB=$PWD; . ./kit.sh; kit_start; kit_code; D0=/tmp/demo; mkdir -p $D0

one(){ K1=$1; F=$D0/redis-unable-to-connect; cp -r $JOB/redis-unable-to-connect $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 6; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/resources/application.properties:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-redis-unable-to-connect-run

one(){ K1=$1; F=$D0/response-committed; cp -r $JOB/response-committed $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/java/com/example/shop/TokenFilter.java after/src/main/java/com/example/shop/TokenFilter.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/TokenFilter.java:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-response-committed-run

one(){ K1=$1; F=$D0/no-web-server-factory; cp -r $JOB/no-web-server-factory $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/java/com/example/shop/ShopApplication.java after/src/main/java/com/example/shop/ShopApplication.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/ShopApplication.java:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-no-web-server-factory-run

one(){ K1=$1; F=$D0/no-such-method; cp -r $JOB/no-such-method $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/pom.xml after/pom.xml
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/pom.xml:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-no-such-method-run

one(){ K1=$1; F=$D0/circuit-breaker-open; cp -r $JOB/circuit-breaker-open $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/resources/application.properties:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-circuit-breaker-open-run

one(){ K1=$1; F=$D0/bad-sql-grammar; cp -r $JOB/bad-sql-grammar $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/java/com/example/shop/ShopApplication.java after/src/main/java/com/example/shop/ShopApplication.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/ShopApplication.java:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-bad-sql-grammar-run

one(){ K1=$1; F=$D0/authentication-object-not-found; cp -r $JOB/authentication-object-not-found $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/java/com/example/shop/SecurityConfig.java after/src/main/java/com/example/shop/SecurityConfig.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/SecurityConfig.java:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-authentication-object-not-found-run

one(){ K1=$1; F=$D0/flyway-nonempty; cp -r $JOB/flyway-nonempty $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/resources/application.properties:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-flyway-nonempty-run

one(){ K1=$1; F=$D0/converter-type; cp -r $JOB/converter-type $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/java/com/example/shop/CityView.java after/src/main/java/com/example/shop/CityView.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/CityView.java:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-converter-type-run

one(){ K1=$1; F=$D0/cache-not-found; cp -r $JOB/cache-not-found $D0/; cd $F
{ echo "#### setup";  mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/resources/application.properties:1; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close;  say "$K1"; cd $JOB; }
one n-cache-not-found-run
date > $O/date.txt; say end; exit 0
