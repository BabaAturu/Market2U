-- Migration to add role column to users table
USE market2u_db;

-- Add role column (standard syntax)
-- We use a try-catch equivalent by checking if it exists manually or just running it
-- If you get an error that it already exists, you can ignore it
ALTER TABLE users ADD COLUMN role VARCHAR(20) DEFAULT 'customer';

-- Add category_id to products
ALTER TABLE products ADD COLUMN category_id INT;

-- Verify
DESCRIBE users;
DESCRIBE products;
