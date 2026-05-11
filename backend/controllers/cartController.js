const CartModel = require('../models/CartModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const getCart = async (req, res) => {
    try {
        const cart = await CartModel.findByUserId(req.user.id);
        successResponse(res, cart);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch cart');
    }
};

const addToCart = async (req, res) => {
    try {
        const { productId, quantity } = req.body;
        await CartModel.addItem(req.user.id, productId, quantity);
        successResponse(res, { message: 'Item added to cart' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to add item to cart');
    }
};

const updateCartItem = async (req, res) => {
    try {
        const { quantity } = req.body;
        await CartModel.updateItem(req.params.id, quantity);
        successResponse(res, { message: 'Cart updated' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to update cart');
    }
};

const removeFromCart = async (req, res) => {
    try {
        await CartModel.removeItem(req.params.id);
        successResponse(res, { message: 'Item removed from cart' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to remove item');
    }
};

module.exports = { getCart, addToCart, updateCartItem, removeFromCart };
