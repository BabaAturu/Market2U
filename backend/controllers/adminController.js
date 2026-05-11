const UserModel = require('../models/UserModel');
const ProductModel = require('../models/ProductModel');
const OrderModel = require('../models/OrderModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const getDashboardStats = async (req, res) => {
    try {
        const users = await UserModel.findAll();
        const products = await ProductModel.findAll();
        const orders = await OrderModel.findAll();

        const stats = {
            totalUsers: users.length,
            totalProducts: products.length,
            totalOrders: orders.length,
            totalRevenue: orders.reduce((sum, order) => sum + parseFloat(order.total_amount || 0), 0)
        };

        successResponse(res, stats);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch dashboard stats');
    }
};

const deleteUser = async (req, res) => {
    try {
        await UserModel.delete(req.params.id);
        successResponse(res, { message: 'User deleted successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to delete user');
    }
};

const deleteProduct = async (req, res) => {
    try {
        await ProductModel.delete(req.params.id);
        successResponse(res, { message: 'Product deleted successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to delete product');
    }
};

module.exports = { getDashboardStats, deleteUser, deleteProduct };
