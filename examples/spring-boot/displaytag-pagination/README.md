# Table with pages and sorting by Display Tag

A JSP page where one Display Tag table shows 57 cities, ten on a page, sorted by a click on the head of a column. Spring Boot with JSP, no database.

The page with every step explained: [Display Tag Pagination: Spring MVC on Jakarta, Struts 2, and When to Replace It](https://techiworks.com/display-tag-spring-pagination/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |
| `displaytag` | 3.8.0 |

## How to start it

You need: Java 25 (JDK), and Maven or an IDE. You need no database.

Start in this folder:

```text
mvn spring-boot:run
```

Open `http://localhost:8080/cities` - you see 10 of 57 cities, with links to the
other pages. Click on a head of a column to sort.
