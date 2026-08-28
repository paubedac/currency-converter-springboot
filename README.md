# Currency Converter API (`currencyconverter_api`)

![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.2-brightgreen.svg)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2F%20Hexagonal-blue.svg)
![Coverage](https://img.shields.io/badge/Coverage-100%25-brightgreen.svg)
![Status](https://img.shields.io/badge/Build-Passing-success.svg)

**Currency Converter API** is a production-ready RESTful service built with **Java 21** and **Spring Boot 3.4.2**, following the principles of **Clean Architecture** (Hexagonal). It implements decoupled domain, application, and infrastructure layers, Spring Data JPA with PostgreSQL using **unique alphanumeric codes (`String`)** as primary keys, comprehensive custom exception handling, OpenAPI/Swagger 3 documentation, and **100% automated test coverage** across instructions, branches, lines, and methods (verified with JaCoCo).

---

## 🏛️ Project Structure and Architecture

```text
neonpulse_api/
├── pom.xml                                           # Maven dependencies and JaCoCo coverage plugin
├── README.md                                         # Complete technical documentation
├── compose.yml                                       # Docker Compose for PostgreSQL 16
├── .env.example                                      # Environment variables template
├── .env                                              # Local environment configuration (git-ignored)
├── .gitignore                                        # Git exclusions rules
└── src/
    ├── main/
    │   ├── java/com/e1/
    │   │   ├── CurrencyConverterApplication.java     # Spring Boot main entry point
    │   │   ├── ServletInitializer.java               # Initializer for WAR deployments
    │   │   │
    │   │   ├── domain/                               # 1. DOMAIN LAYER (Zero dependencies)
    │   │   │   ├── model/
    │   │   │   │   ├── Currency.java                 # Currency domain record (String code, String name, String symbol)
    │   │   │   │   └── Rate.java                     # Rate domain record
    │   │   │   └── exception/
    │   │   │       └── ResourceNotFoundException.java# 404 Exception
    │   │   │
    │   │   ├── application/                          # 2. APPLICATION LAYER (Use Cases)
    │   │   │   └── service/
    │   │   │       ├── CurrencyService.java          # Currency service interface
    │   │   │       ├── CurrencyServiceImpl.java      # Currency CRUD business logic
    │   │   │       ├── RateService.java              # Rate service interface
    │   │   │       └── RateServiceImpl.java          # Rate CRUD
    │   │   │
    │   │   └── infrastructure/                       # 3. INFRASTRUCTURE LAYER
    │   │       ├── persistence/                      # Persistence Adapter (JPA / Hibernate)
    │   │       │   ├── CurrencyEntity.java           # JPA Entity for cities (unique code)
    │   │       │   ├── RateEntity.java               # JPA Entity for rates (unique code)
    │   │       │   └── repository/
    │   │       │       ├── CurrencyJpaRepository.java# Spring Data JPA Repository for currencies (String PK)
    │   │       │       └── RateJpaRepository.java    # Spring Data JPA Repository for rates (String PK)
    │   │       │
    │   │       └── web/                              # Web Adapter (REST Controllers & DTOs)
    │   │           ├── config/
    │   │           │   └── OpenApiConfig.java        # Swagger / OpenAPI 3 configuration
    │   │           ├── controller/
    │   │           │   ├── CurrencyController.java   # REST endpoints for /api/v1/currencies
    │   │           │   ├── RateController.java       # REST endpoints for /api/v1/rates
    │   │           │   └── HomeController.java       # Healthcheck endpoint
    │   │           ├── dto/
    │   │           │   ├── CurrencyRequestDto.java   # Validation DTO for currency creation/update (code, name, symbol)
    │   │           │   ├── CurrencyResponseDto.java  # Response DTO for currency (code, name, symbol)
    │   │           │   ├── RateRequestDto.java       # Validation DTO for rate (code, rate)
    │   │           │   ├── RateResponseDto.java      # Response DTO for concert
    │   │           │   ├── ApiResponse.java          # Generic API response wrapper
    │   │           │   └── ErrorResponse.java        # Standard error payload
    │   │           └── exception/
    │   │               └── GlobalExceptionHandler.java# Centralized error handler
    │   │
    │   └── resources/
    │       ├── application.yaml                      # Global configuration and active profiles
    │       ├── application-dev.yaml                  # Dev configuration with fallback env vars
    │       └── static/
    │           └── index.html                        # Welcome interface
    │
    └── test/                                         # TEST SUITE (100% JaCoCo Coverage)
        └── java/com/e1/
            ├── CurrencyConverterApplicationTests.java
            ├── ServletInitializerTest.java
            ├── domain/
            │   ├── model/DomainModelTest.java
            │   └── exception/DomainExceptionTest.java
            ├── application/service/
            │   ├── CurrencyServiceImplTest.java
            │   └── RateServiceImplTest.java
            └── infrastructure/
                ├── persistence/
                └── web/
                    ├── controller/
                    │   ├── CurrencyControllerTest.java
                    │   ├── RateControllerTest.java
                    │   └── HomeControllerTest.java
                    ├── dto/
                    │   ├── ApiResponseTest.java
                    │   └── DtoTest.java
                    └── exception/
                        └── GlobalExceptionHandlerTest.java
```

---

## 🗄️ Relational Database Model & Table References

All tables use an unique alphanumeric primary key (`code` of type `VARCHAR`):

```mermaid
erDiagram

    CURRENCIES {
        string code PK "Currency Code (ex: CLP)",
        string name "Currency Name (ex: Chilean Peso)",
        string symbol "Currency Symbol (ex: $)"
    }

    RATES {
        string code PK "Currency Code (ej: CLP)"
        decimal rate "Currency Rate (ej: 0.92)"
    }
```

---

## ⚙️ Environment Variables & Docker Setup

Copy `.env.example` to create your local `.env`:

```bash
cp .env.example .env
```

### Environment Variables Table

| Variable      | Description                    | Local Default          |
| :------------ | :----------------------------- | :--------------------- |
| `SERVER_PORT` | Port where Spring Boot listens | `8080`                 |
| `DB_HOST`     | PostgreSQL hostname            | `localhost`            |
| `DB_PORT`     | PostgreSQL port                | `5432`                 |
| `DB_NAME`     | PostgreSQL database name       | `currencyconverter_db` |
| `DB_USER`     | PostgreSQL user                | `user_db`              |
| `DB_PASSWORD` | PostgreSQL password            | `pass_db`              |

### Starting PostgreSQL via Docker

```bash
# Start container in background
docker compose up -d

# Stop container
docker compose down
```

---

## 🚀 How to Run the Application

```bash
# Run with included Maven wrapper
./mvnw spring-boot:run
```

The application starts at `http://localhost:8080`.

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api-docs`

---

## 🧪 Testing & JaCoCo Coverage (100%)

The test suite covers **100%** of instructions, branches, lines, and methods across all packages.

### Run All Tests

```bash
./mvnw clean test
```

### Generate Coverage Report

```bash
./mvnw jacoco:report
```

The visual report is generated at:

```text
target/site/jacoco/index.html
```

---

## 📡 REST API Documentation

### 1. Currencies Endpoints (`/api/v1/currencies`)

| Method   | Endpoint                  | Description              | Status Code                                    |
| :------- | :------------------------ | :----------------------- | :--------------------------------------------- |
| `GET`    | `/api/v1/currencies`      | List all currencies      | `200 OK`                                       |
| `GET`    | `/api/v1/currencies/{id}` | Get currency by code     | `200 OK` / `404 Not Found`                     |
| `POST`   | `/api/v1/currencies`      | Create a new currency    | `201 Created` / `400 Bad Request`              |
| `PUT`    | `/api/v1/currencies/{id}` | Update existing currency | `200 OK` / `400 Bad Request` / `404 Not Found` |
| `DELETE` | `/api/v1/currencies/{id}` | Delete currency          | `204 No Content` / `404 Not Found`             |

#### Create Currency Example Payload:

```json
{
  "code": "CLP",
  "name": "Chilean peso",
  "symbol": "$"
}
```

#### Currency Response Example (`200 OK` / `201 Created`):

```json
{
  "code": "CLP",
  "name": "Chilean peso",
  "symbol": "$"
}
```

---

### 2. Rates Endpoints (`/api/v1/rates`)

| Method   | Endpoint             | Description                            | Status Code                                         |
| :------- | :------------------- | :------------------------------------- | :-------------------------------------------------- |
| `GET`    | `/api/v1/rates`      | List all rates                         | `200 OK`                                            |
| `GET`    | `/api/v1/rates/{id}` | Get rate by code                       | `200 OK` / `404 Not Found`                          |
| `POST`   | `/api/v1/rates`      | Create rate (verifies currency exists) | `201 Created` / `400 Bad Request` / `404 Not Found` |
| `PUT`    | `/api/v1/rates/{id}` | Update rate                            | `200 OK` / `400 Bad Request` / `404 Not Found`      |
| `DELETE` | `/api/v1/rates/{id}` | Delete rate                            | `204 No Content` / `404 Not Found`                  |

#### Create Rate Example Payload:

```json
{
  "code": "EUR",
  "rate": "0.92"
}
```

#### Rate Response Example (`200 OK` / `201 Created`):

```json
{
  "code": "EUR",
  "rate": "0.92"
}
```

---

### 3. Custom Error Handling

| Scenario                    | HTTP Status       | Response Payload                                                                 |
| :-------------------------- | :---------------- | :------------------------------------------------------------------------------- |
| **Currency/Rate not found** | `404 NOT FOUND`   | `{"code": 404, "message": "Rate with code 'CLP' not found", "timestamp": "..."}` |
| **DTO Validation error**    | `400 BAD REQUEST` | `{"code": 400, "message": "band: Band name is required", "timestamp": "..."}`    |

---

## 📬 cURL Testing Guide

```bash
# 1. Healthcheck
curl -i -X GET http://localhost:8080/healthcheck

# 2. List Currencies
curl -i -X GET http://localhost:8080/api/v1/currencies

# 3. Create a Currency
curl -i -X POST http://localhost:8080/api/v1/currencies \
  -H "Content-Type: application/json" \
  -d '{"code": "CLP", "name": "Chilean peso", "symbol": "$"}'

# 4. Get Currency by code
curl -i -X GET http://localhost:8080/api/v1/currencies/CLP

# 5. Get Rate by code
curl -i -X GET http://localhost:8080/api/v1/rates/CLP
```
