# Backend

Spring Boot service scaffold for LifeLine AI.

## Architecture

- `controller` for REST entry points
- `dto` for request and response contracts
- `mapper` for DTO and entity transformation
- `service` for application orchestration
- `model` for domain and persistence entities
- `repository` for database access
- `config` for framework configuration
- `security` for auth and authorization helpers
- `exception` for centralized error handling

## Design Rules
- Controllers should be thin.
- Controllers should only talk to DTOs and services.
- Mapping should stay explicit and testable.
- Services should contain orchestration, not transport logic.
- External APIs should be isolated behind integration adapters.
- Domain rules should not depend on web or persistence frameworks.
