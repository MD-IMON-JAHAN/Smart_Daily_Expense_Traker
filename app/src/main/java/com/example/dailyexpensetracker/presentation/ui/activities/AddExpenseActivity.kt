package com.example.dailyexpensetracker.presentation.ui.activities

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.dailyexpensetracker.R
import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.presentation.viewmodel.ExpenseViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.util.Date

@AndroidEntryPoint
class AddExpenseActivity : AppCompatActivity() {

    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        val btnDetectAi = findViewById<android.widget.Button>(R.id.btn_detect_ai)
        val etAiInput = findViewById<android.widget.EditText>(R.id.et_ai_input)
        val etAmount = findViewById<android.widget.EditText>(R.id.et_amount)
        val spCategory = findViewById<android.widget.Spinner>(R.id.sp_category)
        val etNotes = findViewById<android.widget.EditText>(R.id.et_notes)
        val btnSave = findViewById<android.widget.Button>(R.id.btn_save)

        btnDetectAi.setOnClickListener {
            val text = etAiInput.text.toString()
            // For now, we don't have AI detection set up, so we'll leave it empty
        }

        btnSave.setOnClickListener {
            val expense = ExpenseEntity(
                userId = "current_user_id", // Replace with actual
                amount = etAmount.text.toString().toDouble(),
                category = spCategory.selectedItem.toString(),
                date = Date().time,
                notes = etNotes.text.toString()
            )
            viewModel.addExpense(expense)
            finish()
        }
    }
}