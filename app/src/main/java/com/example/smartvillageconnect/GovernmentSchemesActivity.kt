package com.example.smartvillageconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class GovernmentSchemesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_schemes)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btnCheckNow).setOnClickListener {
            startActivity(Intent(this, EligibilityActivity::class.java))
        }

        setupMenu()
    }

    private fun setupMenu() {
        val rv = findViewById<RecyclerView>(R.id.rvSchemeOptions)
        val items = listOf(
            DashboardItem("🌾 Farmer Schemes", 0, 1),
            DashboardItem("🎓 Student Schemes", 0, 2),
            DashboardItem("👩 Women Welfare", 0, 3),
            DashboardItem("👴 Senior Citizen", 0, 4),
            DashboardItem("🏠 Housing Schemes", 0, 5),
            DashboardItem("💼 Employment", 0, 6),
            DashboardItem("📑 Documents Needed", 0, 7),
            DashboardItem("📝 Apply Process", 0, 8),
            DashboardItem("❓ FAQs", 0, 9)
        )

        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> openSchemeList("Farmer Schemes", listOf("PM-KISAN: ₹6,000/year", "PM Fasal Bima: Crop Insurance", "PM-KUSUM: Solar Pump Subsidy"))
                2 -> openSchemeList("Student Schemes", listOf("Post-Matric Scholarship", "Free Coaching Scheme", "Hostel Facilities"))
                3 -> openSchemeList("Women Welfare", listOf("SHG Loan Scheme", "Maternity Benefits", "Women Skill Development"))
                4 -> openSchemeList("Senior Citizen", listOf("Old Age Pension", "Ayushman Bharat", "Free Medical Camps"))
                5 -> openSchemeList("Housing Schemes", listOf("PMAY: House Construction", "Toilet Scheme", "Electricity Scheme"))
                6 -> openSchemeList("Employment", listOf("MGNREGA Village Jobs", "Skill Development Loans", "Self Employment"))
                7 -> openSchemeList("Required Documents", listOf("Aadhaar Card", "Ration Card", "Income Certificate", "Land Records", "Bank Passbook"))
                8 -> openSchemeList("Apply Process", listOf("1. Collect Documents", "2. Visit Panchayat Office", "3. Submit Application", "4. Verification", "5. Receive Benefit"))
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openSchemeList(title: String, data: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(data))
        startActivity(intent)
    }
}
