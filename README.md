# basic-app

Spring Boot 4.0.6 application that combines batch processing with a REST API for user management, backed by an in-memory H2 database with HTTP Basic authentication.

![](diagram.png)

## Features

- **Batch CSV Import** — Spring Batch job that generates 1,000 dummy users into a CSV file and imports them into the database in chunks of 100.
- **REST API** — List and create users via `GET /user` and `POST /user`.
- **H2 Database** — In-memory database with console available at `/h2-console`.
- **Security** — HTTP Basic Auth protects all endpoints.

## Tech Stack

| Technology | Purpose |
|---|---|
| Spring Boot 4.0.6 | Application framework |
| Spring WebMVC | REST API layer |
| Spring Security | HTTP Basic authentication |
| Spring Batch | CSV generation and import job |
| Spring Data JPA | Data access layer |
| H2 Database | In-memory relational database |
| Lombok | Boilerplate reduction |
| Maven | Build and dependency management |

## Getting Started

**Prerequisites:** Java 17+ and Maven.

```bash
# Build and run
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

## API Endpoints

All endpoints require HTTP Basic Auth (`admin` / `1234`).

| Method | Path | Description |
|---|---|---|
| `GET` | `/user` | List all users |
| `POST` | `/user` | Create a new user |

### Example

```bash
curl -u admin:1234 http://localhost:8080/user
```

## Batch Job

The job `importUserJob` runs automatically on startup:

1. **generateCsvStep** — Writes 1,000 dummy rows to `users.csv`.
2. **importUserStep** — Reads the CSV, maps rows to `User` entities, and saves them to the H2 database in chunks of 100.

## Project Structure

```
src/main/java/dev/dafc/basic_app/
├── config/
│   ├── BatchConfig.java      # Spring Batch job definition
│   └── SecurityConfig.java   # Security configuration
├── controller/
│   └── UserController.java   # REST endpoints
├── dto/
│   └── UserDTO.java          # Data transfer object
├── mapper/
│   └── Mapper.java            # DTO ↔ entity mapping
├── model/
│   └── User.java             # JPA entity
├── repository/
│   └── UserRepository.java   # JPA repository
├── service/
│   └── UserService.java      # Business logic
├── utils/
│   └── CsvGenerator.java     # Standalone CSV generator
└── BasicAppApplication.java  # Entry point
```

## H2 Console

Access the H2 database console at `http://localhost:8080/h2-console`.

- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** `sasu`
