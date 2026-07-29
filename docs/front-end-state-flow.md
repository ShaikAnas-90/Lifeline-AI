# Frontend State Flow

## Layered Flow
```text
Screen
↓
ViewModel (custom hook)
↓
Service
↓
API Client
↓
Backend
```

## State Buckets
- Auth state
- User profile state
- Emergency readiness state
- Emergency timeline state
- AI conversation state
- Location state
- Notification state
- Settings state

## ViewModel Responsibilities
- Compose data from services
- Transform API responses for the screen
- Keep UI-specific loading and error state local
- Trigger actions without exposing transport details

## Service Responsibilities
- Call backend endpoints
- Handle token attachment
- Normalize responses
- Convert failures into typed errors
