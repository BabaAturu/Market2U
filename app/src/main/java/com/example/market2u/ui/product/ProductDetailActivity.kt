package com.example.market2u.ui.product

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.market2u.R
import com.example.market2u.viewmodel.ProductViewModel

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvPrice: TextView
    private lateinit var imgProduct: ImageView
    private lateinit var btnCallBack: Button
    private lateinit var btnCall: Button
    private lateinit var btnStartChat: Button
    private lateinit var productViewModel: ProductViewModel
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Setup Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowTitleEnabled(false)
        }

        productId = intent.getIntExtra("product_id", -1)
        if (productId == -1) {
            finish()
            return
        }

        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        tvName = findViewById(R.id.tvName)
        tvPrice = findViewById(R.id.tvPrice)
        imgProduct = findViewById(R.id.imgProduct)
        btnCallBack = findViewById(R.id.btnCallBack)
        btnCall = findViewById(R.id.btnCall)
        btnStartChat = findViewById(R.id.btnStartChat)

        setupClickListeners()
        loadProductDetails()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressed()
                true
            }
            R.id.action_share -> {
                Toast.makeText(this, "Share clicked", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_save -> {
                Toast.makeText(this, "Saved clicked", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupClickListeners() {
        btnCallBack.setOnClickListener {
            Toast.makeText(this, "Request call back sent successfully!", Toast.LENGTH_LONG).show()
            btnCallBack.isEnabled = false
            btnCallBack.text = "Requested"
        }

        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+251911223344")
            startActivity(intent)
        }

        btnStartChat.setOnClickListener {
            Toast.makeText(this, "Chat started with seller", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadProductDetails() {
        productViewModel.getProductDetail(productId).observe(this) { response ->
            if (response != null && response.success && response.data != null) {
                val product = response.data!!
                tvName.text = product.name

                val priceText = String.format("ETB %,.2f", product.price)
                tvPrice.text = priceText

                findViewById<TextView>(R.id.tvBrand)?.text = product.brand ?: "N/A"
                findViewById<TextView>(R.id.tvModel)?.text = product.model ?: "N/A"
                findViewById<TextView>(R.id.tvCondition)?.text = product.condition ?: "N/A"
                findViewById<TextView>(R.id.tvStorage)?.text = product.storage ?: "N/A"
                findViewById<TextView>(R.id.tvDescription)?.text = product.description ?: "No description available."

                Glide.with(this)
                    .load(product.imageUrl)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.stat_notify_error)
                    .into(imgProduct)

                supportActionBar?.apply {
                    title = product.category ?: "Details"
                    setDisplayShowTitleEnabled(true)
                }
            } else {
                Toast.makeText(this, "Failed to load details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
