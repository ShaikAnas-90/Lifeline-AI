# LifeLine AI Software Architecture

## 1. Architecture Goals
- Modular frontend and backend boundaries
- Clean Architecture style layering on the backend
- Clear separation of presentation, application, domain, and infrastructure concerns
- Scalable integrations for JWT auth, Gemini API, Google Maps API, and FCM
- PostgreSQL as the primary relational store

## 2. High-Level System Context
- React Native Expo mobile application
- Spring Boot REST API backend
- PostgreSQL database
- Spring Boot JWT authentication for identity and authorization
- Firebase Cloud Messaging for push notifications
- Gemini API for AI assistance
- Google Maps API for geolocation and hospital discovery

## 3. Backend Architectural Style
- Presentation layer: REST controllers and request/response contracts
- Application layer: use cases, orchestration services, validators
- Domain layer: aggregates, entities, value objects, domain rules, domain events
- Infrastructure layer: JPA repositories, external API adapters, security adapters, messaging adapters

## 4. Frontend Architectural Style
- Feature-oriented React Native modules
- Navigation separated from screen composition
- Screen to ViewModel to Service to API client flow
- Shared component library for reusable UI primitives
- Centralized theming and state management
- API client and service layer isolated from screens

## 5. Core Design Principles
- Single responsibility per module
- Dependency inversion at layer boundaries
- Interface-driven integrations
- Stateless backend controllers
- Authenticated API access using token-based identity
- Fail-safe external integration handling

## 6. Cross-Cutting Concerns
- Authentication and authorization
- Input validation
- Exception handling
- Structured logging and tracing
- API versioning
- Push notification delivery
- Rate limiting and resilience for external services
