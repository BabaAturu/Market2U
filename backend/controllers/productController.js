const ProductModel = require('../models/ProductModel');
const { successResponse, errorResponse } = require('../utils/responseHelper');

const baseUrl = (req) => `${req.protocol}://${req.get('host')}/public/images/`;

const processProduct = (product, req) => {
    if (!product) return null;
    let img = product.image_url || product.imageUrl; // handle different casing from DB
    // Simple heuristic: if it doesn't start with http, assume it's a local file in public/images
    if (img && !img.startsWith('http')) {
        product.imageUrl = baseUrl(req) + img;
    } else if (!img) {
        // Default image if none
        product.imageUrl = baseUrl(req) + "Android.jpg";
    } else {
        product.imageUrl = img;
    }

    // Ensure clean price
    product.price = parseFloat(product.price);

    // Map DB field image_url to imageUrl if needed for frontend consistency
    if (product.image_url) {
        product.imageUrl = product.imageUrl || product.image_url;
        delete product.image_url;
    }
    // Inject mock specs for UI demo if not present
    if (!product.brand) product.brand = "Xiaomi";
    if (!product.model) product.model = "Redmi 13C";
    if (!product.condition) product.condition = "Brand New";
    if (!product.storage) product.storage = "256 GB";

    return product;
};

const getAllProducts = async (req, res) => {
    try {
        const products = await ProductModel.findAll();
        const processedProducts = products.map(p => processProduct(p, req));
        successResponse(res, processedProducts);
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch products');
    }
};

const getProductById = async (req, res) => {
    try {
        const product = await ProductModel.findById(req.params.id);
        if (!product) {
            return errorResponse(res, 'Product not found', 404);
        }
        successResponse(res, processProduct(product, req));
    } catch (error) {
        console.error(error);
        errorResponse(res, 'Failed to fetch product');
    }
};

module.exports = { getAllProducts, getProductById };
