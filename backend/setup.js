const mysql = require('mysql2/promise');
require('dotenv').config();

const dbConfig = {
    host: process.env.DB_HOST || 'localhost',
    user: process.env.DB_USER || 'root',
    password: process.env.DB_PASSWORD || ''
};

const setupDatabase = async () => {
    let connection;
    try {
        // 1. Connect to MySQL server (without selecting a database)
        console.log("Connecting to MySQL server...");
        connection = await mysql.createConnection(dbConfig);

        // 2. Create the database
        console.log("Creating database 'market2u_db' if it doesn't exist...");
        await connection.query(`CREATE DATABASE IF NOT EXISTS market2u_db`);

        // 3. Switch to the database
        console.log("Switching to 'market2u_db'...");
        await connection.changeUser({ database: 'market2u_db' });

        // 4. Create Tables
        console.log("Creating tables...");

        await connection.query(`
            CREATE TABLE IF NOT EXISTS users (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                email VARCHAR(255) UNIQUE NOT NULL,
                password VARCHAR(255) NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        `);

        await connection.query(`
            CREATE TABLE IF NOT EXISTS products (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                description TEXT,
                price DECIMAL(10, 2) NOT NULL,
                image_url VARCHAR(255),
                category VARCHAR(100),
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        `);

        await connection.query(`
            CREATE TABLE IF NOT EXISTS orders (
                id INT AUTO_INCREMENT PRIMARY KEY,
                user_id INT NOT NULL,
                total_amount DECIMAL(10, 2) NOT NULL,
                status ENUM('PENDING', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
            )
        `);

        // 5. Seed Initial Data
        console.log("Seeding product data...");
        const baseUrl = "http://192.168.137.1:3000"; // Replace with your computer's IP
        const products = [
            {
                name: "Wireless Headphones",
                description: "High-quality noise-canceling wireless headphones.",
                price: 99.99,
                image_url: `${baseUrl}/public/images/headphones.jpg`,
                category: "Electronics"
            },
            {
                name: "Smart Watch",
                description: "Track your fitness and stay connected.",
                price: 149.50,
                image_url: `${baseUrl}/public/images/watch.jpg`,
                category: "Electronics"
            },
            {
                name: "Running Shoes",
                description: "Lightweight and comfortable running shoes.",
                price: 79.99,
                image_url: `${baseUrl}/public/images/shoes.jpg`,
                category: "Fashion"
            },
            {
                name: "Gaming Mouse",
                description: "Precision gaming mouse with RGB lighting.",
                price: 45.00,
                image_url: `${baseUrl}/public/images/mouse.jpg`,
                category: "Electronics"
            },
            {
                name: "Laptop Backpack",
                description: "Durable backpack for laptops up to 15 inches.",
                price: 35.00,
                image_url: `${baseUrl}/public/images/backpack.jpg`,
                category: "Fashion"
            }
        ];

        for (const product of products) {
            // Update existing or insert new
            const [rows] = await connection.query('SELECT id FROM products WHERE name = ?', [product.name]);
            if (rows.length > 0) {
                await connection.execute(
                    'UPDATE products SET image_url = ?, description = ?, price = ?, category = ? WHERE id = ?',
                    [product.image_url, product.description, product.price, product.category, rows[0].id]
                );
            } else {
                await connection.execute(
                    'INSERT INTO products (name, description, price, image_url, category) VALUES (?, ?, ?, ?, ?)',
                    [product.name, product.description, product.price, product.image_url, product.category]
                );
            }
        }

        console.log("✅ Database setup and seeding completed successfully!");

    } catch (error) {
        console.error("❌ Error setting up database:", error);
    } finally {
        if (connection) {
            await connection.end();
        }
    }
};

setupDatabase();
