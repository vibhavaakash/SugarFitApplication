# SugarFitApplication

Brief: A small Spring Boot starter application demonstrating a layered, stateless REST API with request/response logging, a generic response wrapper, basic security configuration, OpenAPI (Swagger) integration, and a simple custom JPA-style repository.

---

## Table of Contents

- Overview
- Technology stack
- High-level architecture & principles
- Project structure
- Key components (what each package/file does)
- Configuration (application.yml keys)
- How to build & run (Windows PowerShell)
- Example requests
- Troubleshooting & known issues
- Next steps / suggestions

---

## Overview

This repository contains `SugarFitApplication`, a Spring Boot 3.x application that demonstrates common microservice patterns and structural best practices:

- Layered architecture (controller → service → dao/repository)
- DTOs for request/response
- A generic `ResponseModel` wrapper that adds metadata (requestId, status, errorMsg)
- A request/response logging filter capturing request method, URI, status, and duration
- Minimal global exception handling
- OpenAPI (Swagger) configuration for API documentation
- Spring Security configuration for stateless JWT-like setups (sessionless)
- A simple custom repository implementation using `EntityManager` (JPQL)

This is a starter template intended for extension rather than a full product-ready system.

## Technology stack

- Java (Spring Boot 3.1.5) — requires Java 17 or later
- Gradle wrapper (bundled) for building and running
- Spring Boot starters: web, validation, security, data-jpa, jdbc, actuator
- springdoc OpenAPI (springdoc-openapi-starter-webmvc-ui)
- Jakarta Persistence (jakarta.persistence / EntityManager)

See `build.gradle` for exact dependency versions.

## High-level architecture & principles

- Layered design: controllers handle HTTP and delegate to services; services encapsulate business logic and delegate persistence concerns to DAOs.
- Stateless by default: `SecurityConfig` configures session management as stateless (SessionCreationPolicy.STATELESS) to be compatible with token-based auth.
- Generic response envelope: All controller responses use `ResponseModel<T>` populated with a generated requestId, status (`SUCCESS`/`FAILURE`) and error message when applicable. `ResponseUtil.execute` is used to standardize this.
- Centralized exception handling via `GlobalExceptionHandler`.
- Request/response logging: `RequestResponseLoggingFilter` (a OncePerRequestFilter) wraps requests/responses and logs method, URI, status, and processing duration.
- OpenAPI docs available at `/swagger-ui/index.html` (springdoc starter)
- Custom repository implementation `CustomRepositoryImpl` uses `EntityManager` and JPQL for simple operations.

## Project structure (important files/folders)

- `main/java/sugar/fit` - application code
  - `SugarFitApplication.java` - main class (note: excludes DataSource and Batch auto-configuration in current code)
  - `config/`
    - `SecurityConfig.java` - Spring Security filter chain (stateless) and permitted endpoints
    - `OpenApiConfig.java` - OpenAPI information
    - `RequestResponseLoggingFilter.java` - request/response logging filter
  - `controller/`
    - `HealthController.java` - GET `/api/v1/health` (returns "UP")
    - `UserController.java` - POST `/user/save` (wraps service call in `ResponseUtil`)
  - `service/` + `service/impl`
    - `UserService` / `UserServiceImpl` - service layer for user operations
  - `dao/`
    - `CustomRepository` / `CustomRepositoryImpl` - generic repo using `EntityManager`
    - `UserDao` / `UserDaoImpl` - user-specific DAO that extends the custom repository
  - `model/`
    - `UserRequest`, `UserResponse` - DTOs used by controllers/services
    - `ResponseModel` - generic response envelope
  - `exception/`
    - `GlobalExceptionHandler` - handles validation errors and generic exceptions
  - `util/`
    - `ResponseUtil` - helper to run tasks and build `ResponseModel` responses

- `main/resources/application.yml` - runtime configuration (server port, datasource, JPA, management endpoints)
- `build.gradle` - build configuration (Gradle plugins, dependencies)
- Wrapper scripts: `gradlew`, `gradlew.bat`

## Configuration

Primary settings live in `main/resources/application.yml`.
Key values in the provided file:

- `server.port` — default 8080
- `spring.application.name` — SugarFitApplication
- `spring.jpa` — hibernate dialect, `ddl-auto: none`, `show-sql: true`
- `spring.datasource` — example PostgreSQL settings (url, username, password)
- `management.endpoints.web.exposure.include` — `health,info`

Notes:
- The main class currently excludes `DataSourceAutoConfiguration`. If you want Spring Boot to auto-configure a DataSource from properties, remove the exclusion in `SugarFitApplication`.
- The project uses Jakarta (`jakarta.persistence`) as required by Spring Boot 3.x.

## How to build & run (Windows PowerShell)

Prerequisites:
- Java 17+ installed (ensure `java -version` shows 17 or higher)
- (Optional) PostgreSQL or other DB if you plan to use the JPA/DB features; otherwise the app can run without DB if you do not call DB-dependent code.

From the repository root in PowerShell (example path shown):

1) Build the project with the bundled Gradle wrapper:

    .\gradlew.bat build

This compiles the code and produces a jar in `build/libs/` (for example `SugarFitApplication-1.0-SNAPSHOT.jar`).

2) Run with Spring Boot using Gradle:

    .\gradlew.bat bootRun

Or, run the generated jar directly after build:

    java -jar build\libs\SugarFitApplication-1.0-SNAPSHOT.jar

3) Access running app (defaults):

- Health: http://localhost:8080/api/v1/health
- Swagger UI (OpenAPI): http://localhost:8080/swagger-ui/index.html
- Actuator health: http://localhost:8080/actuator/health

Tip: To change the port at runtime use `--server.port=XXXX` argument, e.g.:

    .\gradlew.bat bootRun --args='--server.port=9090'

or when using `java -jar`:

    java -jar build\libs\SugarFitApplication-1.0-SNAPSHOT.jar --server.port=9090

## Example requests (PowerShell)

- Health check (GET):

    Invoke-RestMethod -Uri 'http://localhost:8080/api/v1/health' -Method Get

- Save user (POST example):

    $body = @{ userId = 1; value = 100 } | ConvertTo-Json
    Invoke-RestMethod -Uri 'http://localhost:8080/user/save' -Method Post -Body $body -ContentType 'application/json'

The `UserController` uses `ResponseUtil.execute` so responses come back wrapped in the `ResponseModel` envelope containing `data`, `requestId`, `status`, and `errorMsg` (when an error occurs).

## Troubleshooting & known issues

- Security config `requestMatchers` currently includes the string `"user/save"` (without a leading `/`). That may prevent the `/user/save` endpoint from being recognized as permitted and result in unexpected authentication requirements. Recommended fix: in `SecurityConfig.java` change `"user/save"` to `"/user/save"`.

- `SugarFitApplication` currently excludes `DataSourceAutoConfiguration` (and Batch). If you rely on Spring Boot to auto-configure the datasource from `application.yml`, remove that exclusion.

- `CustomRepositoryImpl` is a simple generic repository backed by `EntityManager`. It's intentionally minimal and does not include pagination, criteria builders, or type-safe queries. Consider using Spring Data JPA repositories or enhancing this implementation for production usage.

- If you run into classpath or jakarta vs javax issues, ensure you are using Java 17+ and the matching Spring Boot 3.x runtime.

## Next steps / suggestions

- Add DTO validation annotations (e.g., `@NotNull`, `@Min`) to `UserRequest` and let `GlobalExceptionHandler` surface friendly validation errors.
- Add unit/integration tests for controllers and services.
- Add logging of request/response bodies (careful with sensitive data) or integrate structured logging.
- Add authentication (JWT) support and an authentication filter if you want token-based auth.
- Add Redis for caching if needed. As this is a high-traffic stateless service template, caching can help performance.
- Rate limiting can be added via filters or API gateway if needed.
---