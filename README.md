# Projects from techiworks.com

Complete, runnable projects for the tutorials and articles on [techiworks.com](https://techiworks.com/). The page explains each step, the folder here has the whole code.

- [Tutorials](#tutorials): courses with one folder per lesson
- [Examples](#examples): one small project per article, sorted by topic
- [Documents](docs/): how this repository is organized, and guides that belong to no single project

## Tutorials

| Tutorial | Lessons here | Start page |
| --- | --- | --- |
| [Spring Boot 4](tutorials/spring-boot-4/) | 6: [1](tutorials/spring-boot-4/01-your-first-program/) [2](tutorials/spring-boot-4/02-a-list-a-filter-one-item/) [3](tutorials/spring-boot-4/03-move-the-work-into-a-service/) [4](tutorials/spring-boot-4/04-take-in-a-repair/) [5](tutorials/spring-boot-4/05-refuse-bad-input/) [6](tutorials/spring-boot-4/06-settings-outside-the-code/) | [Read the course](https://techiworks.com/spring-boot-tutorial/) |

## Examples

### Spring Boot

| Project | What it shows | Page |
| --- | --- | --- |
| [datatables-server-side](examples/spring-boot/datatables-server-side/) | A DataTables table that asks a Spring Boot controller for each page. Search, sorting and paging happen on the server. The data is a list in memory, no database. | [Read](https://techiworks.com/jquery-datatables-server-side-pagination-servlet-example/) |
| [displaytag-pagination](examples/spring-boot/displaytag-pagination/) | A JSP page where one Display Tag table shows 57 cities, ten on a page, sorted by a click on the head of a column. Spring Boot with JSP, no database. | [Read](https://techiworks.com/display-tag-spring-pagination/) |
| [graphql-first-query](examples/spring-boot/graphql-first-query/) | A schema, a controller with `@QueryMapping`, and GraphiQL in the browser to try the query. No database. | [Read](https://techiworks.com/spring-boot-graphql-query-mutation-graphiql/) |
| [jax-ws-service-with-cxf](examples/spring-boot/jax-ws-service-with-cxf/) | A JAX-WS service made from an interface and a class, started by Spring Boot with Apache CXF. It answers with a rate or with a SOAP fault, and publishes its WSDL. | [Read](https://techiworks.com/jax-ws-web-service-eclipse/) |
| [jdbctemplate-repository](examples/spring-boot/jdbctemplate-repository/) | A repository written with `JdbcTemplate`: a list, one row by its id, an insert that returns the new key, and a delete. Runs with H2 in memory or with your MySQL. | [Read](https://techiworks.com/spring-jdbctemplate-tutorial/) |
| [spring-ai-first-call](examples/spring-boot/spring-ai-first-call/) | One REST address that passes a question to a language model with `ChatClient`, checks the input, and answers 503 when the model is not available. A small test server is included, so you can try it without an API key. | [Read](https://techiworks.com/spring-ai-chatclient-first-call/) |

### Java

| Project | What it shows | Page |
| --- | --- | --- |
| [create-pdf-with-openpdf](examples/java/create-pdf-with-openpdf/) | Writes a price list as a PDF: a title, a table with a head row that repeats on each page, numbers aligned to the right, and page numbers. | [Read](https://techiworks.com/create-pdf-java-using-itext/) |
| [hibernate-mysql](examples/java/hibernate-mysql/) | Plain Hibernate 7 saves an address in MySQL and reads it back, without Spring. Address, user and password of the database come from the environment. Also in it: a query, a change and a delete. You can try it with H2 first, without a MySQL server. | [Read](https://techiworks.com/hibernate-mysql-tutorial/) |
| [jax-ws-client-from-wsdl](examples/java/jax-ws-client-from-wsdl/) | The Metro Maven plugin makes the Java classes from a WSDL file, and a small client calls the service with time limits and handles its fault. | [Read](https://techiworks.com/create-jax-wx-web-service-client/) |

### JavaScript and React

| Project | What it shows | Page |
| --- | --- | --- |
| [react-with-spring-boot](examples/javascript-react/react-with-spring-boot/) | A React page that loads a list from a Spring Boot API. While you develop, the Vite proxy passes the calls on; for production, Maven packs both into one jar. | [Read](https://techiworks.com/connect-react-to-spring-boot/) |

## Run a project

```bash
git clone https://github.com/javahonk/techiworks-projects.git
cd techiworks-projects/tutorials/spring-boot-4/01-your-first-program
sh mvnw spring-boot:run        # Windows: .\mvnw.cmd spring-boot:run
```

Every project builds on its own: open its folder in your IDE, not the whole repository. The README in the folder names the versions, what you must install and how to start it.

Passwords and keys are never in the code. A project that needs one reads it from an environment variable, and its README tells you which.

## How the code is tested

We build the projects on GitHub's own machines with Java 25 and Node.js 26. The workflow is [.github/workflows/run.yml](.github/workflows/run.yml): it runs on short-lived branches named `run/...`, which are deleted afterwards. There is no permanent build of `main`.

## License

You may use the code in your own projects, also at work: [MIT](LICENSE). Files that carry their own license header, such as the Maven wrapper (`mvnw`), keep that license.

## Something does not work?

Write to us through the [contact page](https://techiworks.com/contact/) and name the folder, your Java version and the error message.
