# Lesson 2: A list, a filter, one item

A list, a filter with `@RequestParam`, one item with `@PathVariable`, and 404 when it does not exist. This folder holds the finished code of lesson 2.

The page with every step explained: [Spring Boot REST Controller: a List, a Filter and One Item by Number](https://techiworks.com/spring-boot-rest-controller-example/)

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
http://localhost:8085/repairs   /repairs?state=READY   /repairs/2
```

**Run the tests**

```text
Windows:       .\mvnw.cmd test
Linux, macOS:  sh mvnw test
```

Stop it with Ctrl+C.

Before: [Lesson 1, Your first program](../01-your-first-program/) · Next: [Lesson 3, Move the work into a service](../03-move-the-work-into-a-service/) · [All lessons](../)
