-- Quick script to set admin role for your user
-- Run this in MySQL after registering admin@market2u.com

USE market2u_db;

-- Set admin role
UPDATE users SET role = 'admin' WHERE email = 'admin@market2u.com';

-- Verify it worked
SELECT id, name, email, role, created_at FROM users WHERE email = 'admin@market2u.com';

-- See all users
SELECT id, name, email, role FROM users;
