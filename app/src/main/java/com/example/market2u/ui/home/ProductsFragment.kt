package com.example.market2u.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.market2u.R
import com.example.market2u.viewmodel.ProductViewModel

class ProductsFragment : Fragment() {

    private lateinit var rvDeals: RecyclerView
    private lateinit var rvBrands: RecyclerView
    private lateinit var dealsAdapter: ProductAdapter
    private lateinit var productViewModel: ProductViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_products, container, false)

        rvDeals = root.findViewById(R.id.rvDeals)
        rvBrands = root.findViewById(R.id.rvBrands)

        // Setup Deals RecyclerView
        dealsAdapter = ProductAdapter(requireActivity())
        rvDeals.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        rvDeals.adapter = dealsAdapter

        // Initialize ViewModel
        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)
        loadProducts()

        return root
    }

    private fun loadProducts() {
        productViewModel.getProducts().observe(viewLifecycleOwner) { response ->
            if (response != null && response.success && response.data != null) {
                dealsAdapter.setProductList(response.data!!)
            } else {
                Toast.makeText(activity, "Failed to load deals", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
