# Spring AI MCP Server

A **Model Context Protocol (MCP) server** built with Spring AI that exposes Product CRUD operations as MCP tools for AI assistants/LLMs, alongside a traditional REST API.

## Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java |
| Framework | Spring Boot 3.5.4 |
| AI Integration | Spring AI 1.0.3 (MCP Server WebMVC) |
| Database | PostgreSQL 16 |
| Persistence | Spring Data JPA / Hibernate |
| Security | Spring Security (HTTP Basic Auth) |
| Build Tool | Gradle 9.2.0 |

## Project Structure

```
src/main/java/org/pkm/
├── McpServerApplication.java          # Entry point
├── config/SecurityConfig.java         # Security configuration
├── entity/Product.java                # JPA entity
├── mcp/ProductTools2.java             # MCP tool definitions
├── repository/ProductRepository.java  # Data repository
├── service/ProductService.java        # Business logic
└── web/ProductController.java         # REST controller
```

## Prerequisites

- Java (JDK 25+)
- Docker & Docker Compose

## Getting Started

### 1. Start PostgreSQL

```bash
docker compose up -d
```

This starts PostgreSQL 16 on port **5422** (database: `springai`, user: `postgres`, password: `postgres`).

### 2. Build & Run

```bash
./gradlew bootRun
```

Or build the JAR and run it:

```bash
./gradlew build
java -jar build/libs/Spring-AI-MCP-Server-1.0-SNAPSHOT.jar
```

The application runs on port **8090**.

## MCP Tools

The following tools are exposed via the MCP protocol for AI client consumption:

| Tool | Description | Parameters |
|------|-------------|------------|
| `create_product` | Create a new product | `name` (required), `description` (optional), `price` (required) |
| `list_products` | List all products | None |
| `get_product` | Get a product by ID | `id` (required) |
| `update_product` | Update an existing product | `id` (required), `name`, `description`, `price` (optional) |
| `delete_product` | Delete a product by ID | `id` (required) |

MCP endpoints:
- **SSE:** `http://localhost:8090/sse`
- **MCP:** `http://localhost:8090/mcp/**`

## REST API

| Method | Endpoint | Description | Status |
|--------|----------|-------------|--------|
| `POST` | `/api/products` | Create a product | 201 |
| `GET` | `/api/products` | List all products | 200 |
| `GET` | `/api/products/{id}` | Get product by ID | 200 |
| `PUT` | `/api/products/{id}` | Update a product | 200 |
| `DELETE` | `/api/products/{id}` | Delete a product | 204 |

## Security

- **HTTP Basic Auth** is enabled for all endpoints except MCP (`/sse`, `/mcp/**`).
- Default credentials: `admin` / `admin123`
- CSRF is disabled; sessions are stateless.

## Configuration

Key settings in `application.yml`:

```yaml
server:
  port: 8090

spring:
  datasource:
    url: jdbc:postgresql://localhost:5422/springai
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: update
```

MCP server metadata:

```yaml
spring:
  ai:
    mcp:
      server:
        name: spring-ai-mcp-server
        version: 1.0.0
```

## License

This project does not currently include a license.
