Hello EAR: a WAR and an EJB module in one EAR

You need: a JDK (17 or newer), Maven, WildFly (or JBoss EAP 8).

  mvn package
  copy hello-ear/target/hello.ear to standalone/deployments of WildFly
  start WildFly with bin/standalone.sh or bin\standalone.bat

Open http://localhost:8080/hello/ and http://localhost:8080/hello/greet
You see: Hello Ada, from the EJB module
