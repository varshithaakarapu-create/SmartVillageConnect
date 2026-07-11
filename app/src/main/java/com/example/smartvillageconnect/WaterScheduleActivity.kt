package com.example.smartvillageconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class WaterScheduleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_water_schedule)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        setupMenu()
    }

    private fun setupMenu() {
        val rv = findViewById<RecyclerView>(R.id.rvWaterOptions)
        val items = listOf(
            DashboardItem("💧 Today's Supply", 0, 1),
            DashboardItem("📅 Weekly Plan", 0, 2),
            DashboardItem("📢 Service Alerts", 0, 3),
            DashboardItem("🏘 Ward Search", 0, 4),
            DashboardItem("🚰 Saving Tips", 0, 5),
            DashboardItem("❗ Report Issue", 0, 6),
            DashboardItem("📍 Tank Sites", 0, 7),
            DashboardItem("💦 My Area", 0, 8)
        )

        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> openWaterList("Today's Schedule", listOf("Ward 1: 06:00 AM - 08:00 AM", "Ward 2: 05:00 PM - 07:00 PM"))
                2 -> openWaterList("Weekly Plan", listOf("Mon: Ward 1", "Tue: Ward 2", "Wed: Ward 3", "Thu: Ward 4"))
                3 -> openWaterList("Water Alerts", listOf("Maintenance: Delayed 1hr in Ward 1", "Cleaning: Sunday tank wash", "Notice: Low pressure in South"))
                5 -> openWaterList("Water Saving Tips", listOf("Turn off taps while brushing.", "Fix leaks immediately.", "Reuse water for plants."))
                6 -> startActivity(Intent(this, GrievanceActivity::class.java))
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openWaterList(title: String, data: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(data))
        startActivity(intent)
    }
}
