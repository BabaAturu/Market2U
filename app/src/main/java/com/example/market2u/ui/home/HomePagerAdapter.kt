package com.example.market2u.ui.home

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class HomePagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun createFragment(position: Int): Fragment {
        // Position 0: Products (Original Home)
        // Position 1: Manufacturers (New UI)
        return if (position == 1) {
            ManufacturersFragment()
        } else {
            ProductsFragment()
        }
    }

    override fun getItemCount(): Int {
        return 4 // Products, Manufacturers, Placeholder1, Placeholder2 (from screenshot tabs)
    }
}
