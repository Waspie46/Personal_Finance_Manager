package com.example.personal_finance_manager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val salary = arguments?.getDouble("salary") ?: 0.0
        val rent = arguments?.getDouble("rent") ?: 0.0
        val food = arguments?.getDouble("food") ?: 0.0

        val finance = FinanceModel(salary, rent, food)
        val manager = FinanceManager()

        val remaining = manager.calculateRemaining(finance)


        val savingsPercent = 11 + 7

        val savings = salary * savingsPercent / 100

        val resultText = view.findViewById<TextView>(R.id.dk_text_result)
        val identityText = view.findViewById<TextView>(R.id.dk_text_identity)

        resultText.text = "Remaining: $remaining \nSavings: $savings"

        if (salary < (rent + food)) {
            resultText.setTextColor(android.graphics.Color.RED)
        } else {
            resultText.setTextColor(android.graphics.Color.GREEN)
        }

        identityText.text = "Dachi Kotsotsashvili (2005)"
    }
}