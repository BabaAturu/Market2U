const ReviewModel = require('../models/ReviewModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const getProductReviews = async (req, res) => {
    try {
        const reviews = await ReviewModel.findByProductId(req.params.productId);
        successResponse(res, reviews);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch reviews');
    }
};

const createReview = async (req, res) => {
    try {
        const { productId, rating, comment } = req.body;
        const reviewId = await ReviewModel.create({
            userId: req.user.id,
            productId,
            rating,
            comment
        });
        successResponse(res, { id: reviewId, message: 'Review created successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to create review');
    }
};

const deleteReview = async (req, res) => {
    try {
        await ReviewModel.delete(req.params.id);
        successResponse(res, { message: 'Review deleted successfully' });
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to delete review');
    }
};

module.exports = { getProductReviews, createReview, deleteReview };
