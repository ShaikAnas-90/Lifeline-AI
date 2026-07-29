# Block Diagram

```mermaid
flowchart TD
	U[User] --> M[Mobile App]
	M --> A[Auth Module]
	M --> E[Emergency Module]
	M --> C[AI Chat Module]
	M --> H[Hospital Locator Module]
	M --> P[Profile Module]

	A --> B[Backend API]
	E --> B
	C --> B
	H --> B
	P --> B

	B --> D[(Database)]
	B --> G[Gemini API]
	B --> L[Google Maps API]
	B --> N[FCM]
```
