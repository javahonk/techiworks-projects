# SOAP web service with Apache CXF

A JAX-WS service made from an interface and a class, started by Spring Boot with Apache CXF. It answers with a rate or with a SOAP fault, and publishes its WSDL.

The page with every step explained: [JAX-WS Web Service on Java 25: CXF, Spring Boot 4, WSDL and a Test Call](https://techiworks.com/jax-ws-web-service-eclipse/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |
| `cxf-spring-boot-starter-jaxws` | 4.2.5 |

## How to start it

You need: Java 25 (JDK), and Maven or an IDE such as Eclipse or IntelliJ IDEA.

Start in this folder:

```text
mvn spring-boot:run
```

Or run RatesApplication in your IDE.

Open `http://localhost:8080/services/rates?wsdl` to see the contract.

Send a call from this folder:

```text
curl -H "Content-Type: text/xml; charset=UTF-8" -d @call.xml http://localhost:8080/services/rates
```

The answer contains `<rate>1.08</rate>`. The rates are fixed example values.
