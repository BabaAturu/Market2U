const db = require('../config/db');

class ProductModel {
    static async findAll() {
        const [rows] = await db.execute('SELECT * FROM products');
        return rows;
    }

    static async findById(id) {
        const [rows] = await db.execute('SELECT * FROM products WHERE id = ?', [id]);
        return rows[0];
    }

    static async create(product) {
        const { name, description, price, imageUrl, category } = product;
        const [result] = await db.execute(
            'INSERT INTO products (name, description, price, image_url, category) VALUES (?, ?, ?, ?, ?)',
            [name, description, price, imageUrl, category]
        );
        return result.insertId;
    }
}

module.exports = ProductModel;
