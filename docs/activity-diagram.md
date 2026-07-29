# Activity Diagram

```mermaid
flowchart TD
	Start([Start]) --> Auth{User authenticated?}
	Auth -- No --> SignIn[Sign in with Firebase]
	SignIn --> Token[Receive token]
	Auth -- Yes --> Home[Open home dashboard]
	Token --> Home
	Home --> Action{Select action}
	Action --> Chat[Open AI chat]
	Action --> Emergency[Trigger emergency]
	Action --> Hospitals[Search nearby hospitals]
	Emergency --> Locate[Capture location]
	Locate --> Api[Send request to backend]
	Api --> Response[Receive guidance and alerts]
	Response --> End([End])
```
