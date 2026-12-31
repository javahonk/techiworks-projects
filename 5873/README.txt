Spring Boot Hello World

What you need
- a JDK, version 25 or newer
- Maven 3.9 or newer
- internet at the first start

Start it, in this folder
  mvn spring-boot:run

See it
  http://localhost:8080/hello
  http://localhost:8080/hello?name=Ann

Run the test
  mvn test

Build one file and start it without Maven
  mvn package
  java -jar target/hello-1.0.jar

Is port 8080 in use?
  java -jar target/hello-1.0.jar --server.port=8081
