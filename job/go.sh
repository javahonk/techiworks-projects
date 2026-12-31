JOB=$PWD; . ./kit.sh; kit_start; kit_code; D0=/tmp/demo; mkdir -p $D0

one(){ K1=$1; F=$D0/kafka-topic-metadata; cp -r $JOB/kafka-topic-metadata $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 9; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1

echo "#### diff"; diff before/src/main/java/com/example/shop/ShopApplication.java after/src/main/java/com/example/shop/ShopApplication.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/ShopApplication.java:18; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-kafka-topic-metadata-run

one(){ K1=$1; F=$D0/kafka-record-too-large; cp -r $JOB/kafka-record-too-large $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 9; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1
echo "#### middle"; timeout 60 java -jar before/target/shop.jar --spring.kafka.producer.properties.max.request.size=5000000 2>&1
echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/resources/application.properties:9; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-kafka-record-too-large-run

one(){ K1=$1; F=$D0/kafka-trusted-packages; cp -r $JOB/kafka-trusted-packages $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 9; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1

echo "#### diff"; diff before/src/main/resources/application.properties after/src/main/resources/application.properties
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 900 760 after/src/main/resources/application.properties:11; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-kafka-trusted-packages-run

one(){ K1=$1; F=$D0/kafka-commit-failed; cp -r $JOB/kafka-commit-failed $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 9; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1

echo "#### diff"; diff before/src/main/java/com/example/shop/ShopApplication.java after/src/main/java/com/example/shop/ShopApplication.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-5} ide_open $F 860 760 after/src/main/java/com/example/shop/ShopApplication.java:18; UP=5 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-kafka-commit-failed-run

one(){ K1=$1; F=$D0/kafka-rebalancing; cp -r $JOB/kafka-rebalancing $D0/; cd $F
{ echo "#### setup"; docker compose up -d >/dev/null 2>&1; sleep 9; docker compose ps --format "{{.Image}} {{.Status}}"; mvn -B -ntp -q -f before package 2>&1 | grep ERROR | head -8; mvn -B -ntp -q -f after package 2>&1 | grep ERROR | head -8
echo "#### before";  timeout 100 java -jar before/target/shop.jar 2>&1

echo "#### diff"; diff before/src/main/java/com/example/shop/ShopApplication.java after/src/main/java/com/example/shop/ShopApplication.java
echo "#### after";  timeout 100 java -jar after/target/shop.jar 2>&1; } > $O/$K1.txt
UP=${UPN:-6} ide_open $F 860 760 after/src/main/java/com/example/shop/ShopApplication.java:18; UP=6 ide_term; ide_run 'java -jar before/target/shop.jar' 90;  ide_run 'java -jar after/target/shop.jar' 90; snap $K1; ide_close; docker compose down >/dev/null 2>&1; say "$K1"; cd $JOB; }
one n-kafka-rebalancing-run
date > $O/date.txt; say end; exit 0
