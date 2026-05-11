// Script to create test users with proper password hashing
const bcrypt = require('bcryptjs');
const mysql = require('mysql2/promise');
require('dotenv').config();

async function createTestUsers() {
    try {
        // Create database connection
        const connection = await mysql.createConnection({
            host: process.env.DB_HOST || 'localhost',
            user: process.env.DB_USER || 'root',
            password: process.env.DB_PASSWORD || '',
            database: process.env.DB_NAME || 'market2u_db'
        });

        console.log('Connected to database...');

        // Hash passwords
        const adminPassword = await bcrypt.hash('admin123', 10);
        const sellerPassword = await bcrypt.hash('seller123', 10);
        const customerPassword = await bcrypt.hash('customer123', 10);

        console.log('Passwords hashed...');

        // Create Admin User
        const [adminResult] = await connection.execute(
            `INSERT INTO users (name, email, password, role, created_at) 
             VALUES (?, ?, ?, ?, NOW())
             ON DUPLICATE KEY UPDATE 
             password = VALUES(password), 
             role = VALUES(role)`,
            ['Admin User', 'admin@market2u.com', adminPassword, 'admin']
        );
        console.log('✓ Admin user created/updated: admin@market2u.com / admin123');

        // Create Seller User
        const [sellerResult] = await connection.execute(
            `INSERT INTO users (name, email, password, role, created_at) 
             VALUES (?, ?, ?, ?, NOW())
             ON DUPLICATE KEY UPDATE 
             password = VALUES(password), 
             role = VALUES(role)`,
            ['Seller User', 'seller@market2u.com', sellerPassword, 'seller']
        );
        console.log('✓ Seller user created/updated: seller@market2u.com / seller123');

        // Create Customer User
        const [customerResult] = await connection.execute(
            `INSERT INTO users (name, email, password, role, created_at) 
             VALUES (?, ?, ?, ?, NOW())
             ON DUPLICATE KEY UPDATE 
             password = VALUES(password), 
             role = VALUES(role)`,
            ['Customer User', 'customer@market2u.com', customerPassword, 'customer']
        );
        console.log('✓ Customer user created/updated: customer@market2u.com / customer123');

        // Display all users
        const [users] = await connection.execute(
            'SELECT id, name, email, role, created_at FROM users'
        );

        console.log('\n📋 All Users:');
        console.table(users);

        await connection.end();
        console.log('\n✅ Test users created successfully!');
        console.log('\n🔐 Login Credentials:');
        console.log('Admin:    admin@market2u.com / admin123');
        console.log('Seller:   seller@market2u.com / seller123');
        console.log('Customer: customer@market2u.com / customer123');

    } catch (error) {
        console.error('❌ Error creating test users:', error.message);
        process.exit(1);
    }
}

createTestUsers();
