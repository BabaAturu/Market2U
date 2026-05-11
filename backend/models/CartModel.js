const db = require('../config/db');

class CartModel {
    static async findByUserId(userId) {
        const [rows] = await db.execute(
            `SELECT c.*, p.name, p.price, p.image_url 
             FROM cart c 
             JOIN products p ON c.product_id = p.id 
             WHERE c.user_id = ?`,
            [userId]
        );
        return rows;
    }

    static async addItem(userId, productId, quantity) {
        const [result] = await db.execute(
            'INSERT INTO cart (user_id, product_id, quantity) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE quantity = quantity + ?',
            [userId, productId, quantity, quantity]
        );
        return result.insertId;
    }

    static async updateItem(cartId, quantity) {
        const [result] = await db.execute(
            'UPDATE cart SET quantity = ? WHERE id = ?',
            [quantity, cartId]
        );
        return result.affectedRows;
    }

    static async removeItem(cartId) {
        const [result] = await db.execute('DELETE FROM cart WHERE id = ?', [cartId]);
        return result.affectedRows;
    }

    static async clearCart(userId) {
        const [result] = await db.execute('DELETE FROM cart WHERE user_id = ?', [userId]);
        return result.affectedRows;
    }
}

module.exports = CartModel;
