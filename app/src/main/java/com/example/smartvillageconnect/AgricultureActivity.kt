package com.example.smartvillageconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class AgricultureActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agriculture)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        setupMenu()
    }

    private fun setupMenu() {
        val rv = findViewById<RecyclerView>(R.id.rvAgriOptions)
        val items = listOf(
            DashboardItem("🌱 Crop Advisor", 0, 1),
            DashboardItem("🌦 Weather", 0, 2),
            DashboardItem("🐛 Pest Guide", 0, 3),
            DashboardItem("💧 Irrigation", 0, 4),
            DashboardItem("🌾 Crop Calendar", 0, 5),
            DashboardItem("🧪 Fertilizer", 0, 6),
            DashboardItem("📹 Learning Center", 0, 7),
            DashboardItem("💰 Gov Schemes", 0, 8),
            DashboardItem("📈 Market Trends", 0, 9)
        )

        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> startActivity(Intent(this, AgricultureAdvisorActivity::class.java))
                2 -> openAgriList("Weather Advice", listOf("Today: 32°C Sunny", "Advice: Good day for sowing.", "Rain forecast: None for next 3 days."))
                3 -> openAgriList("Pest Guide", listOf("Rice: Leaf Folder", "Cotton: Pink Bollworm", "Potato: Late Blight"))
                4 -> openAgriList("Irrigation", listOf("Rice: 3-5 days frequency", "Wheat: 10-15 days frequency", "Growth stage: Sowing -> High water"))
                5 -> openAgriList("Seasonal Crop Calendar", listOf("Kharif: Rice, Cotton, Maize", "Rabi: Wheat, Chickpea, Mustard", "Summer: Groundnut, Vegetables"))
                6 -> openAgriList("Fertilizer Guide", listOf("Wheat: Urea, DAP", "Cotton: NPK, Potash", "Quantity: 50kg/acre avg"))
                7 -> openAgriList("Learning Center", listOf("Organic Farming Basics", "Drip Irrigation Setup", "Compost Preparation"))
                8 -> openAgriList("Agriculture Schemes", listOf("Crop Insurance (PMFBY)", "Soil Health Card", "Fertilizer Subsidy", "Kisan Credit Card"))
                9 -> openAgriList("Market Trends", listOf("Popular: Wheat", "Trend: Prices rising", "Best selling: Organic Veg"))
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openAgriList(title: String, data: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(data))
        startActivity(intent)
    }
}
