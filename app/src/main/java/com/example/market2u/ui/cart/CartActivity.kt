package com.example.market2u.ui.cart

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.market2u.R

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val tvCartEmpty: TextView? = findViewById(R.id.tvCartEmpty)
        // Implement RecyclerView for cart items or show empty message
        tvCartEmpty?.text = "Cart is empty"
    }
}
