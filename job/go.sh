exec 2>&1; . ./kit.sh; kit_start; kit_web; cd $JOB; t(){ echo; echo "#### $*"; }
G=https://github.com/wildfly/wildfly/releases/download
( curl -sSLf $G/42.0.1.Final/wildfly-42.0.1.Final.tar.gz | tar xz -C /tmp ) & W1=$!
( curl -sSLf $G/26.1.3.Final/wildfly-26.1.3.Final.tar.gz | tar xz -C /tmp ) & W2=$!
docker run -d --name shop-db -e POSTGRES_USER=shop -e POSTGRES_PASSWORD=shop-test -e POSTGRES_DB=shop -p 5432:5432 postgres:18 > /dev/null 2>&1 & W3=$!
mkdir -p /tmp/demo; cp -r hello orders wrong /tmp/demo/; cd /tmp/demo
for p in hello orders wrong; do (cd $p; mvn -q -B -ntp package 2>&1 | tail -15); done
mkdir old new; cp -r hello/* old/; cp -r hello/* new/; sed -i 's/jakarta\.servlet/javax.servlet/' old/src/main/java/com/example/*.java; sed -i 's/jakarta\.servlet<\/groupId/javax.servlet<\/groupId/; s/jakarta\.servlet-api/javax.servlet-api/; s/6\.0\.0/4.0.1/; s/finalName>hello/finalName>old/' old/pom.xml; (cd old; mvn -q -B -ntp clean package | tail)
sed -i 's/release>17/release>25/; s/finalName>hello/finalName>new/' new/pom.xml; (cd new; mvn -q -B -ntp clean package | tail)
wait $W1 $W2 $W3; ls */target/*.war orders/target/dependency
WF=/tmp/wildfly-42.0.1.Final; DEP=$WF/standalone/deployments; L=$WF/standalone/log/server.log; H=http://localhost:8080
start(){ export JBOSS_HOME=$WF; $WF/bin/standalone.sh -b 127.0.0.1 > /tmp/wf.log 2>&1 & for i in $(seq 90); do sleep 1; grep -qE "WFLYSRV002[56]" /tmp/wf.log && break; done; }
cli(){ $WF/bin/jboss-cli.sh --connect "$@" 2>&1 | grep -v "^Picked" | cut -c1-900; }
now(){ N=$(($(wc -l < $L)+1)); }; logs(){ tail -n +$N $L | sed 's/^[0-9-]* //' | grep -vE '^\s+at |\.\.\. [0-9]+ more' | cut -c1-420; }
mark(){ for i in $(seq 20); do [ -f $DEP/$1.deployed ] || [ -f $DEP/$1.failed ] && break; sleep 1; done; (cd $DEP; ls $1*); }
get(){ echo "$1 -> $(curl -s -m 40 -w ' [%{http_code}]' "$1" | tr '\n' ' ' | sed 's/<[^>]*>//g' | cut -c1-500)"; }
start; java -version 2>&1 | head -1; grep -E "WFLYSRV0025" /tmp/wf.log
{ t "deploy by copy"; now; cp hello/target/hello.war $DEP/; mark hello.war; logs; get $H/hello/greet; get $H/hello/; get $H/greet; get $H/standalone/deployments/hello.war; get http://localhost:9990/standalone/deployments/hello.war; get http://localhost:9990/hello/greet
web 5573-browser $H/hello/greet none 760 260; web 5573-browser-404 $H/greet none 760 260
t "touch .deployed by hand for a WAR that is not running"; rm $DEP/hello.war; sleep 7; (cd $DEP; ls); touch $DEP/hello.war.deployed; cp hello/target/hello.war $DEP/; now; sleep 12; (cd $DEP; ls); logs; get $H/hello/greet
t "clean"; rm -f $DEP/hello*; sleep 6; (cd $DEP; ls)
t "auto-deploy-zipped off"; cli --command="/subsystem=deployment-scanner/scanner=default:write-attribute(name=auto-deploy-zipped,value=false)"; now; cp hello/target/hello.war $DEP/; sleep 12; (cd $DEP; ls); logs; get $H/hello/greet; echo "-- dodeploy"; touch $DEP/hello.war.dodeploy; mark hello.war; get $H/hello/greet; cli --command="/subsystem=deployment-scanner/scanner=default:write-attribute(name=auto-deploy-zipped,value=true)"
t "folder WAR without and with .dodeploy"; mkdir $DEP/folder.war; (cd $DEP/folder.war; jar xf /tmp/demo/hello/target/hello.war); sleep 12; (cd $DEP; ls -d folder*); cat $DEP/folder.war.* 2>/dev/null; touch $DEP/folder.war.dodeploy; mark folder.war | grep folder.war.; get $H/folder/greet; rm -rf $DEP/folder.war*; sleep 6
t "cli"; rm -f $DEP/hello*; sleep 7; cli --command="deploy hello/target/hello.war"; cli --command="deploy hello/target/hello.war"; cli --command="deploy hello/target/hello.war --force"; cli --command="deployment list"; get $H/hello/greet; (cd $DEP; ls); t "same name copied too"; now; cp hello/target/hello.war $DEP/; sleep 8; (cd $DEP; ls); logs | head -8; rm -f $DEP/hello*; sleep 6; cli --command="undeploy hello.war"; cli --command="deployment list"
t "context root"; mkdir -p ctx/src/main/webapp/WEB-INF; cp -r hello/* ctx/; printf '<jboss-web>\n  <context-root>/shop</context-root>\n</jboss-web>\n' > ctx/src/main/webapp/WEB-INF/jboss-web.xml; (cd ctx; mvn -q -B -ntp clean package); now; cp ctx/target/hello.war $DEP/; mark hello.war; logs | grep -i context; get $H/shop/greet; get $H/hello/greet; rm $DEP/hello.war; sleep 7
t "javax WAR on 42"; now; cp old/target/old.war $DEP/; mark old.war; logs; get $H/old/greet; cat $DEP/old.war.failed 2>/dev/null | cut -c1-900; rm -f $DEP/old*; sleep 6
t "javax WAR with web.xml on 42"; mkdir -p old/src/main/webapp/WEB-INF; cat > old/src/main/webapp/WEB-INF/web.xml <<'X'
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="http://java.sun.com/xml/ns/javaee" version="2.5">
  <servlet>
    <servlet-name>hello</servlet-name>
    <servlet-class>com.example.HelloServlet</servlet-class>
  </servlet>
  <servlet-mapping>
    <servlet-name>hello</servlet-name>
    <url-pattern>/greet</url-pattern>
  </servlet-mapping>
</web-app>
X
(cd old; mvn -q -B -ntp clean package); now; cp old/target/old.war $DEP/; mark old.war; logs | head -12; get $H/old/greet; cat $DEP/old.war.failed 2>/dev/null | cut -c1-900; rm -f $DEP/old*; sleep 6
} > $O/5573.txt 2>&1
grep -n "####\|->" $O/5573.txt | cut -c1-200
# ---------- datasource
cd /tmp/demo/orders; docker exec -i shop-db psql -q -U shop -d shop < orders.sql
DS=/subsystem=datasources/data-source; T(){ cli --command="$DS=$1:test-connection-in-pool"; }
addds(){ cli --command="data-source add --name=$1 --jndi-name=java:jboss/datasources/$1 --driver-name=${5:-postgresql} --connection-url=jdbc:postgresql://$2 --user-name=$3 --password=$4 $6"; }
cause(){ echo "-- log"; logs | grep -E "WARN|ERROR|Caused by|Exception" | head -${1:-8}; }
{ t "setup"; cli --file=datasource.cli; cli --command="/subsystem=datasources:read-children-names(child-type=data-source)"; cli --command="/subsystem=datasources:installed-drivers-list" | head -40; t "good"; T OrdersDS
t "program"; now; cp target/orders.war $DEP/; mark orders.war; get $H/orders/dbtest; get "$H/orders/count?ds=OrdersDS"; web 5838-browser $H/orders/dbtest none 760 260
t "wrong password"; addds WrongPasswordDS localhost:5432/shop shop wrong; now; T WrongPasswordDS; cause
t "port"; addds WrongPortDS localhost:5433/shop shop shop-test; now; T WrongPortDS; cause
t "host"; addds WrongHostDS db.example.invalid:5432/shop shop shop-test; now; T WrongHostDS; cause
t "database"; addds WrongNameDS localhost:5432/shopp shop shop-test; now; T WrongNameDS; cause
t "driver name"; now; addds WrongDriverDS localhost:5432/shop shop shop-test postgres; cause; T WrongDriverDS
t "driver class as datasource class"; cli --command="/subsystem=datasources/jdbc-driver=pg2:add(driver-name=pg2, driver-module-name=org.postgresql, driver-datasource-class-name=org.postgresql.Driver)"; now; addds ClassDS localhost:5432/shop shop shop-test pg2; T ClassDS; cause
t "jndi name in the test"; cli --command="$DS=java\\:jboss\\/datasources\\/OrdersDS:test-connection-in-pool"; T ordersDS
t "reports: test green, table not allowed"; addds ReportsDS localhost:5432/shop reports reports-test; T ReportsDS; now; get "$H/orders/count?ds=ReportsDS"
t "wrong jndi names"; get "$H/orders/count?ds=OrderDS"; now; cp ../wrong/target/wrong.war $DEP/; mark wrong.war; cat $DEP/wrong.war.failed | cut -c1-1200; cause; rm -f $DEP/wrong*
t "password changed in the database"; T OrdersDS; docker exec shop-db psql -q -U shop -d shop -c "alter user shop password 'new-test'"; echo "-- test after the change"; T OrdersDS; get $H/orders/dbtest; cli --command="$DS=OrdersDS:flush-idle-connection-in-pool"; echo "-- after the flush"; now; T OrdersDS; cause; get $H/orders/dbtest
echo "-- new password in the datasource"; cli --command="$DS=OrdersDS:write-attribute(name=password,value=new-test)"; T OrdersDS; cli --command=":reload"; sleep 12; T OrdersDS; get $H/orders/dbtest
t "database restarted"; docker restart shop-db > /dev/null; sleep 5; now; get $H/orders/dbtest; get "$H/orders/count?ds=OrdersDS"; get "$H/orders/count?ds=OrdersDS"; cause
t "pool full"; addds SmallDS localhost:5432/shop shop new-test postgresql "--max-pool-size=1 --blocking-timeout-wait-millis=2000"; sed -i 's/OrderDS/OrdersDS/' ../wrong/src/main/java/com/example/orders/DbTestServlet.java; (cd ../wrong; mvn -q -B -ntp clean package); cp ../wrong/target/wrong.war $DEP/; mark wrong.war; curl -s $H/wrong/hold > /tmp/hold & sleep 3; now; get "$H/orders/count?ds=SmallDS"; T SmallDS; cause
cli --command="$DS=SmallDS:write-attribute(name=statistics-enabled,value=true)"; cli --command="$DS=SmallDS/statistics=pool:read-resource(include-runtime=true)" | grep -E "ActiveCount|InUse|Available|MaxUsed|outcome|WFLY"
t "old ds file"; cat > $DEP/orders-old-ds.xml <<'X'
<?xml version="1.0" encoding="UTF-8"?>
<datasources>
  <local-tx-datasource>
    <jndi-name>OldDS</jndi-name>
    <connection-url>jdbc:postgresql://localhost:5432/shop</connection-url>
    <driver-class>org.postgresql.Driver</driver-class>
    <user-name>shop</user-name>
    <password>new-test</password>
  </local-tx-datasource>
</datasources>
X
now; mark orders-old-ds.xml; cat $DEP/orders-old-ds.xml.failed | cut -c1-700; rm -f $DEP/orders-old*
} > $O/5838.txt 2>&1; cat $O/5838.txt | head -400
docker exec shop-db psql -q -U shop -d shop -c "alter user shop password 'shop-test'"; cli --command="$DS=OrdersDS:write-attribute(name=password,value=shop-test)" > /dev/null; cli --command=":reload" > /dev/null; sleep 8
# ---------- pictures
cp ../hello/target/hello.war $DEP/; mark hello.war > /dev/null; ln -s $WF /tmp/wildfly; sed -i "s#^PS1#export JBOSS_HOME=/tmp/wildfly; PS1#" $K/bashrc; kit_code; cp $K/bashrc /tmp/b 2>/dev/null; sed -i "s#^PS1#export JBOSS_HOME=/tmp/wildfly; PS1#" $K/bashrc
ide 5573-markers /tmp/demo/hello src/main/java/com/example/HelloServlet.java:14 "ls /tmp/wildfly/standalone/deployments; curl localhost:8080/hello/greet" 900 600 40
ide 5838-test /tmp/demo/orders src/main/java/com/example/orders/DbTestServlet.java:18 '/tmp/wildfly/bin/jboss-cli.sh --connect --command="/subsystem=datasources/data-source=OrdersDS:test-connection-in-pool"' 1000 640 40
# ---------- WildFly 26 on Java 17
pkill -f jboss-modules; sleep 4; WF=/tmp/wildfly-26.1.3.Final; DEP=$WF/standalone/deployments; L=$WF/standalone/log/server.log; export JAVA_HOME=$JAVA_HOME_17_X64
{ start; grep WFLYSRV0025 /tmp/wf.log; $JAVA_HOME/bin/java -version 2>&1 | head -1; cd /tmp/demo
t "jakarta WAR on 26"; now; cp hello/target/hello.war $DEP/; mark hello.war; logs | head -20; get $H/hello/greet; cat $DEP/hello.war.failed 2>/dev/null | cut -c1-900
t "javax WAR on 26"; cp old/target/old.war $DEP/; mark old.war; get $H/old/greet
t "WAR for Java 25 on Java 17"; now; cp new/target/new.war $DEP/; mark new.war; logs | head; get $H/new/greet; cat $DEP/new.war.failed 2>/dev/null | cut -c1-900; } > $O/5573-26.txt 2>&1; cat $O/5573.txt $O/5573-26.txt | head -500
exit 0
