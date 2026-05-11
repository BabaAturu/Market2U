const db = require('./config/db');

const products = [
    {
        name: "Wireless Headphones",
        description: "High-quality noise-canceling wireless headphones.",
        price: 99.99,
        image_url: "https://example.com/headphones.jpg",
        category: "Electronics"
    },
    {
        name: "Smart Watch",
        description: "Track your fitness and stay connected.",
        price: 149.50,
        image_url: "https://example.com/watch.jpg",
        category: "Electronics"
    },
    {
        name: "Running Shoes",
        description: "Lightweight and comfortable running shoes.",
        price: 79.99,
        image_url: "https://example.com/shoes.jpg",
        category: "Fashion"
    },
    {
        name: "Gaming Mouse",
        description: "Precision gaming mouse with RGB lighting.",
        price: 45.00,
        image_url: "https://example.com/mouse.jpg",
        category: "Electronics"
    },
    {
        name: "Laptop Backpack",
        description: "Durable backpack for laptops up to 15 inches.",
        price: 35.00,
        image_url: "https://example.com/backpack.jpg",
        category: "Fashion"
    }
];

const seedDatabase = async () => {
    try {
        console.log("Seeding database...");

        // Create tables if they don't exist (using the schema query logic)
        await db.query(`CREATE DATABASE IF NOT EXISTS market2u_db`);
        await db.query(`USE market2u_db`);

        await db.query(`
            CREATE TABLE IF NOT EXISTS users (
                id INT AUTO_INCREMENT PRIMARY KEY,
                name VARCHAR(255) NOT NULL,
                email VARCHAR(255) UNIQUE NOT NULL,
                password VARCHAR(255) NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        `);

        await db.query(`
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

        await db.query(`
            CREATE TABLE IF NOT EXISTS orders (
                id INT AUTO_INCREMENT PRIMARY KEY,
                user_id INT NOT NULL,
                total_amount DECIMAL(10, 2) NOT NULL,
                status ENUM('PENDING', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
            )
        `);

        // Insert products
        for (const product of products) {
            await db.execute(
                'INSERT INTO products (name, description, price, image_url, category) VALUES (?, ?, ?, ?, ?)',
                [product.name, product.description, product.price, product.image_url, product.category]
            );
        }

        console.log("Database seeded successfully!");
        process.exit(0);
    } catch (error) {
        console.error("Error seeding database:", error);
        process.exit(1);
    }
};

seedDatabase();
