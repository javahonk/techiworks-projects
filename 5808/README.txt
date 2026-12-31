People: Spring MVC sends JSON, AngularJS shows it

What you need
- a JDK, version 25 or newer
- Maven 3.9 or newer
- internet at the first start: Maven loads Spring Boot, the page loads AngularJS

Start it, in this folder
  mvn spring-boot:run

See it
  http://localhost:8080/api/people    the JSON of both people
  http://localhost:8080/api/people/9  status 404
  http://localhost:8080/              the page with Anna and Ben

Stop the server with Ctrl+C. Then click "Load again" in the open page:
now the page must say that the list could not be loaded.

Is port 8080 in use? Start it on another one:
  mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
