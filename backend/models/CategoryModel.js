const db = require('../config/db');

class CategoryModel {
    static async findAll() {
        const [rows] = await db.execute('SELECT * FROM categories ORDER BY name');
        return rows;
    }

    static async findById(id) {
        const [rows] = await db.execute('SELECT * FROM categories WHERE id = ?', [id]);
        return rows[0];
    }

    static async create(category) {
        const { name, description, imageUrl } = category;
        const [result] = await db.execute(
            'INSERT INTO categories (name, description, image_url) VALUES (?, ?, ?)',
            [name, description, imageUrl]
        );
        return result.insertId;
    }

    static async update(id, category) {
        const { name, description, imageUrl } = category;
        const [result] = await db.execute(
            'UPDATE categories SET name = ?, description = ?, image_url = ? WHERE id = ?',
            [name, description, imageUrl, id]
        );
        return result.affectedRows;
    }

    static async delete(id) {
        const [result] = await db.execute('DELETE FROM categories WHERE id = ?', [id]);
        return result.affectedRows;
    }
}

module.exports = CategoryModel;
