package com.example.smartvillageconnect

import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class EligibilityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eligibility)

        val rgCategory = findViewById<RadioGroup>(R.id.rgCategory)
        val etIncome = findViewById<TextInputEditText>(R.id.etIncome)
        val btnCheck = findViewById<MaterialButton>(R.id.btnCheckEligibility)
        val tvResults = findViewById<TextView>(R.id.tvResults)

        btnCheck.setOnClickListener {
            val selectedId = rgCategory.checkedRadioButtonId
            val incomeStr = etIncome.text.toString()

            if (selectedId == -1 || incomeStr.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val income = incomeStr.toInt()
            val category = findViewById<RadioButton>(selectedId).text.toString()

            val eligibleSchemes = mutableListOf<String>()

            when (category) {
                "Farmer" -> {
                    eligibleSchemes.add("🌾 PM-KISAN (Income support)")
                    eligibleSchemes.add("🚜 PM Fasal Bima Yojana (Insurance)")
                    if (income < 200000) eligibleSchemes.add("🌱 Soil Health Card (Free testing)")
                }
                "Student" -> {
                    eligibleSchemes.add("🎓 Post-Matric Scholarship")
                    if (income < 100000) eligibleSchemes.add("📚 Free Coaching Scheme")
                }
                "Woman" -> {
                    eligibleSchemes.add("👩 SHG Loan Scheme")
                    eligibleSchemes.add("🤱 Matritva Vandana Yojana")
                }
                "Senior Citizen" -> {
                    eligibleSchemes.add("👴 Old Age Pension")
                    eligibleSchemes.add("🏥 Ayushman Bharat (Health)")
                }
            }

            if (eligibleSchemes.isEmpty()) {
                tvResults.text = "No specific schemes found. Visit Panchayat for more details."
            } else {
                tvResults.text = "✅ You are eligible for:\n\n" + eligibleSchemes.joinToString("\n")
            }
        }
    }
}
