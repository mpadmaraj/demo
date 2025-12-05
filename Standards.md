# Microservice Coding & Design Guidelines

These guidelines apply to all microservices exposing REST APIs.

The goal is to ensure:

- Consistent API design
- Clear separation of concerns
- Reusability and testability
- Production-ready quality (logging, errors, security, performance)

---

## 1. Architecture & Layering

**Pattern:** Layered / hexagonal-style architecture.

**Mandatory layers:**

- **Controller (API layer)**

  - Handles HTTP-specific concerns only.
  - Maps HTTP requests/responses to DTOs.
  - No business logic, no persistence calls directly.

- **Service (Domain/Business layer)**

  - Contains business logic and use cases.
  - Orchestrates repositories, domain services, external integrations.
  - No HTTP annotations / HTTP-specific classes.

- **Repository / DAO (Persistence layer)**

  - Handles all database access.
  - Exposes well-named methods (e.g., `findById`, `findActiveUsers`, etc.).
  - No business logic in repositories.

- **Domain Model**
  - Entities and value objects representing core concepts.
  - No framework-specific annotations if possible (clean domain), unless necessary.

**Rules:**

- Controllers → Services → Repositories (one direction).
- No circular dependencies.
- No controller calling repository directly.
- Shared utilities should live in dedicated utility/helper packages.

---

## 2. Project Structure (Example)

Adapt as needed:

```text
src/main/java/com/example/userservice/
  controller/
  service/
    impl/
  repository/
  domain/
  dto/
  config/
  exception/
  util/
  security/
src/test/java/com/example/userservice/
```
