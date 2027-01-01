R=$PWD; unset JAVA_TOOL_OPTIONS
java -version 2>&1 | head -1
one() { # kind dir classpath
 cd $R/$1/$2; C=$(cat run.txt); javac -nowarn -cp "$3" -d o *.java > c.txt 2>&1; E=$?
 if [ $E != 0 ]; then echo "@@@ $2 COMPILE $E"; grep -v '^Note' c.txt; else
 echo "@@@ $2 $1"; timeout 8 java -Djava.awt.headless=true -cp "o:.:$3" $C > r.txt 2>&1 < /dev/null; E=$?; head -c 2500 r.txt; echo; echo "@@end $E"; fi; }
cd $R; for d in $(ls run); do cd $R; printf 'Hello from the file\nsecond line\n' > run/$d/example.txt; cp run/$d/example.txt run/$d/example.bin; echo 'greeting=Hello, world!' > run/$d/MessagesBundle.properties; echo 'greeting=Bonjour' > run/$d/MessagesBundle_fr_FR.properties; one run $d ""; done
cd $R; for d in $(ls ce); do cd $R/ce/$d; echo "@@@ $d CE"; javac Main.java 2>&1; echo "@@end 0"; done
cd $R; mvn -q dependency:copy -Dartifact=com.mysql:mysql-connector-j:9.5.0 -DoutputDirectory=$R/lib > mvn.txt 2>&1 || tail -3 mvn.txt; J=$(ls $R/lib/*.jar); echo "driver $J"
docker run -d --name testdb -p 3306:3306 -e MYSQL_ROOT_PASSWORD=password -e MYSQL_DATABASE=testdb -v "$PWD/init.sql:/docker-entrypoint-initdb.d/init.sql" mysql:8.4 > /dev/null 2>&1
for i in $(seq 60); do sleep 2; docker exec testdb mysql -h127.0.0.1 -uroot -ppassword testdb -e 'call getUserName(1,@a); select @a' 2>/dev/null && break; done; echo "ready after $((i*2)) s"
cd $R; for d in $(ls db); do cd $R; docker exec -i testdb mysql -uroot -ppassword -e 'drop database testdb; create database testdb' 2>/dev/null; docker exec -i testdb mysql -uroot -ppassword testdb < $R/init.sql 2>/dev/null; printf 'db.url=jdbc:mysql://localhost:3306/testdb\ndb.user=root\ndb.password=password\n' > $R/db/$d/db.properties; one db $d "$J"; done
cd $R/extra; javac -d o *.java
echo "== child"; java -cp o Child; echo "== end"
echo "== nogc"; java -XX:+DisableExplicitGC -cp o GcDemo; echo "== end"
java -cp o DeadlockExample > /dev/null & P=$!; sleep 3; jcmd $P Thread.print > dump.txt; kill $P
echo "== deadlock"; sed -n '/Found one Java-level deadlock/,/Java stack information/p' dump.txt | sed '$d'; tail -5 dump.txt | grep Found; echo "== end"
sudo apt-get update > /dev/null 2>&1; sudo apt-get install -y xvfb > apt.txt 2>&1 || tail -2 apt.txt
echo "== layout"; xvfb-run -a java -cp o LayoutDemo; echo "== end"
