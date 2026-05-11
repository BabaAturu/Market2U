const express = require('express');
const { getDashboardStats, deleteUser, deleteProduct } = require('../controllers/adminController');
const authMiddleware = require('../middlewares/authMiddleware');
const roleMiddleware = require('../middlewares/roleMiddleware');

const router = express.Router();

router.get('/stats', authMiddleware, roleMiddleware('admin'), getDashboardStats);
router.delete('/users/:id', authMiddleware, roleMiddleware('admin'), deleteUser);
router.delete('/products/:id', authMiddleware, roleMiddleware('admin'), deleteProduct);

module.exports = router;
