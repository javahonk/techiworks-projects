# Lesson 3: Move the work into a service

Move the work out of the controller into a class with `@Service`, and see when Spring creates it. This folder holds the finished code of lesson 3.

The page with every step explained: [Spring Boot Service Class: Why Nobody Writes new, and Who Creates It](https://techiworks.com/spring-boot-service-class-dependency-injection/)

## Versions

| Software | Version |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.1 |

## How to start it

**What you need**

- a JDK, version 25 or newer
- internet at the first start (Maven and the libraries are loaded)

**Start it, in this folder**

```text
Windows:       .\mvnw.cmd spring-boot:run
Linux, macOS:  sh mvnw spring-boot:run
```

**See it**

```text
http://localhost:8085/repairs   /repairs/open-count
```

**Run the tests**

```text
Windows:       .\mvnw.cmd test
Linux, macOS:  sh mvnw test
```

Stop it with Ctrl+C.

Before: [Lesson 2, A list, a filter, one item](../02-a-list-a-filter-one-item/) · Next: [Lesson 4, Take in a repair](../04-take-in-a-repair/) · [All lessons](../)
