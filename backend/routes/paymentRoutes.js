const express = require('express');
const { createPayment, verifyPayment, getPaymentHistory } = require('../controllers/paymentController');
const authMiddleware = require('../middlewares/authMiddleware');

const router = express.Router();

router.post('/', authMiddleware, createPayment);
router.post('/:id/verify', authMiddleware, verifyPayment);
router.get('/history', authMiddleware, getPaymentHistory);

module.exports = router;
