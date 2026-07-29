# Deployment Diagram

```mermaid
flowchart LR
	User[End User Mobile Device] --> Expo[Expo Runtime]
	Expo --> API[Spring Boot Backend]
	API --> DB[(PostgreSQL)]
	API --> Firebase[Firebase Services]
	API --> Google[Google Maps API]
	API --> Gemini[Gemini API]
```

## Deployment Targets
- Mobile app published through Expo build pipeline
- Backend deployed to container or VM environment
- PostgreSQL hosted on managed database service
- Firebase and Google APIs configured with environment-specific credentials
