DataTables server-side processing with Spring Boot
https://techiworks.com/jquery-datatables-server-side-pagination-servlet-example/

You need: Java 25 (JDK), and Maven or an IDE. You need no database.
The page loads DataTables from the internet.

Start in this folder:   mvn spring-boot:run
Or run CitiesApplication in your IDE.

Open http://localhost:8080/ - you see a table with 57 cities, 10 on a page.
Sort, search and turn the page. Each step is a new call of /api/cities.
