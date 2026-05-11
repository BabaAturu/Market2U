const getSampleProducts = (req, res) => {
    const baseUrl = `${req.protocol}://${req.get('host')}/public/images/`;
    // Using existing images from public/images
    const samples = [
        { id: 1, text: "Sample price: ETB 6,082.20", imageUrl: baseUrl + "shoes.jpg" },
        { id: 2, text: "Sample price: ETB 1,737.77", imageUrl: baseUrl + "watch.jpg" },
        { id: 3, text: "Sample price: ETB 1,562.20", imageUrl: baseUrl + "backpack.jpg" },
        { id: 7, text: "Sample price: ETB 3,500.00", imageUrl: baseUrl + "Headphone1.jpg" },
        { id: 8, text: "Sample price: ETB 2,100.00", imageUrl: baseUrl + "playstation.jpg" },
        { id: 9, text: "Sample price: ETB 800.00", imageUrl: baseUrl + "mouse.jpg" }
    ];
    res.json({ success: true, data: samples });
};

const getMOQProducts = (req, res) => {
    const baseUrl = `${req.protocol}://${req.get('host')}/public/images/`;
    // Using existing images from public/images
    const moqProducts = [
        { id: 4, text: "Min. order: 50 pieces", imageUrl: baseUrl + "activewear.jpg" }, // Fallback if missing, or use existing
        { id: 5, text: "Min. order: 20 pieces", imageUrl: baseUrl + "activewear.jpg" },
        { id: 6, text: "Min. order: 25 pieces", imageUrl: baseUrl + "suitcase_sample.jpg" }
    ];

    // Let's use available images to be safe
    const availableMoq = [
        { id: 4, text: "Min. order: 50 pieces", imageUrl: baseUrl + "miltaryphone.jpg" },
        { id: 5, text: "Min. order: 20 pieces", imageUrl: baseUrl + "motor2.jpg" },
        { id: 6, text: "Min. order: 25 pieces", imageUrl: baseUrl + "Television1.jpg" }
    ];

    res.json({ success: true, data: availableMoq });
};

module.exports = {
    getSampleProducts,
    getMOQProducts
};
