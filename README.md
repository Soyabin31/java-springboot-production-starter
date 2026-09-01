# Java Spring Boot Production Starter

A production-style REST API built with Java 23 and Spring Boot.

The project demonstrates the fundamentals expected from a senior backend engineer: layered architecture, REST API design, validation, PostgreSQL persistence, JWT authentication, exception handling, pagination, testing, Docker and application observability.

## Architecture

```text
Client
  |
  v
REST Controller
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
PostgreSQL
```

Security:

```text
Client
  |
  | Authorization: Bearer <JWT>
  v
JWT Authentication Filter
  |
  v
Spring Security
  |
  v
Protected API
```

## Technology Stack

- Java 21
- Spring Boot 3.5
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- JWT
- PostgreSQL
- Maven
- Docker
- OpenAPI / Swagger
- Spring Boot Actuator
- JUnit 5
- Mockito
- Testcontainers dependency included for integration-test expansion

## Features

- Product CRUD APIs
- JWT authentication
- Password hashing with BCrypt
- Request validation
- Global exception handling
- Pagination and sorting
- PostgreSQL indexes
- Transaction boundaries
- Health and metrics endpoints
- Docker Compose environment
- Unit and MVC tests

## Run locally

### Prerequisites

- JDK 23
- Maven 3.9+
- Docker Desktop

### Start PostgreSQL

```bash
docker compose up -d postgres
```

### Build

```bash
mvn clean test
```

### Run

```bash
mvn spring-boot:run
```

Application:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui.html
```

Health:

```text
http://localhost:8080/actuator/health
```

## Authentication

Register:

```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "username": "developer",
  "password": "Password123!"
}
```

Login:

```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "username": "developer",
  "password": "Password123!"
}
```

The response contains a JWT:

```json
{
  "accessToken": "<JWT>",
  "tokenType": "Bearer"
}
```

Use it for protected APIs:

```http
Authorization: Bearer <JWT>
```

## Product API

Create:

```http
POST /api/v1/products
Content-Type: application/json
Authorization: Bearer <JWT>

{
  "name": "Developer Laptop",
  "description": "Laptop for backend development",
  "price": 125000.00,
  "category": "Electronics",
  "stockQuantity": 10,
  "active": true
}
```

List:

```http
GET /api/v1/products?page=0&size=20&sort=createdAt,desc
```

Get:

```http
GET /api/v1/products/1
```

Update:

```http
PUT /api/v1/products/1
```

Delete:

```http
DELETE /api/v1/products/1
```

## Production considerations

This repository intentionally demonstrates patterns that can be extended into a larger distributed system.

Next iterations can add:

- Redis caching
- Kafka / Google Pub/Sub
- Resilience4j
- API Gateway
- OpenTelemetry
- Distributed tracing
- Prometheus / Grafana
- Kubernetes
- Terraform
- CI/CD
- Testcontainers integration tests
- Database migrations with Flyway
- Idempotency
- Outbox pattern

## Repository roadmap

This is the first project in a backend engineering portfolio focused on Java, Spring Boot, microservices and cloud-native architecture.

The next project will evolve these concepts into an event-driven order-management system.
