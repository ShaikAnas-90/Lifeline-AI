# Database Design

## Entities
- users
- medical_profiles
- emergency_contacts
- emergency_events
- emergency_categories
- emergency_protocols
- emergency_conversations
- emergency_locations
- hospitals
- notification_logs
- audit_logs
- system_settings
- roles
- user_roles

## Relationships
- One user has one medical profile and many emergency contacts.
- One user can create many emergency events and emergency conversations.
- One emergency category can map to many protocols.
- One emergency event can reference one or more locations and one selected protocol.
- Hospitals are linked to emergency events through routing and recommendation data.
- Notifications and audit logs are attached to user or system actions.

## Constraints
- UUID primary keys
- Unique email and username or phone-based login identifier on users
- Join tables enforce many-to-many associations
- Cascading deletes on dependent records

## Indexing Strategy
- `users(email)`
- `users(phone_number)`
- `hospitals(city, state)`
- `emergency_events(user_id)`
- `emergency_conversations(user_id)`
- `emergency_protocols(category_id)`

## Sample Data
- Seed roles: `USER`, `ADMIN`, `SUPPORT`
- Seed a few hospitals per city for local testing
- Seed one demo user and one emergency request for validation
