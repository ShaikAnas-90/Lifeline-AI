# LifeLine AI Domain Model

## 1. Domain Vision
LifeLine AI is an emergency-assistance and preparedness platform. The domain model is centered on emergency handling, medical context, AI-assisted protocol guidance, location intelligence, and notification delivery. Authentication and user profile management support the core emergency workflows.

## 2. Bounded Contexts

### 2.1 Authentication Context
Handles identity, login, registration, JWT issuance, role assignment, and session lifecycle.

### 2.2 User Context
Manages profile data, medical history, preferences, settings, and emergency readiness scoring inputs.

### 2.3 Emergency Context
Owns emergency creation, categorization, severity assessment, status progression, timelines, protocol execution, and outcomes.

### 2.4 AI Assistance Context
Orchestrates prompt building, emergency classification, protocol selection, response generation, conversation memory, and safety validation.

### 2.5 Location Context
Handles GPS capture, map lookup, hospital discovery, and ambulance routing support.

### 2.6 Notification Context
Handles push notifications, emergency contacts, SMS escalation, email hooks for the future, and delivery logging.

## 3. Aggregates

### 3.1 User Aggregate
- Root: User
- Invariants: unique identity, valid contact data, consistent preferences, readiness score availability
- Owned objects: MedicalProfile, UserPreference, EmergencyContact

### 3.2 Emergency Aggregate
- Root: Emergency
- Invariants: every emergency must have a category, severity, status, and timeline
- Owned objects: EmergencyType, EmergencySeverity, EmergencyStatus, EmergencyTimeline, EmergencyProtocol, EmergencyOutcome

### 3.3 EmergencyConversation Aggregate
- Root: EmergencyConversation
- Invariants: tied to one emergency or one user support session, ordered messages, safety-reviewed outputs
- Owned objects: ConversationMessage, ConversationMemorySnapshot

### 3.4 Hospital Aggregate
- Root: Hospital
- Invariants: valid location coordinates, discoverable service area, contact and routing data
- Owned objects: ServiceArea, RoutingHint

### 3.5 Notification Aggregate
- Root: NotificationLog
- Invariants: delivery channel, target recipient, status, timestamp
- Owned objects: NotificationTarget, NotificationDeliveryAttempt

### 3.6 Audit Aggregate
- Root: AuditLog
- Invariants: immutable record of critical system actions

## 4. Entities
- User
- MedicalProfile
- EmergencyContact
- Emergency
- EmergencyCategory
- EmergencyType
- EmergencySeverity
- EmergencyStatus
- EmergencyTimeline
- EmergencyProtocol
- EmergencyOutcome
- EmergencyConversation
- EmergencyLocation
- Hospital
- NotificationLog
- AuditLog
- SystemSettings
- Role
- Session
- ConversationMessage
- ProtocolStep
- SafetyCheckResult

## 5. Value Objects
- EmailAddress
- PhoneNumber
- FirebaseUid
- JwtToken
- BloodGroup
- GeoCoordinate
- Address
- EmergencyScore
- SeverityScore
- ConfidenceScore
- ProtocolCode
- NotificationChannel
- MedicalDisclaimer

## 6. Domain Services
- AuthenticationService
- SessionService
- EmergencyAnalyzer
- EmergencyReadinessScorer
- ProtocolEngine
- PromptBuilder
- EmergencyClassifier
- ResponseGenerator
- SafetyValidator
- HospitalDiscoveryService
- AmbulanceRoutingService
- NotificationOrchestrator
- AuditTrailService

## 7. Repositories
- UserRepository
- MedicalProfileRepository
- EmergencyRepository
- EmergencyCategoryRepository
- EmergencyProtocolRepository
- EmergencyConversationRepository
- EmergencyLocationRepository
- HospitalRepository
- NotificationLogRepository
- AuditLogRepository
- SystemSettingsRepository
- RoleRepository

## 8. Domain Events
- UserRegistered
- ProfileCompleted
- EmergencyCreated
- EmergencySeverityEscalated
- ProtocolSelected
- SafetyValidationFailed
- HospitalRecommended
- NotificationDelivered
- EmergencyResolved

## 9. Domain Rules
- An emergency cannot exist without a category and severity.
- Every AI response must pass through a safety validator.
- Protocols should be selected from verified content before Gemini is asked to explain or summarize them.
- Emergency readiness scores should be derived from profile completeness and contact availability.
- Audit records must be immutable.

## 10. Anti-Corruption Boundaries
- Gemini is used as a controlled language component, not as the source of truth for protocol logic.
- Google Maps is used for location intelligence, not business decisions.
- Firebase Cloud Messaging is used for delivery, not notification persistence.
- External services are isolated behind application interfaces.
