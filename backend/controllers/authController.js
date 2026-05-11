const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const UserModel = require('../models/UserModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const register = async (req, res) => {
    try {
        const { name, email, password } = req.body;

        const existingUser = await UserModel.findByEmail(email);
        if (existingUser) {
            return errorResponse(res, 'Email already exists', 400);
        }

        const hashedPassword = await bcrypt.hash(password, 10);
        const userId = await UserModel.create({ name, email, password: hashedPassword });

        successResponse(res, { userId }, 'User registered successfully', 201);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Registration failed');
    }
};

const login = async (req, res) => {
    try {
        const { email, password } = req.body;

        const user = await UserModel.findByEmail(email);
        if (!user) {
            return errorResponse(res, 'Invalid email or password', 401);
        }

        const isMatch = await bcrypt.compare(password, user.password);
        if (!isMatch) {
            return errorResponse(res, 'Invalid email or password', 401);
        }

        const token = jwt.sign({ id: user.id, email: user.email, role: user.role }, process.env.JWT_SECRET || 'your_jwt_secret', { expiresIn: '1h' });

        successResponse(res, {
            token,
            user: {
                id: user.id,
                name: user.name,
                email: user.email,
                role: user.role || 'customer'  // Include role, default to 'customer'
            }
        }, 'Login successful');
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Login failed');
    }
};

module.exports = { register, login };
