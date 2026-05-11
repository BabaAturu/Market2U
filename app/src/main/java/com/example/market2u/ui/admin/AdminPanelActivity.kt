package com.example.market2u.ui.admin

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.cardview.widget.CardView
import com.example.market2u.R

class AdminPanelActivity : AppCompatActivity() {

    private lateinit var tvTotalUsers: TextView
    private lateinit var tvTotalSellers: TextView
    private lateinit var tvTotalProducts: TextView
    private lateinit var tvTotalRevenue: TextView
    private lateinit var cardManageUsers: CardView
    private lateinit var cardManageProducts: CardView
    private lateinit var cardManageOrders: CardView
    private lateinit var cardReports: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_panel)

        // Setup Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Admin Panel"
            setDisplayHomeAsUpEnabled(true)
        }

        // Initialize views
        tvTotalUsers = findViewById(R.id.tvTotalUsers)
        tvTotalSellers = findViewById(R.id.tvTotalSellers)
        tvTotalProducts = findViewById(R.id.tvTotalProducts)
        tvTotalRevenue = findViewById(R.id.tvTotalRevenue)

        cardManageUsers = findViewById(R.id.cardManageUsers)
        cardManageProducts = findViewById(R.id.cardManageProducts)
        cardManageOrders = findViewById(R.id.cardManageOrders)
        cardReports = findViewById(R.id.cardReports)

        setupClickListeners()
        loadAdminStats()
    }

    private fun setupClickListeners() {
        cardManageUsers.setOnClickListener {
            Toast.makeText(this, "Manage Users", Toast.LENGTH_SHORT).show()
        }

        cardManageProducts.setOnClickListener {
            Toast.makeText(this, "Manage Products", Toast.LENGTH_SHORT).show()
        }

        cardManageOrders.setOnClickListener {
            Toast.makeText(this, "Manage Orders", Toast.LENGTH_SHORT).show()
        }

        cardReports.setOnClickListener {
            Toast.makeText(this, "View Reports", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadAdminStats() {
        // Mock data - replace with actual API calls
        tvTotalUsers.text = "1,245"
        tvTotalSellers.text = "89"
        tvTotalProducts.text = "567"
        tvTotalRevenue.text = "ETB 2,345,890"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
