Shop: Hibernate saves one address and reads it again

What you need
- a JDK, version 25 or newer
- Maven 3.9 or newer
- internet at the first start: Maven loads Hibernate and the drivers

Try it without MySQL, in this folder (PowerShell)
  $env:DB_URL = "jdbc:h2:mem:shop;INIT=RUNSCRIPT FROM 'h2.sql'"
  $env:DB_USER = "sa"
  $env:DB_PASSWORD = "nothing"
  mvn compile exec:java

The same on macOS and Linux
  export DB_URL="jdbc:h2:mem:shop;INIT=RUNSCRIPT FROM 'h2.sql'"
  export DB_USER=sa DB_PASSWORD=nothing
  mvn compile exec:java

See it
  1: Main St. 5, Edison, NJ 08817

With your MySQL
1. Run mysql.sql as an administrator. MySQL shows the new password of the
   user shop_app once.
2. Set the three variables: DB_URL = jdbc:mysql://localhost:3306/shop,
   DB_USER = shop_app, DB_PASSWORD = the password from step 1.
3. mvn compile exec:java
Each start adds one more row, so the number at the front grows.
