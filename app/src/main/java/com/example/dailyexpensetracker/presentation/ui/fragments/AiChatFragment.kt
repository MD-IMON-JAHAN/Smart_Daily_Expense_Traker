package com.example.dailyexpensetracker.presentation.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dailyexpensetracker.R
import com.example.dailyexpensetracker.presentation.viewmodel.AiViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AiChatFragment : Fragment() {

    private val viewModel: AiViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_ai_chat, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvChat = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rv_chat)
        val btnSend = view.findViewById<android.widget.Button>(R.id.btn_send)
        val etMessage = view.findViewById<android.widget.EditText>(R.id.et_message)

        rvChat.layoutManager = LinearLayoutManager(context)

        btnSend.setOnClickListener {
            val message = etMessage.text.toString()
            // AI functionality would go here - you'll need to implement this
            etMessage.text.clear()
        }

        // You'll need to set up proper observation for AI responses
    }
}