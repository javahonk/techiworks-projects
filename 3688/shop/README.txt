Java servlet Hello World for Tomcat 11
https://techiworks.com/java-servlet-hello-world/

You need: Java 25 (JDK), Maven, and Tomcat 11 (tomcat.apache.org).
Or an IDE such as Eclipse or IntelliJ IDEA, connected with Tomcat 11.

1. In this folder:   mvn package
   This makes target/shop.war
2. Copy shop.war into the folder webapps of Tomcat.
3. Start Tomcat: bin/startup.bat (Windows) or bin/startup.sh

Open:
http://localhost:8080/shop/hello           Hello from the servlet
http://localhost:8080/shop/greet?name=Ada  a page with "Hello Ada" and a form

With an older Java, change maven.compiler.release in pom.xml (17 or newer).
