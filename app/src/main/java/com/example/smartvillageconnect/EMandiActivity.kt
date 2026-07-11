package com.example.smartvillageconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class EMandiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emandi)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        setupMenu()
    }

    private fun setupMenu() {
        val rv = findViewById<RecyclerView>(R.id.rvMandiOptions)
        val items = listOf(
            DashboardItem("🌾 Sell Crops", 0, 1),
            DashboardItem("🛒 Buy Crops", 0, 2),
            DashboardItem("📈 Today's Prices", 0, 3),
            DashboardItem("🚜 Farm Equipment", 0, 4),
            DashboardItem("🌱 Seeds & Fertilizer", 0, 5),
            DashboardItem("📦 My Listings", 0, 6),
            DashboardItem("📞 Buyer Contacts", 0, 7),
            DashboardItem("💰 Government MSP", 0, 8),
            DashboardItem("📋 Selling Tips", 0, 9)
        )

        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> openMandiList("Sell Crops", listOf("Post your crop details here.", "Rice: 500kg - ₹28/kg", "Wheat: 1000kg - ₹25/kg"))
                2 -> openMandiList("Buy Crops", listOf("Available Listings:", "Maize - 200kg (Village A)", "Soybean - 500kg (Village B)"))
                3 -> openMandiList("Today's Market Prices", listOf("Rice: ₹2,300/Qtl", "Wheat: ₹2,500/Qtl", "Maize: ₹2,100/Qtl", "Cotton: ₹7,200/Qtl"))
                4 -> openMandiList("Farm Equipment", listOf("Tractor: ₹1,500/day", "Harvester: ₹3,500/day", "Rotavator: ₹800/day"))
                5 -> openMandiList("Seeds & Fertilizer", listOf("Paddy Seeds: ₹850", "Urea: ₹270", "Potash: ₹1,200"))
                7 -> openMandiList("Buyer Contacts", listOf("Local Traders:", "Suresh Mandi: 9876543210", "Village Co-op: 011-223344"))
                8 -> openMandiList("Government MSP", listOf("Paddy: ₹2,300", "Wheat: ₹2,425", "Cotton: ₹7,710"))
                9 -> openMandiList("Selling Tips", listOf("Dry grains before selling.", "Compare prices before choosing buyer.", "Use clean packaging.", "Weigh crops accurately."))
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openMandiList(title: String, data: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(data))
        startActivity(intent)
    }
}
