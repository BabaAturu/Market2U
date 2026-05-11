const db = require('../config/db');

class ReviewModel {
    static async findByProductId(productId) {
        const [rows] = await db.execute(
            `SELECT r.*, u.name as user_name 
             FROM reviews r 
             JOIN users u ON r.user_id = u.id 
             WHERE r.product_id = ? 
             ORDER BY r.created_at DESC`,
            [productId]
        );
        return rows;
    }

    static async create(review) {
        const { userId, productId, rating, comment } = review;
        const [result] = await db.execute(
            'INSERT INTO reviews (user_id, product_id, rating, comment) VALUES (?, ?, ?, ?)',
            [userId, productId, rating, comment]
        );
        return result.insertId;
    }

    static async delete(reviewId) {
        const [result] = await db.execute('DELETE FROM reviews WHERE id = ?', [reviewId]);
        return result.affectedRows;
    }

    static async getAverageRating(productId) {
        const [rows] = await db.execute(
            'SELECT AVG(rating) as average FROM reviews WHERE product_id = ?',
            [productId]
        );
        return rows[0].average || 0;
    }
}

module.exports = ReviewModel;
