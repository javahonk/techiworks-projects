# A repository with JdbcTemplate

A repository written with `JdbcTemplate`: a list, one row by its id, an insert that returns the new key, and a delete. Runs with H2 in memory or with your MySQL.

The page with every step explained: [JdbcTemplate Example with Spring Boot, and the Newer JdbcClient](https://techiworks.com/spring-jdbctemplate-tutorial/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |

## How to start it

**What you need**

- a JDK, version 25 or newer
- Maven 3.9 or newer
- internet at the first start: Maven loads Spring Boot

**Try it without MySQL, in this folder**

```text
mvn spring-boot:run -Dspring-boot.run.profiles=demo
```

The profile "demo" takes the small database H2 in the memory and makes the
table person with src/main/resources/schema.sql. All data are gone at the end.

**See it**

Five lines at the end of the output: two people of Edison, one person found
by the id, "true" for the first delete, "false" for the second one, and an
empty answer. Then the program ends.

**With your MySQL**

1. Run src/main/resources/schema.sql in your test database.
2. Set DB_URL, DB_USER and DB_PASSWORD in this terminal, for example
   DB_URL = jdbc:mysql://localhost:3306/shop
3. `mvn spring-boot:run`

Each start adds one more Omar Diaz to the table.
