package com.example.smartvillageconnect

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.smartvillageconnect.databinding.ActivityAgricultureFormBinding

class AgricultureAdvisorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAgricultureFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgricultureFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val crops = arrayOf("Rice", "Wheat", "Maize", "Cotton")
        val soils = arrayOf("Black Soil", "Red Soil", "Sandy Soil", "Alluvial Soil")
        val seasons = arrayOf("Kharif", "Rabi", "Summer")

        binding.spinnerCrop.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, crops)
        binding.spinnerSoil.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, soils)
        binding.spinnerSeason.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, seasons)

        binding.btnGetAdvice.setOnClickListener {
            val selectedCrop = binding.spinnerCrop.selectedItem.toString()
            val result = when (selectedCrop) {
                "Rice" -> """
                    Recommended Fertilizer: Urea
                    Water Requirement: Twice a week
                    Expected Harvest: 120 Days
                    Daily Tip: Use organic compost.
                """.trimIndent()
                "Wheat" -> """
                    Recommended Fertilizer: DAP
                    Water Requirement: Once a week
                    Expected Harvest: 100 Days
                    Daily Tip: Monitor for rust disease.
                """.trimIndent()
                "Maize" -> """
                    Recommended Fertilizer: NPK
                    Water Requirement: Three times a week
                    Expected Harvest: 90 Days
                    Daily Tip: Clear weeds regularly.
                """.trimIndent()
                else -> """
                    Recommended Fertilizer: Organic Mix
                    Water Requirement: As per moisture
                    Expected Harvest: 110 Days
                    Daily Tip: Contact local agri office for specific soil test.
                """.trimIndent()
            }
            binding.tvAdviceResult.text = result
            binding.cardResult.visibility = View.VISIBLE
        }
    }
}
