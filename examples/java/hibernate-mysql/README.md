# Hibernate with MySQL

Plain Hibernate 7 saves an address in MySQL and reads it back, without Spring. Address, user and password of the database come from the environment. Also in it: a query, a change and a delete. You can try it with H2 first, without a MySQL server.

The page with every step explained: [Hibernate MySQL Example with Maven, Step by Step](https://techiworks.com/hibernate-mysql-tutorial/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| `hibernate-core` | 7.4.18.Final |
| `mysql-connector-j` | 26.10.0 |
| `h2` | 2.6.260 |

## How to start it

**What you need**

- a JDK, version 25 or newer
- Maven 3.9 or newer
- internet at the first start: Maven loads Hibernate and the drivers

**Try it without MySQL, in this folder (PowerShell)**

```text
$env:DB_URL = "jdbc:h2:mem:shop;INIT=RUNSCRIPT FROM 'h2.sql'"
$env:DB_USER = "sa"
$env:DB_PASSWORD = "nothing"
mvn compile exec:java
```

**The same on macOS and Linux**

```text
export DB_URL="jdbc:h2:mem:shop;INIT=RUNSCRIPT FROM 'h2.sql'"
export DB_USER=sa DB_PASSWORD=nothing
mvn compile exec:java
```

**See it**

```text
1: Main St. 5, Edison, NJ 08817
```

**With your MySQL**

1. Run mysql.sql as an administrator. MySQL shows the new password of the
   user shop_app once.
2. Set the three variables: DB_URL = jdbc:mysql://localhost:3306/shop,
   DB_USER = shop_app, DB_PASSWORD = the password from step 1.
3. `mvn compile exec:java`

Each start adds one more row, so the number at the front grows.
