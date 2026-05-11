const express = require('express');
const { getSampleProducts, getMOQProducts } = require('../controllers/manufacturerController');

const router = express.Router();

router.get('/samples', getSampleProducts);
router.get('/moq', getMOQProducts);

module.exports = router;
