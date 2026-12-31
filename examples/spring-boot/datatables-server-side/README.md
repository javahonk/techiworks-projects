# DataTables with server-side processing

A DataTables table that asks a Spring Boot controller for each page. Search, sorting and paging happen on the server. The data is a list in memory, no database.

The page with every step explained: [DataTables Server-Side Processing: draw, start, length and the Answer It Wants](https://techiworks.com/jquery-datatables-server-side-pagination-servlet-example/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |

## How to start it

You need: Java 25 (JDK), and Maven or an IDE. You need no database.
The page loads DataTables from the internet.

Start in this folder:

```text
mvn spring-boot:run
```

Or run CitiesApplication in your IDE.

Open `http://localhost:8080/` - you see a table with 57 cities, 10 on a page.
Sort, search and turn the page. Each step is a new call of /api/cities.
