# Micronaut Java Microservice Boilerplate

A production-ready microservice boilerplate using [Micronaut](https://micronaut.io/) 4.x with Java 21.

## Features

- Micronaut 4.7 with Netty HTTP server
- Jackson serialization via Micronaut Serde
- Dependency injection with constructor injection
- In-memory concurrent repository
- RESTful CRUD API with standardized JSON envelope responses
- Global error handling with proper HTTP status codes
- Health check endpoint
- JUnit 5 + Micronaut Test + REST Assured
- Dockerfile + docker-compose

## Prerequisites

- Java 21+
- Maven 3.9+

## Quick Start

```bash
# Run tests
make test

# Run locally
make run

# Build JAR
make build

# Run with Docker
make docker-run
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Service info |
| GET | `/health` | Health check |
| GET | `/api/v1/items` | List all items |
| POST | `/api/v1/items` | Create an item |
| GET | `/api/v1/items/:id` | Get item by ID |
| PATCH | `/api/v1/items/:id` | Update item |
| DELETE | `/api/v1/items/:id` | Delete item |

## Project Structure

```
.
├── src/main/java/com/example/
│   ├── Application.java        # Entry point
│   ├── RootController.java     # Root endpoint
│   ├── HealthController.java   # Health check
│   ├── Item.java               # Entity
│   ├── ItemRepository.java     # In-memory storage
│   ├── ItemService.java        # Business logic
│   └── ItemController.java     # REST API
├── src/test/java/com/example/
│   └── ItemControllerTest.java # Integration tests
├── pom.xml
├── Dockerfile
└── docker-compose.yml
```

## License

MIT
