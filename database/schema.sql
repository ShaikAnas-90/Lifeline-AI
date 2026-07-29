-- LifeLine AI PostgreSQL schema

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE roles (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	name VARCHAR(50) NOT NULL UNIQUE,
	description VARCHAR(255),
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE users (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	full_name VARCHAR(150) NOT NULL,
	email VARCHAR(255) NOT NULL UNIQUE,
	phone_number VARCHAR(30) UNIQUE,
	password_hash VARCHAR(255) NOT NULL,
	status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
	last_login_at TIMESTAMPTZ,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE user_roles (
	user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	role_id UUID NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
	assigned_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	PRIMARY KEY (user_id, role_id)
);

CREATE TABLE system_settings (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	setting_key VARCHAR(150) NOT NULL UNIQUE,
	setting_value TEXT NOT NULL,
	description TEXT,
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE medical_profiles (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	user_id UUID NOT NULL UNIQUE REFERENCES users(id) ON DELETE CASCADE,
	blood_group VARCHAR(10),
	allergies TEXT,
	medications TEXT,
	chronic_conditions TEXT,
	height_cm NUMERIC(5, 2),
	weight_kg NUMERIC(5, 2),
	emergency_readiness_score INTEGER NOT NULL DEFAULT 0,
	notes TEXT,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_contacts (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	full_name VARCHAR(150) NOT NULL,
	phone_number VARCHAR(30) NOT NULL,
	relationship VARCHAR(80),
	priority_order INTEGER NOT NULL DEFAULT 1,
	is_primary BOOLEAN NOT NULL DEFAULT FALSE,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_categories (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	code VARCHAR(50) NOT NULL UNIQUE,
	name VARCHAR(150) NOT NULL,
	description TEXT,
	is_active BOOLEAN NOT NULL DEFAULT TRUE,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_protocols (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	category_id UUID NOT NULL REFERENCES emergency_categories(id) ON DELETE RESTRICT,
	code VARCHAR(50) NOT NULL UNIQUE,
	title VARCHAR(200) NOT NULL,
	protocol_version VARCHAR(20) NOT NULL DEFAULT '1.0',
	severity_rank INTEGER NOT NULL,
	triage_summary TEXT NOT NULL,
	response_instructions TEXT NOT NULL,
	doctor_recommendation_threshold INTEGER NOT NULL DEFAULT 80,
	is_verified BOOLEAN NOT NULL DEFAULT TRUE,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE hospitals (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	name VARCHAR(200) NOT NULL,
	address TEXT NOT NULL,
	city VARCHAR(100) NOT NULL,
	state VARCHAR(100),
	phone_number VARCHAR(30),
	email VARCHAR(255),
	latitude NUMERIC(10, 7) NOT NULL,
	longitude NUMERIC(10, 7) NOT NULL,
	specialization VARCHAR(255),
	emergency_ready BOOLEAN NOT NULL DEFAULT TRUE,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_events (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	category_id UUID NOT NULL REFERENCES emergency_categories(id) ON DELETE RESTRICT,
	protocol_id UUID REFERENCES emergency_protocols(id) ON DELETE SET NULL,
	severity_level VARCHAR(30) NOT NULL,
	status VARCHAR(30) NOT NULL DEFAULT 'OPEN',
	confidence_score INTEGER,
	emergency_readiness_score INTEGER NOT NULL DEFAULT 0,
	summary TEXT,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_locations (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	emergency_event_id UUID NOT NULL REFERENCES emergency_events(id) ON DELETE CASCADE,
	location_label VARCHAR(150),
	address TEXT,
	latitude NUMERIC(10, 7),
	longitude NUMERIC(10, 7),
	source VARCHAR(50) NOT NULL DEFAULT 'GPS',
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE emergency_conversations (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
	emergency_event_id UUID REFERENCES emergency_events(id) ON DELETE SET NULL,
	conversation_type VARCHAR(50) NOT NULL DEFAULT 'EMERGENCY',
	status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
	memory_summary TEXT,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE conversation_messages (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	emergency_conversation_id UUID NOT NULL REFERENCES emergency_conversations(id) ON DELETE CASCADE,
	sender_type VARCHAR(30) NOT NULL,
	message_text TEXT NOT NULL,
	safety_score INTEGER,
	protocol_reference VARCHAR(100),
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE notification_logs (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	user_id UUID REFERENCES users(id) ON DELETE SET NULL,
	emergency_event_id UUID REFERENCES emergency_events(id) ON DELETE SET NULL,
	channel VARCHAR(30) NOT NULL,
	title VARCHAR(200) NOT NULL,
	body TEXT NOT NULL,
	delivery_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
	delivered_at TIMESTAMPTZ,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE audit_logs (
	id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
	actor_user_id UUID REFERENCES users(id) ON DELETE SET NULL,
	entity_type VARCHAR(100) NOT NULL,
	entity_id UUID,
	action VARCHAR(100) NOT NULL,
	details_json JSONB,
	created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_phone_number ON users(phone_number);
CREATE INDEX idx_medical_profiles_user_id ON medical_profiles(user_id);
CREATE INDEX idx_emergency_contacts_user_id ON emergency_contacts(user_id);
CREATE INDEX idx_emergency_protocols_category_id ON emergency_protocols(category_id);
CREATE INDEX idx_emergency_events_user_id ON emergency_events(user_id);
CREATE INDEX idx_emergency_events_status ON emergency_events(status);
CREATE INDEX idx_emergency_locations_event_id ON emergency_locations(emergency_event_id);
CREATE INDEX idx_emergency_conversations_user_id ON emergency_conversations(user_id);
CREATE INDEX idx_notification_logs_user_id ON notification_logs(user_id);
CREATE INDEX idx_audit_logs_actor_user_id ON audit_logs(actor_user_id);
-- CREATE TABLE hospitals (...);
