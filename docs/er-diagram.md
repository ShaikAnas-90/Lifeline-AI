# ER Diagram

```mermaid
erDiagram
	USERS ||--o{ EMERGENCY_REQUESTS : creates
	USERS ||--o{ CHAT_SESSIONS : starts
	CHAT_SESSIONS ||--o{ CHAT_MESSAGES : contains
	USERS ||--o{ USER_NOTIFICATIONS : receives
	USERS ||--o{ SAVED_HOSPITALS : saves
	HOSPITALS ||--o{ SAVED_HOSPITALS : referenced_by
	HOSPITALS ||--o{ HOSPITAL_SERVICE_AREAS : serves
	USERS ||--o{ USER_DEVICES : owns
	USERS ||--o{ USER_ROLES : assigned
	ROLES ||--o{ USER_ROLES : maps
	EMERGENCY_REQUESTS ||--o{ EMERGENCY_EVENTS : logs
	EMERGENCY_REQUESTS ||--o{ EMERGENCY_ALERTS : triggers
```

Key entities:
- `USERS`: Firebase-linked user profile
- `ROLES`: authorization roles
- `HOSPITALS`: mapped medical facilities
- `EMERGENCY_REQUESTS`: urgent help cases
- `CHAT_SESSIONS` and `CHAT_MESSAGES`: AI conversation history
- `USER_NOTIFICATIONS`: in-app and push notifications
