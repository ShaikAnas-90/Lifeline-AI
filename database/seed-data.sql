-- LifeLine AI sample data template

INSERT INTO roles (name, description) VALUES
('USER', 'Standard application user'),
('ADMIN', 'Administrative operator'),
('SUPPORT', 'Support and emergency operations user')
ON CONFLICT (name) DO NOTHING;

-- Seed demo users, categories, protocols, hospitals, and emergency records after backend entities are finalized.
