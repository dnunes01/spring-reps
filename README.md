# spring-reps

From-scratch Spring Boot practice builds. Each rep is a complete project started from an
empty folder, without following a course or tutorial step by step, so I learn how a Spring
application is wired together rather than how to copy one.

I'm a December 2026 computer science graduate (B.S., University of Maryland Global Campus)
working toward my first software engineering role. I'm also working through a guided Spring
Boot course ([udemy-master-spring-7](https://github.com/dnunes01/udemy-master-spring-7)),
and this repo is where I practice what it teaches, without the guide.

## The plan

Each rep has a different focus and builds on what the last one taught:

| Rep | Focus | Status |
|---|---|---|
| [01 – maven-by-hand](rep-01-maven-by-hand/) | Spring Boot from a hand-written `pom.xml`, no Initializr: parent, starters, plugin, one REST endpoint | In progress |
| [02 – watchlist](rep-02-watchlist/) | In-memory CRUD API: validation, `ResponseEntity`, and exception handling | In progress |
| 03 | Spring Initializr + MySQL in Docker: JPA entity, CRUD endpoints | Planned |
| 04 | Tests (JUnit 5, Mockito / MockMvc) | Planned |
| 05 | A plain HTML/JavaScript front end calling the API | Planned |

Alongside the reps, the goal is to deploy to AWS in stages: EC2 with Docker first, then the
database on RDS, then the front end hosted separately on S3.

## Stack

Java 25 (LTS) · Spring Boot 4 · Maven · IntelliJ IDEA

## What I learned

Short notes per rep: what broke, why, and what I'd do differently.

### Rep 01 — maven-by-hand

*(in progress)*

## How this repo is built

The Java and the `pom.xml` are written by me — that is the point of the exercise. This
README and some of the repo configuration are written with Claude (Anthropic's AI
assistant), which I also use as a tutor: to explain concepts, settings and error messages,
and to review my work.

## License

[MIT](LICENSE)
