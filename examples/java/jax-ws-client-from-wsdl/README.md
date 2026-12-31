# Java client made from a WSDL

The Metro Maven plugin makes the Java classes from a WSDL file, and a small client calls the service with time limits and handles its fault.

The page with every step explained: [Java Client from a WSDL: Metro or CXF Plugin in Place of wsimport](https://techiworks.com/create-jax-wx-web-service-client/)

The client needs a running service: start [jax-ws-service-with-cxf](../../spring-boot/jax-ws-service-with-cxf/) first. The start part below calls it rates-service.

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| `jaxws-rt` | 4.0.5 |

## How to start it

You need: Java 25 (JDK) and Maven.
You also need the service. It is the project rates-service from
<https://techiworks.com/jax-ws-web-service-eclipse/> - start it first.

Start in this folder:

```text
mvn compile exec:java
```

Maven makes the classes from src/main/resources/wsdl/rates.wsdl into
target/generated-sources, compiles them and starts RateClient. You see:

```text
USD: 1.08
Service says: No rate for this currency
```

Another address: set the environment variable RATES_URL.
