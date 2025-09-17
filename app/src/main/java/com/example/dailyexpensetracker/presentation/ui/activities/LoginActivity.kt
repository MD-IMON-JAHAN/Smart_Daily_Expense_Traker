package com.example.dailyexpensetracker.presentation.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.dailyexpensetracker.R
import com.example.dailyexpensetracker.presentation.viewmodel.AuthViewModel
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<android.widget.Button>(R.id.btn_login)
        val btnRegister = findViewById<android.widget.Button>(R.id.btn_register)
        val etEmail = findViewById<android.widget.EditText>(R.id.et_email)
        val etPassword = findViewById<android.widget.EditText>(R.id.et_password)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            viewModel.login(email, password) { result ->
                result.fold(
                    onSuccess = { userId ->
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    },
                    onFailure = { exception ->
                        Snackbar.make(findViewById(android.R.id.content), "Login failed: ${exception.message}", Snackbar.LENGTH_SHORT).show()
                    }
                )
            }
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}