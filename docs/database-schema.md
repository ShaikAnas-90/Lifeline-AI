# Database Schema

The canonical SQL schema lives in [database/schema.sql](../database/schema.sql).

## Schema Scope
- Authentication identity mapping
- User profile and roles
- Device and notification tokens
- Hospitals and saved hospitals
- Chat sessions and messages
- Emergency requests, events, and alerts

## Design Notes
- UUID primary keys for distributed safety
- Foreign keys for all relational integrity
- JSONB for extensible AI metadata
- Indexed lookup fields for email, Firebase UID, and proximity queries
