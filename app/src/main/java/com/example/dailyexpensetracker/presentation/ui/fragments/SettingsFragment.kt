package com.example.dailyexpensetracker.presentation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.dailyexpensetracker.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val switchDarkMode = view.findViewById<android.widget.Switch>(R.id.switch_dark_mode)
        val btnBackup = view.findViewById<android.widget.Button>(R.id.btn_backup)

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            // Implement theme change
        }

        btnBackup.setOnClickListener {
            // Implement backup to Firebase
        }
    }
}