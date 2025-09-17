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
class RegisterActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister = findViewById<android.widget.Button>(R.id.btn_register)
        val etEmail = findViewById<android.widget.EditText>(R.id.et_email)
        val etPassword = findViewById<android.widget.EditText>(R.id.et_password)

        btnRegister.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            viewModel.register(email, password) { result ->
                result.fold(
                    onSuccess = { userId ->
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    },
                    onFailure = { exception ->
                        Snackbar.make(findViewById(android.R.id.content), "Registration failed: ${exception.message}", Snackbar.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}