package com.example.market2u.ui.auth

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.market2u.R
import com.example.market2u.utils.Validator
import com.example.market2u.viewmodel.AuthViewModel

class RegisterActivity : AppCompatActivity() {

    private lateinit var authViewModel: AuthViewModel
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        authViewModel = ViewModelProvider(this).get(AuthViewModel::class.java)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnRegister = findViewById(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (Validator.isNotEmpty(name) && Validator.isValidEmail(email) && Validator.isValidPassword(password)) {
                performRegister(name, email, password)
            } else {
                Toast.makeText(this, "Invalid input data", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun performRegister(name: String, email: String, password: String) {
        authViewModel.register(name, email, password).observe(this) { response ->
            if (response != null && response.success) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, response?.message ?: "Registration Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
