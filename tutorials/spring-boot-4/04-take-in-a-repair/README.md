# Lesson 4: Take in a repair

Take in JSON with POST, answer 201 with the address of the new item, and see why 415 and 400 come back. This folder holds the finished code of lesson 4.

The page with every step explained: [Spring Boot POST Request: Read JSON, Answer 201 and the New Address](https://techiworks.com/spring-boot-post-request-json-201-location/)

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
http://localhost:8085/repairs   (empty until you send a repair with POST)
```

**Run the tests**

```text
Windows:       .\mvnw.cmd test
Linux, macOS:  sh mvnw test
```

Stop it with Ctrl+C.

Before: [Lesson 3, Move the work into a service](../03-move-the-work-into-a-service/) · Next: [Lesson 5, Refuse bad input](../05-refuse-bad-input/) · [All lessons](../)
