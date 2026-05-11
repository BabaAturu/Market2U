require('dotenv').config();

module.exports = {
    port: process.env.PORT || 3000,
    db: {
        host: process.env.DB_HOST || 'localhost',
        user: process.env.DB_USER || 'root',
        password: process.env.DB_PASSWORD || '',
        name: process.env.DB_NAME || 'market2u_db'
    },
    jwtSecret: process.env.JWT_SECRET || 'your_super_secret_key_change_this'
};
