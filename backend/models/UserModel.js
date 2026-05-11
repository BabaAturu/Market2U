const db = require('../config/db');

class UserModel {
    static async findByEmail(email) {
        const [rows] = await db.execute('SELECT * FROM users WHERE email = ?', [email]);
        return rows[0];
    }

    static async create(user) {
        const { name, email, password } = user;
        const [result] = await db.execute(
            'INSERT INTO users (name, email, password) VALUES (?, ?, ?)',
            [name, email, password]
        );
        return result.insertId;
    }

    static async findById(id) {
        const [rows] = await db.execute('SELECT id, name, email FROM users WHERE id = ?', [id]);
        return rows[0];
    }
}

module.exports = UserModel;
