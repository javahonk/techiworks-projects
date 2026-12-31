# Lesson 5: Refuse bad input

Refuse bad input with `@Valid`, and answer every error in one format that names the wrong fields. This folder holds the finished code of lesson 5.

The page with every step explained: [ProblemDetail in Spring Boot: One Error Format with the Wrong Fields in It](https://techiworks.com/spring-boot-problemdetail-validation-errors/)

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
http://localhost:8085/repairs   (POST with an empty bike gives 400)
```

**Run the tests**

```text
Windows:       .\mvnw.cmd test
Linux, macOS:  sh mvnw test
```

Stop it with Ctrl+C.

Before: [Lesson 4, Take in a repair](../04-take-in-a-repair/) · Next: [Lesson 6, Settings outside the code](../06-settings-outside-the-code/) · [All lessons](../)
