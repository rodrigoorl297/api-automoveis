# AGENTS.md

## Cursor Cloud specific instructions

This repository is a small Spring Boot 3.2 REST API (`automoveis-api`) built with Maven.
It manages a list of `Automovel` (car) records via `AutomovelController` at the `/automoveis`
route. Data is stored in memory (a plain `ArrayList`), so it resets every time the app restarts
and there is no database or other external service to configure.

### Tooling
- Java 17 is the language level (`java.version` in `pom.xml`); the environment runs Java 21, which
  compiles/runs it fine (Spring Boot 3.2 supports Java 17-21).
- Build tool is Maven (`mvn`). There is no Maven wrapper (`mvnw`) checked in, so the `mvn` binary
  must be on `PATH` (provided by the base environment / update script).

### Common commands (run from the repo root)
- Compile: `mvn -B compile`
- Test: `mvn -B test` (note: there are currently no tests, so this reports "No tests to run").
- Run (dev mode): `mvn spring-boot:run` — starts an embedded Tomcat on port `8080`.
- Package a jar: `mvn -B package`

### Running / testing the API
- The server listens on `http://localhost:8080` with no context path.
- Endpoints: `GET /automoveis` (list), `GET /automoveis/{id}` (fetch one), `POST /automoveis` (create).
- Quick smoke test:
  - `curl -X POST http://localhost:8080/automoveis -H "Content-Type: application/json" -d '{"id":1,"marca":"Toyota","modelo":"Corolla","ano":2024}'`
  - `curl http://localhost:8080/automoveis`
- Gotcha: `GET /automoveis/{id}` returns an empty body (HTTP 200) when the id is not found, because
  the controller returns `null`. State is in-memory only and is lost on restart.
