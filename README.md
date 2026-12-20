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
| 02 | Spring Initializr + MySQL in Docker: JPA entity, CRUD endpoints | Planned |
| 03 | Validation, error handling, and tests (JUnit 5, Mockito / MockMvc) | Planned |
| 04 | A plain HTML/JavaScript front end calling the API | Planned |

Alongside the reps, the goal is to deploy to AWS in stages: EC2 with Docker first, then the
database on RDS, then the front end hosted separately on S3.

## Stack

Java 25 (LTS) · Spring Boot 4 · Maven · IntelliJ IDEA

## What I learned

Short notes per rep: what broke, why, and what I'd do differently.

### Rep 01 — maven-by-hand

*In progress.* Findings so far, all from getting the build to do what the POM said:

- **`maven.compiler.source` / `target` are silently ignored under the Spring Boot parent.**
  The parent sets `maven.compiler.release` from its own `java.version` property, which
  defaults to 17, and `release` takes precedence over `source`/`target`. A POM that read
  "25" compiled at 17 with no warning. The fix is `<java.version>` — the property the
  parent actually reads. IntelliJ's Maven archetype generates the `source`/`target` pair
  by default, so this is easy to inherit without noticing.
- **`JAVA_HOME` decides what Maven compiles with, not the IDE.** Pointing the IntelliJ
  project SDK at a newer JDK fixed the IDE and nothing else; command-line builds kept
  using the old one. Worth remembering that `release 25` still needs a JDK of 25 or
  higher to run `javac` — a JDK can target lower versions, never higher.
- **A `.gitignore` pattern containing a slash is anchored to its own directory.** With the
  ignore file at the repo root and the project one level down, every `.idea/` rule matched
  nothing, and IntelliJ's `misc.xml` — which hardcodes a machine-specific SDK name — would
  have been committed. A `**/` prefix fixes it. Patterns without a slash, like `*.iml`,
  match at any depth already.

## How this repo is built

The Java and the `pom.xml` are written by me — that is the point of the exercise. This
README and some of the repo configuration are written with Claude (Anthropic's AI
assistant), which I also use as a tutor: to explain concepts, settings and error messages,
and to review my work.

## License

[MIT](LICENSE)
