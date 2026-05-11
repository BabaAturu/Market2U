package com.example.market2u.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.market2u.R
import com.example.market2u.local.SessionManager
import com.example.market2u.ui.admin.AdminPanelActivity
import com.example.market2u.ui.auth.LoginActivity
import com.example.market2u.ui.seller.SellerDashboardActivity
import java.util.Locale

class ProfileFragment : Fragment() {

    private lateinit var sessionManager: SessionManager
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvRole: TextView
    private lateinit var btnLogout: Button
    private lateinit var btnSellerDashboard: Button
    private lateinit var btnAdminPanel: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_profile, container, false)

        sessionManager = SessionManager(requireContext())
        val user = sessionManager.user

        tvName = root.findViewById(R.id.tvName)
        tvEmail = root.findViewById(R.id.tvEmail)
        tvRole = root.findViewById(R.id.tvRole)
        btnLogout = root.findViewById(R.id.btnLogout)
        btnSellerDashboard = root.findViewById(R.id.btnSellerDashboard)
        btnAdminPanel = root.findViewById(R.id.btnAdminPanel)

        tvName.text = user.name
        tvEmail.text = user.email

        // Show role-specific buttons
        val role = user.role ?: "customer"
        tvRole.text = "Role: ${role.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }}"

        // Show/hide buttons based on role
        if ("seller".equals(role, ignoreCase = true)) {
            btnSellerDashboard.visibility = View.VISIBLE
            btnSellerDashboard.setOnClickListener {
                startActivity(Intent(requireActivity(), SellerDashboardActivity::class.java))
            }
        } else {
            btnSellerDashboard.visibility = View.GONE
        }

        if ("admin".equals(role, ignoreCase = true)) {
            btnAdminPanel.visibility = View.VISIBLE
            btnAdminPanel.setOnClickListener {
                startActivity(Intent(requireActivity(), AdminPanelActivity::class.java))
            }
        } else {
            btnAdminPanel.visibility = View.GONE
        }

        btnLogout.setOnClickListener {
            sessionManager.logout()
            val intent = Intent(requireActivity(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }

        return root
    }
}
