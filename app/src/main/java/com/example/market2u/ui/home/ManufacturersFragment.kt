package com.example.market2u.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.market2u.R
import com.example.market2u.ui.product.ProductDetailActivity
import com.example.market2u.utils.Constants

class ManufacturersFragment : Fragment() {

    private lateinit var rvSamples: RecyclerView
    private lateinit var rvMoq: RecyclerView
    private lateinit var samplesAdapter: ManufacturerGridAdapter
    private lateinit var moqAdapter: ManufacturerGridAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_manufacturers, container, false)

        rvSamples = root.findViewById(R.id.rv_samples)
        rvMoq = root.findViewById(R.id.rv_moq)

        loadSamplesFromApi()
        loadMoqFromApi()

        return root
    }

    private fun loadSamplesFromApi() {
        val baseUrl = Constants.BASE_URL.replace("/api/", "/public/images/")

        val samples = listOf(
            ManufacturerGridAdapter.GridItem(1, "${baseUrl}shoes.jpg", "Sample price:\nETB 6,082.20"),
            ManufacturerGridAdapter.GridItem(2, "${baseUrl}watch.jpg", "Sample price:\nETB 1,737.77"),
            ManufacturerGridAdapter.GridItem(3, "${baseUrl}backpack.jpg", "Sample price:\nETB 1,562.20"),
            ManufacturerGridAdapter.GridItem(7, "${baseUrl}Headphone1.jpg", "Sample price:\nETB 3,500.00"),
            ManufacturerGridAdapter.GridItem(8, "${baseUrl}playstation.jpg", "Sample price:\nETB 2,100.00"),
            ManufacturerGridAdapter.GridItem(9, "${baseUrl}mouse.jpg", "Sample price:\nETB 800.00")
        )

        samplesAdapter = ManufacturerGridAdapter(requireContext(), samples) { item ->
            val intent = Intent(activity, ProductDetailActivity::class.java)
            intent.putExtra("product_id", item.id)
            startActivity(intent)
        }
        rvSamples.layoutManager = GridLayoutManager(context, 3)
        rvSamples.adapter = samplesAdapter
    }

    private fun loadMoqFromApi() {
        val baseUrl = Constants.BASE_URL.replace("/api/", "/public/images/")

        val moqList = listOf(
            ManufacturerGridAdapter.GridItem(4, "${baseUrl}miltaryphone.jpg", "Min. order: 50 pieces"),
            ManufacturerGridAdapter.GridItem(5, "${baseUrl}motor2.jpg", "Min. order: 20 pieces"),
            ManufacturerGridAdapter.GridItem(6, "${baseUrl}Television1.jpg", "Min. order: 25 pieces")
        )

        moqAdapter = ManufacturerGridAdapter(requireContext(), moqList) { item ->
            val intent = Intent(activity, ProductDetailActivity::class.java)
            intent.putExtra("product_id", item.id)
            startActivity(intent)
        }
        rvMoq.layoutManager = GridLayoutManager(context, 3)
        rvMoq.adapter = moqAdapter
    }
}
