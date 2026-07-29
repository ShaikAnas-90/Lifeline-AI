# Use Case Diagram

```mermaid
flowchart LR
	User((User))
	Admin((Admin))

	UC1[Register / Sign In]
	UC2[Edit Profile]
	UC3[Request Emergency Help]
	UC4[Chat with AI Assistant]
	UC5[Find Nearby Hospitals]
	UC6[Receive Notifications]
	UC7[Manage System Data]

	User --> UC1
	User --> UC2
	User --> UC3
	User --> UC4
	User --> UC5
	User --> UC6
	Admin --> UC7
```
