package com.example.smartvillageconnect

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class BusTimingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bus_timings)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        setupMenu()
        
        findViewById<MaterialButton>(R.id.btnTransportContact).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:011-99887766")
            startActivity(intent)
        }
    }

    private fun setupMenu() {
        val rv = findViewById<RecyclerView>(R.id.rvBusOptions)
        val items = listOf(
            DashboardItem("🚌 Today's Buses", 0, 1),
            DashboardItem("🔍 Search Route", 0, 2),
            DashboardItem("📍 Bus Stops", 0, 3),
            DashboardItem("🕒 Full Timetable", 0, 4),
            DashboardItem("⭐ Favorite Routes", 0, 5),
            DashboardItem("ℹ Travel Tips", 0, 7)
        )

        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> openBusList("Today's Buses", listOf("101: Town (7:00 AM)", "102: City (9:00 AM)", "205: Hospital (11:30 AM)"))
                4 -> openBusList("Full Timetable", listOf("07:00 AM - Bus 101", "09:00 AM - Bus 102", "12:00 PM - Bus 101 Return", "05:00 PM - Bus 102 Return"))
                7 -> openBusList("Travel Tips", listOf("Reach stop 10m early.", "Keep exact change ready.", "Carry ID proof.", "Check alerts for delays."))
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openBusList(title: String, data: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(data))
        startActivity(intent)
    }
}
