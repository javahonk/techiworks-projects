Java client made from a WSDL, with the Metro Maven plugin
https://techiworks.com/create-jax-wx-web-service-client/

You need: Java 25 (JDK) and Maven.
You also need the service. It is the project rates-service from
https://techiworks.com/jax-ws-web-service-eclipse/ - start it first.

Start in this folder:   mvn compile exec:java

Maven makes the classes from src/main/resources/wsdl/rates.wsdl into
target/generated-sources, compiles them and starts RateClient. You see:

USD: 1.08
Service says: No rate for this currency

Another address: set the environment variable RATES_URL.
