const UserModel = require('../models/UserModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const getUserProfile = async (req, res) => {
    try {
        const user = await UserModel.findById(req.user.id);
        if (!user) {
            return errorResponse(res, 'User not found', 404);
        }
        successResponse(res, user);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch user profile');
    }
};

const updateUserProfile = async (req, res) => {
    try {
        const { name, email, phone, address } = req.body;
        await UserModel.update(req.user.id, { name, email, phone, address });
        successResponse(res, { message: 'Profile updated successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to update profile');
    }
};

const getAllUsers = async (req, res) => {
    try {
        const users = await UserModel.findAll();
        successResponse(res, users);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch users');
    }
};

module.exports = { getUserProfile, updateUserProfile, getAllUsers };
