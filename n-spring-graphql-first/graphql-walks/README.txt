Spring Boot GraphQL example: a small list of city walks
https://techiworks.com/spring-boot-graphql-query-mutation-graphiql/

You need: Java 25 (JDK), and Maven or an IDE such as IntelliJ IDEA or Eclipse.
You need no database.

Start in this folder:   mvn spring-boot:run
Or open the folder in your IDE and run WalksApplication.

Then open http://localhost:8080/graphiql and start this query:

{ walks { id title minutes } }

You see two walks, Old Harbour and Street Art.
GraphiQL is switched on in application.properties. Switch it off in production.
