# Backend Layering

## Required Flow
```text
Controller
↓
DTO
↓
Mapper
↓
Service
↓
Repository
↓
Entity
```

## Responsibilities
- Controllers accept HTTP requests and return response DTOs.
- DTOs define the transport contract.
- Mappers translate between DTOs and domain or persistence models.
- Services contain orchestration and business rules.
- Repositories provide persistence access.
- Entities represent persisted domain state.

## Design Rules
- Controllers must not call repositories directly.
- Services must not leak persistence concerns into the API contract.
- Mapping should be explicit and testable.
- Each bounded context should have its own service and repository set where practical.
