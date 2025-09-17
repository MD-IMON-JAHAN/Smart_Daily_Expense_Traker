package com.example.dailyexpensetracker.presentation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.dailyexpensetracker.R
import com.example.dailyexpensetracker.presentation.viewmodel.AuthViewModel
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : Fragment() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnLogin = view.findViewById<android.widget.Button>(R.id.btn_login)
        val btnRegister = view.findViewById<android.widget.Button>(R.id.btn_register)
        val etEmail = view.findViewById<android.widget.EditText>(R.id.et_email)
        val etPassword = view.findViewById<android.widget.EditText>(R.id.et_password)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Snackbar.make(view, "Please enter email and password", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            authViewModel.login(email, password) { result ->
                result.fold(
                    onSuccess = { userId ->
                        // Navigate to main activity
                        findNavController().navigate(R.id.action_loginFragment_to_mainActivity)
                    },
                    onFailure = { exception ->
                        Snackbar.make(view, "Login failed: ${exception.message}", Snackbar.LENGTH_LONG).show()
                    }
                )
            }
        }

        btnRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }
    }
}