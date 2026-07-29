# Sequence Diagram

## Emergency Help Request
```mermaid
sequenceDiagram
	autonumber
	actor User
	participant App as Expo App
	participant Auth as Spring Boot JWT Auth
	participant API as Spring Boot API
	participant AI as Gemini API
	participant Maps as Google Maps API
	participant DB as PostgreSQL
	participant FCM as Firebase Cloud Messaging

	User->>App: Trigger emergency help
	App->>Auth: Validate JWT session
	Auth-->>App: Identity token
	App->>API: Submit emergency request with token
	API->>API: Verify token and validate payload
	API->>DB: Load user profile and emergency history
	API->>AI: Request first-response guidance
	AI-->>API: Triage guidance
	API->>Maps: Fetch nearby hospitals
	Maps-->>API: Hospital candidates
	API->>FCM: Notify saved contacts or responders
	FCM-->>API: Delivery status
	API-->>App: Aggregated emergency response
	App-->>User: Show guidance and hospital list
```
