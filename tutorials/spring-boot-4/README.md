# Spring Boot 4 tutorial

One program for a bike repair shop, built step by step with Spring Boot 4 and Java 25. Every folder is the finished code of one lesson, so you can start anywhere, or compare your own code with ours.

Start page of the course: [https://techiworks.com/spring-boot-tutorial/](https://techiworks.com/spring-boot-tutorial/)

| Lesson | Code | What it adds | Page |
| --- | --- | --- | --- |
| 1 | [Your first program](01-your-first-program/) | From an empty folder to a program that answers in the browser, with a test and one file to start. | [Read](https://techiworks.com/spring-boot-hello-world-application/) |
| 2 | [A list, a filter, one item](02-a-list-a-filter-one-item/) | A list, a filter with `@RequestParam`, one item with `@PathVariable`, and 404 when it does not exist. | [Read](https://techiworks.com/spring-boot-rest-controller-example/) |
| 3 | [Move the work into a service](03-move-the-work-into-a-service/) | Move the work out of the controller into a class with `@Service`, and see when Spring creates it. | [Read](https://techiworks.com/spring-boot-service-class-dependency-injection/) |
| 4 | [Take in a repair](04-take-in-a-repair/) | Take in JSON with POST, answer 201 with the address of the new item, and see why 415 and 400 come back. | [Read](https://techiworks.com/spring-boot-post-request-json-201-location/) |
| 5 | [Refuse bad input](05-refuse-bad-input/) | Refuse bad input with `@Valid`, and answer every error in one format that names the wrong fields. | [Read](https://techiworks.com/spring-boot-problemdetail-validation-errors/) |
| 6 | [Settings outside the code](06-settings-outside-the-code/) | Settings in a checked record, a second set as a profile, and one value from the environment. | [Read](https://techiworks.com/spring-boot-configurationproperties-record-profile/) |

New lessons appear here when their page is published.

To see what a lesson changed, compare two folders:

```bash
git diff --no-index 01-your-first-program 02-a-list-a-filter-one-item
```

You need a JDK 25. Maven comes with the wrapper (`mvnw`) in every folder.
