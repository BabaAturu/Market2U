const db = require('../config/db');

class PaymentModel {
    static async create(payment) {
        const { orderId, amount, method, status } = payment;
        const [result] = await db.execute(
            'INSERT INTO payments (order_id, amount, method, status) VALUES (?, ?, ?, ?)',
            [orderId, amount, method, status]
        );
        return result.insertId;
    }

    static async updateStatus(paymentId, status, transactionId = null) {
        const [result] = await db.execute(
            'UPDATE payments SET status = ?, transaction_id = ? WHERE id = ?',
            [status, transactionId, paymentId]
        );
        return result.affectedRows;
    }

    static async findById(paymentId) {
        const [rows] = await db.execute('SELECT * FROM payments WHERE id = ?', [paymentId]);
        return rows[0];
    }

    static async findByOrderId(orderId) {
        const [rows] = await db.execute('SELECT * FROM payments WHERE order_id = ?', [orderId]);
        return rows[0];
    }

    static async findByUserId(userId) {
        const [rows] = await db.execute(
            `SELECT p.* FROM payments p 
             JOIN orders o ON p.order_id = o.id 
             WHERE o.user_id = ? 
             ORDER BY p.created_at DESC`,
            [userId]
        );
        return rows;
    }
}

module.exports = PaymentModel;
