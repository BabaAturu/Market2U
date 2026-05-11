package com.example.market2u.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.market2u.R
import com.example.market2u.local.SessionManager
import com.example.market2u.ui.admin.AdminPanelActivity
import com.example.market2u.ui.auth.LoginActivity
import com.example.market2u.ui.seller.SellerDashboardActivity
import java.util.Locale

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvRole: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnSellerDashboard: Button
    private lateinit var btnAdminPanel: Button
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sessionManager = SessionManager(this)
        val user = sessionManager.user

        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvRole = findViewById(R.id.tvRole)
        btnLogout = findViewById(R.id.btnLogout)
        btnSellerDashboard = findViewById(R.id.btnSellerDashboard)
        btnAdminPanel = findViewById(R.id.btnAdminPanel)

        tvName.text = user.name
        tvEmail.text = user.email

        // Show role-specific buttons
        val role = user.role ?: "customer"
        tvRole.text = "Role: ${role.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }}"

        if ("seller".equals(role, ignoreCase = true)) {
            btnSellerDashboard.visibility = View.VISIBLE
            btnSellerDashboard.setOnClickListener {
                startActivity(Intent(this, SellerDashboardActivity::class.java))
            }
        } else {
            btnSellerDashboard.visibility = View.GONE
        }

        if ("admin".equals(role, ignoreCase = true)) {
            btnAdminPanel.visibility = View.VISIBLE
            btnAdminPanel.setOnClickListener {
                startActivity(Intent(this, AdminPanelActivity::class.java))
            }
        } else {
            btnAdminPanel.visibility = View.GONE
        }

        btnLogout.setOnClickListener {
            sessionManager.logout()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
