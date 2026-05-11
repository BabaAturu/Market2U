const PaymentModel = require('../models/PaymentModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const createPayment = async (req, res) => {
    try {
        const { orderId, amount, method } = req.body;
        const paymentId = await PaymentModel.create({
            orderId,
            amount,
            method,
            status: 'pending'
        });
        successResponse(res, { id: paymentId, message: 'Payment initiated' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to create payment');
    }
};

const verifyPayment = async (req, res) => {
    try {
        const { transactionId } = req.body;
        // Mock verification - in production, verify with payment gateway
        await PaymentModel.updateStatus(req.params.id, 'completed', transactionId);
        successResponse(res, { message: 'Payment verified successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to verify payment');
    }
};

const getPaymentHistory = async (req, res) => {
    try {
        const payments = await PaymentModel.findByUserId(req.user.id);
        successResponse(res, payments);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch payment history');
    }
};

module.exports = { createPayment, verifyPayment, getPaymentHistory };
