package com.example.personal_finance_manager

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText


class InputFragment : Fragment(R.layout.fragment_input) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val salary = view.findViewById<EditText>(R.id.dk_edit_salary)
        val rent = view.findViewById<EditText>(R.id.dk_edit_rent)
        val food = view.findViewById<EditText>(R.id.dk_edit_feed)
        val button = view.findViewById<Button>(R.id.dk_btn_calc)

        button.setOnClickListener {

            val bundle = Bundle().apply {
                putDouble("salary", salary.text.toString().toDouble())
                putDouble("rent", rent.text.toString().toDouble())
                putDouble("food", food.text.toString().toDouble())
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ResultFragment::class.java, bundle)
                .addToBackStack(null)
                .commit()
        }
    }
}