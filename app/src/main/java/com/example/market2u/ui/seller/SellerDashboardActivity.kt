package com.example.market2u.ui.seller

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.cardview.widget.CardView
import com.example.market2u.R

class SellerDashboardActivity : AppCompatActivity() {

    private lateinit var tvTotalProducts: TextView
    private lateinit var tvTotalOrders: TextView
    private lateinit var tvTotalRevenue: TextView
    private lateinit var tvPendingOrders: TextView
    private lateinit var cardAddProduct: CardView
    private lateinit var cardMyProducts: CardView
    private lateinit var cardOrders: CardView
    private lateinit var cardAnalytics: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seller_dashboard)

        // Setup Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Seller Dashboard"
            setDisplayHomeAsUpEnabled(true)
        }

        // Initialize views
        tvTotalProducts = findViewById(R.id.tvTotalProducts)
        tvTotalOrders = findViewById(R.id.tvTotalOrders)
        tvTotalRevenue = findViewById(R.id.tvTotalRevenue)
        tvPendingOrders = findViewById(R.id.tvPendingOrders)

        cardAddProduct = findViewById(R.id.cardAddProduct)
        cardMyProducts = findViewById(R.id.cardMyProducts)
        cardOrders = findViewById(R.id.cardOrders)
        cardAnalytics = findViewById(R.id.cardAnalytics)

        setupClickListeners()
        loadDashboardData()
    }

    private fun setupClickListeners() {
        cardAddProduct.setOnClickListener {
            // Navigate to Add Product Activity
            Toast.makeText(this, "Add Product", Toast.LENGTH_SHORT).show()
        }

        cardMyProducts.setOnClickListener {
            // Navigate to My Products List
            Toast.makeText(this, "My Products", Toast.LENGTH_SHORT).show()
        }

        cardOrders.setOnClickListener {
            // Navigate to Orders Management
            Toast.makeText(this, "Manage Orders", Toast.LENGTH_SHORT).show()
        }

        cardAnalytics.setOnClickListener {
            // Navigate to Analytics
            Toast.makeText(this, "View Analytics", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadDashboardData() {
        // Mock data - replace with actual API calls
        tvTotalProducts.text = "24"
        tvTotalOrders.text = "156"
        tvTotalRevenue.text = "ETB 45,890"
        tvPendingOrders.text = "8"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
