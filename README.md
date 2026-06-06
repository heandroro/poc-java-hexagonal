# poc-service

> PoC de demonstração da arquitetura hexagonal com Spring Boot.

## Project Profile

| Item | Value |
| --- | --- |
| Namespace | `com.ysl.poc` |
| App Type | `API` |
| API Protocol | `REST` |
| Database | `PostgreSQL` |
| Cache | `none` |
| HTTP Client | `none` |
| Java | `21` |

## Enabled Modules

- `core` — regras de negócio (framework-agnostic)
- `infra-api` — adapter REST inbound (Spring Web MVC)
- `infra-postgres` — adapter JPA/PostgreSQL outbound
- `application` — bootstrapper Spring Boot

## Architecture

This project follows **Hexagonal Architecture** (Ports & Adapters), structured as a Maven
multi-module project with strict layer isolation.

```text
poc-service/
├── core/                  # Business rules — zero framework dependencies
├── infra-api/             # Inbound REST adapter
├── infra-postgres/        # Outbound persistence adapter
└── application/           # Spring Boot entry point + wiring
```

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 3.5.0 |
| Build | Maven (multi-module) |
| Database | PostgreSQL 16 (JPA/Hibernate) |
| Bean Mapping | MapStruct 1.6.3 |
| Testing | JUnit 5, Instancio, AssertJ |

## Running Locally

### Prerequisites
- Java 21+
- Maven 3.9+
- Docker & Docker Compose

### Start infrastructure

```bash
docker compose up -d postgres
```

### Run application

```bash
./mvnw spring-boot:run -pl application
```

### Validate build

```bash
mvn clean compile
mvn test
mvn package
```

## Runtime Configuration

| Variable | Required | Description |
| --- | --- | --- |
| `DB_USERNAME` | No | PostgreSQL user (default: `postgres`) |
| `DB_PASSWORD` | No | PostgreSQL password (default: `postgres`) |

## Module Dependency Graph

```text
application
  └── infra-api      → core
  └── infra-postgres → core
```

## Key Conventions

- **`core`** must never import Spring, JPA, Kafka, or any infrastructure framework.
- Use `@Named` (jakarta.inject) instead of `@Component` or `@Service` in `core`.
- Inbound adapters depend on `core` ports only.
- Outbound adapters implement `core` port interfaces.
- MapStruct mappers use `componentModel = "spring"` in all `infra-*` modules.
- Lombok is allowed only in `infra-postgres`.

## Next Steps

1. Revisar os arquivos gerados e ajustar configurações.
2. Subir infraestrutura local: `docker compose up -d postgres`.
3. Criar as tabelas do banco (Flyway ou DDL manual) conforme `UserEntity`.
4. Executar `mvn clean compile`, `mvn test` e `mvn package`.
5. Se tudo estiver ok, considerar commit e push.

## Generated From

This project was scaffolded from [java-hexagonal-template](https://github.com/heandroro/java-hexagonal-template)
using the [apm-gerador-template](https://github.com/heandroro/apm-gerador-template) APM package.

Official APM reference: [microsoft.github.io/apm](https://microsoft.github.io/apm/)
