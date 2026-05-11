package com.example.market2u.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.market2u.R
import com.example.market2u.local.SessionManager
import com.example.market2u.ui.auth.LoginActivity
import com.example.market2u.ui.cart.CartFragment
import com.example.market2u.ui.profile.ProfileFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sessionManager = SessionManager(this)
        if (!sessionManager.isLoggedIn) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        val navView: BottomNavigationView = findViewById(R.id.nav_view)
        navView.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            when (item.itemId) {
                R.id.navigation_home -> selectedFragment = ProductsFragment()
                R.id.navigation_categories -> selectedFragment = ManufacturersFragment()
                R.id.navigation_cart -> selectedFragment = CartFragment()
                R.id.navigation_messenger -> selectedFragment = com.example.market2u.ui.messenger.MessengerFragment()
                R.id.navigation_profile -> selectedFragment = ProfileFragment()
            }

            selectedFragment?.let {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, it)
                    .commit()
            }
            true
        }

        // Set default selection
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ProductsFragment()) // Default to Home (Products)
                .commit()
            navView.selectedItemId = R.id.navigation_home
        }
    }
}
