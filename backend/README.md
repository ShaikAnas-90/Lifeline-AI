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

## Environment & Run

- **Required env vars:**
	- `DATABASE_URL` - JDBC URL for Postgres (e.g. `jdbc:postgresql://localhost:5432/lifeline_ai`).
	- `DATABASE_USER` - DB user (default `postgres`).
	- `DATABASE_PASSWORD` - DB password (no default — set in your environment).
	- `JWT_SECRET` - Base64-encoded JWT signing secret (override development default).

- **Optional AI provider:**
	- `AI_PROVIDER` - `demo` (default) or `http` to use external AI provider.
	- `AI_BASE_URL` - Base URL for external AI provider when `AI_PROVIDER=http`.
	- `AI_API_KEY` - API key for external AI provider (if required).

- **Build and run:**
	- Build: `mvn -DskipTests package` from the `backend` folder.
	- Run: `java -jar target/backend-1.0.0.jar` (ensure env vars are set beforehand).

Note: Do not commit secrets. In CI/production set env vars securely (secrets manager).
