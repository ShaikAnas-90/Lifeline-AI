# Class Diagram

```mermaid
classDiagram
	class User {
		+UUID id
		+String firebaseUid
		+String fullName
		+String email
		+String status
	}

	class Hospital {
		+UUID id
		+String name
		+String city
		+double latitude
		+double longitude
	}

	class EmergencyRequest {
		+UUID id
		+String requestType
		+String severity
		+String status
	}

	class ChatSession {
		+UUID id
		+String sessionType
		+String status
	}

	class ChatMessage {
		+UUID id
		+String senderType
		+String messageText
	}

	User "1" --> "many" EmergencyRequest
	User "1" --> "many" ChatSession
	ChatSession "1" --> "many" ChatMessage
	Hospital "many" --> "many" User
```
