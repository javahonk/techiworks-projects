# First GraphQL query with Spring Boot

A schema, a controller with `@QueryMapping`, and GraphiQL in the browser to try the query. No database.

The page with every step explained: [Spring Boot GraphQL Example: First Query, Mutation and GraphiQL](https://techiworks.com/spring-boot-graphql-query-mutation-graphiql/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |

## How to start it

You need: Java 25 (JDK), and Maven or an IDE such as IntelliJ IDEA or Eclipse.
You need no database.

Start in this folder:

```text
mvn spring-boot:run
```

Or open the folder in your IDE and run WalksApplication.

Then open `http://localhost:8080/graphiql` and start this query:

```text
{ walks { id title minutes } }
```

You see two walks, Old Harbour and Street Art.
GraphiQL is switched on in application.properties. Switch it off in production.
