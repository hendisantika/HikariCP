# HikariCP

[![CI](https://github.com/hendisantika/HikariCP/actions/workflows/ci.yml/badge.svg)](https://github.com/hendisantika/HikariCP/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-brightgreen?logo=springboot)
![Dependabot](https://img.shields.io/badge/Dependabot-enabled-blue?logo=dependabot)

Simple Employee CRUD web application built with **Spring Boot 4**, **Spring Data JPA**, **Thymeleaf** and
**MySQL**, using **HikariCP** as the JDBC connection pool.

## Tech Stack

| Component        | Version / Notes                           |
|------------------|-------------------------------------------|
| Java             | 25 (LTS)                                  |
| Spring Boot      | 4.2.x                                     |
| Connection Pool  | HikariCP                                  |
| Database         | MySQL (H2 in-memory for tests)            |
| View             | Thymeleaf + Bootstrap 5 + jQuery (WebJars)|
| Build            | Maven                                     |
| Testing          | JUnit 5, `@DataJpaTest`                   |

## Prerequisites

- JDK 25
- Maven 3.9+
- MySQL 8+ (or Docker)

## Configuration

Database & HikariCP settings live in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/exampledb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.hikari.pool-name=ConnPool
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=10
server.port=9001
```

Optional sample data: import `exampledb.sql` into the `exampledb` database.

## Run Locally

```bash
mvn clean install spring-boot:run
```

Open your browser: http://localhost:9001/

## Run Tests

```bash
mvn clean verify
```

Tests use an in-memory H2 database, so no MySQL instance is required.

## Run with Docker

```bash
# build the image (multi-stage: Maven + JDK 25 -> Amazon Corretto 25)
docker build -t hikaricp .

# or start app + MySQL + Nginx
docker compose up --build
```

## Endpoints

| Method | Path                              | Description               |
|--------|-----------------------------------|---------------------------|
| GET    | `/`                               | List & add employees      |
| POST   | `/employee/save`                  | Save new employee         |
| GET    | `/employee/edit/{empId}`          | Edit employee page        |
| GET    | `/employee/delete/{empId}`        | Delete employee           |
| POST   | `/employee/update`                | Update employee           |
| GET    | `/actuator/health`, `/actuator/info` | Spring Boot Actuator   |

## CI/CD

- **CI** (`.github/workflows/ci.yml`): build & test on JDK 25 plus a Docker build check on every push / pull request to `master`.
- **Deploy** (`.github/workflows/deploy_via_ecr.yml`): manually triggered (`workflow_dispatch`); pushes the image to Docker Hub & Amazon ECR and redeploys the container over SSH.
- **Dependabot** (`.github/dependabot.yml`): grouped updates for Maven (daily), GitHub Actions, Dockerfile base images and docker-compose services (weekly).

## Screenshots

![Add Employee](img/add.png "Add Employee")

![Success Add Employee](img/success.png "Success Add Employee")

![Edit Employee](img/edit.png "Edit Employee")

![Delete Employee](img/delete.png "Delete Employee")
