# Security Architecture

## Authentication
- Spring Boot JWT as the primary authentication mechanism
- Access and refresh token flow controlled by the backend
- Login and registration are handled by backend authentication endpoints
- Token validation is performed by a backend security filter on protected requests

## Authorization
- Role-based access control for user, admin, and support workflows
- Route-level security on backend endpoints
- Feature-level checks in the mobile app for privileged actions

## API Security
- HTTPS only
- Token validation middleware on backend
- Input validation and request sanitization
- CORS policy restricted to trusted origins during web or testing workflows
- Rate limiting for AI and map-related endpoints

## Secrets Management
- Environment variables for API keys and service credentials
- No secrets committed to source control
- Separate configuration for development, staging, and production

## External Integrations
- Gemini API key stored server-side only
- Google Maps API key restricted by package/signature and domain policy
- FCM service credentials stored in backend secret configuration

## Threat Controls
- Short-lived tokens
- Centralized exception handling
- Audit logging for emergency and admin actions
- Least-privilege database access
