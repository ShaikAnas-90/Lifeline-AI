# Application State Architecture

## State Domains
- Auth state
- User profile state
- Hospital discovery state
- Emergency state
- AI chat session state
- Notifications state
- Settings state

## State Strategy
- Server state managed through dedicated API services and query caching
- Local UI state managed inside feature screens or small component scopes
- Persistent app preferences stored securely on-device
- Auth tokens sourced from Spring Boot JWT login and refreshed through backend auth endpoints

## Data Flow
1. User signs in through the backend authentication flow.
2. Frontend receives access and refresh tokens.
3. Access token is attached to backend API requests.
4. Backend validates the token and loads user domain data.
5. Feature modules update their local or cached state from API responses.
6. Push notifications update the notification state and route users to relevant screens.

## Suggested Stores
- Auth store
- Profile store
- Emergency store
- Chat store
- Maps store
- Notifications store

## State Boundaries
- Screens should not talk directly to the database or external APIs.
- Feature services own remote calls and mapping.
- Shared state should be minimal and explicit.
