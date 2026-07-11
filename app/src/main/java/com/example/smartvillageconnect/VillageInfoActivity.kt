package com.example.smartvillageconnect

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class VillageInfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_village_info)

        val etVillage = findViewById<TextInputEditText>(R.id.etVillageName)
        val btnSearch = findViewById<MaterialButton>(R.id.btnGetInfo)
        val tvDetails = findViewById<TextView>(R.id.tvVillageDetails)

        btnSearch.setOnClickListener {
            val name = etVillage.text.toString()
            if (name.isNotEmpty()) {
                tvDetails.text = """
                    📍 Village: $name
                    👨‍👩‍👧 Population: 4,500
                    🏫 Schools: 3 (Govt & Private)
                    🏥 Hospitals: 1 PHC, 2 Clinics
                    🏦 Banks: SBI Branch, Post Office
                    🏛 Panchayat Office: Main Square
                    👮 Police Station: Town Road (2km)
                """.trimIndent()
            } else {
                Toast.makeText(this, "Enter Village Name", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
