# API Documentation

## Base URL
- Local: `http://localhost:8080/v1`
- Production: `https://api.lifeline-ai.example.com/v1`

## Authentication
- JWT bearer token on protected endpoints
- Public endpoints are limited to health and bootstrap metadata

## Core Endpoints

### Auth
- `GET /auth/me` - current user profile snapshot

### Users
- `GET /users/profile` - retrieve profile
- `PUT /users/profile` - update profile

### Emergencies
- `POST /emergencies` - create emergency request
- `GET /emergencies` - list user emergencies
- `GET /emergencies/{id}` - emergency details

### Chat
- `POST /chat/sessions` - start AI session
- `GET /chat/sessions` - list sessions
- `POST /chat/sessions/{id}/messages` - send message

### Hospitals
- `GET /hospitals/nearby` - discover nearby hospitals

### Notifications
- `GET /notifications` - list notification feed

## Standard Response Pattern
```json
{
	"success": true,
	"data": {},
	"message": "OK",
	"timestamp": "2026-07-23T10:00:00Z"
}
```

## Error Codes
- `400` bad request or validation failure
- `401` unauthorized or invalid token
- `403` forbidden
- `404` resource not found
- `500` unexpected server failure
