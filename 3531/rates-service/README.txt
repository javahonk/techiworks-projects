JAX-WS web service with Apache CXF and Spring Boot
https://techiworks.com/jax-ws-web-service-eclipse/

You need: Java 25 (JDK), and Maven or an IDE such as Eclipse or IntelliJ IDEA.

Start in this folder:   mvn spring-boot:run
Or run RatesApplication in your IDE.

Open http://localhost:8080/services/rates?wsdl to see the contract.

Send a call from this folder:

curl -H "Content-Type: text/xml; charset=UTF-8" -d @call.xml http://localhost:8080/services/rates

The answer contains <rate>1.08</rate>. The rates are fixed example values.
