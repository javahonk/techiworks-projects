# How this repository is organized

```text
tutorials/<tutorial>/<number>-<lesson>/   finished code of each lesson of a course
examples/<topic>/<project>/               one project per article
docs/                                     guides and checklists
.github/workflows/run.yml                 the test run, see below
```

## Where does it go?

| You have | Folder |
| --- | --- |
| A lesson of a course | `tutorials/<tutorial>/`, with a number of two digits in front, so that lessons stay in order |
| A project for one article | `examples/<topic>/` |
| A text without a project | `docs/`, with a line in `docs/README.md` |

Topics of the examples. A topic gets its folder with its first project.

| Topic | For projects about |
| --- | --- |
| `spring-boot` | anything started by Spring Boot, unless a topic below fits better |
| `spring` | Spring Framework without Boot |
| `java` | plain Java, servlets, Hibernate, PDF, logging |
| `javascript-react` | JavaScript and React, also with a server behind it |
| `sql` | SQL scripts and databases |
| `messaging` | JMS, Solace, TIBCO EMS, FIX and other message systems |
| `docker-git-build` | Docker, Git, Maven, Ant |
| `python` | Python |

If two topics fit, take what the article is mainly about.

## Names

- Small letters, digits and hyphens: `react-with-spring-boot`.
- Say what the project shows: `create-pdf-with-openpdf`, not `demo2`, and no article numbers.
- No version in the name of an example. The version stands in the README. A tutorial may carry the major version (`spring-boot-4`), because the next one gets its own course.
- A folder keeps its name, because pages link to it.

## What every project contains

- Everything needed to build it, without other folders of this repository.
- A `README.md`: what it shows, the page, the versions, how to start it, what you should see.
- No build results, no ZIP or JAR files, no logs.
- No passwords, keys, real names or company data. Such values come from environment variables; an `.env.example` shows their names only.

`tutorials/`, `examples/` and the README files in them, and the README at the top, are generated from our working copies when a page is published. A change made only here would be overwritten by the next run; `docs/` is written by hand.

## Test runs

Tests run on branches named `run/...`. Such a branch gets one extra folder, `job/`, and the workflow `run.yml` starts the script in it. The branch is deleted when the run has ended. Nothing in `main` depends on these branches.
