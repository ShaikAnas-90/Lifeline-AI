# Architecture Diagram

```mermaid
flowchart LR
	Mobile[React Native Expo App] --> Auth[Spring Boot JWT Auth]
	Mobile --> API[Spring Boot API]
	API --> DB[(PostgreSQL)]
	API --> Gemini[Gemini API]
	API --> Maps[Google Maps API]
	API --> FCM[Firebase Cloud Messaging]
	Auth --> API
```

## Layers
- Presentation: mobile screens and navigation
- Application: use cases and orchestration
- Domain: entities and policies
- Infrastructure: persistence and external integrations
