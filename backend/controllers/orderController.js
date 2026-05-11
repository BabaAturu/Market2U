const OrderModel = require('../models/OrderModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const createOrder = async (req, res) => {
    try {
        const userId = req.user.id; // From auth middleware
        const { totalAmount } = req.body; // In a real app, calculate this backend side from cart items

        const orderId = await OrderModel.create(userId, totalAmount);
        successResponse(res, { orderId }, 'Order created successfully', 201);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to create order');
    }
};

const getUserOrders = async (req, res) => {
    try {
        const userId = req.user.id;
        const orders = await OrderModel.findByUserId(userId);
        successResponse(res, orders);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch orders');
    }
};

module.exports = { createOrder, getUserOrders };
