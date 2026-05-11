-- Simple SQL script to create test users with roles
-- Note: You need to register these users through the app first, then run this to assign roles

-- After registering users through the app with these emails:
-- admin@market2u.com (password: admin123)
-- seller@market2u.com (password: seller123)
-- customer@market2u.com (password: customer123)

-- Run these commands to assign roles:

UPDATE users SET role = 'admin' WHERE email = 'admin@market2u.com';
UPDATE users SET role = 'seller' WHERE email = 'seller@market2u.com';
UPDATE users SET role = 'customer' WHERE email = 'customer@market2u.com';

-- Verify the roles
SELECT id, name, email, role, created_at FROM users;
