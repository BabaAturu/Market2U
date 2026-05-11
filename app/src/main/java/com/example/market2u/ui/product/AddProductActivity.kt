package com.example.market2u.ui.product

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.market2u.R
import com.example.market2u.viewmodel.ProductViewModel

class AddProductActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etDescription: EditText
    private lateinit var etPrice: EditText
    private lateinit var etImageUrl: EditText
    private lateinit var btnAddProduct: Button
    private lateinit var productViewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        etName = findViewById(R.id.etName)
        etDescription = findViewById(R.id.etDescription)
        etPrice = findViewById(R.id.etPrice)
        etImageUrl = findViewById(R.id.etImageUrl)
        btnAddProduct = findViewById(R.id.btnAddProduct)

        btnAddProduct.setOnClickListener {
            val name = etName.text.toString()
            val description = etDescription.text.toString()
            val priceStr = etPrice.text.toString()
            val imageUrl = etImageUrl.text.toString()

            if (name.isNotEmpty() && priceStr.isNotEmpty()) {
                val price = priceStr.toDoubleOrNull() ?: 0.0
                // Need api to add product, for now just show toast
                Toast.makeText(this, "Functionality to add product not implemented in backend API yet", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
