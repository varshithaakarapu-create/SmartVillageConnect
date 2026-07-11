package com.example.smartvillageconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class SimpleInfoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simple_info)

        val type = intent.getStringExtra("INFO_TYPE") ?: "Information"
        val customData = intent.getStringArrayListExtra("INFO_DATA")

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.title = type
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val rvInfo = findViewById<RecyclerView>(R.id.rvInfo)
        rvInfo.layoutManager = LinearLayoutManager(this)

        val data = if (customData != null) {
            customData
        } else {
            when (type) {
                "Water Schedule" -> listOf(
                    "Main Street: 6:00 AM - 8:00 AM",
                    "North Block: 8:00 AM - 10:00 AM",
                    "South Block: 5:00 PM - 7:00 PM",
                    "Market Area: 10:00 AM - 12:00 PM"
                )
                "Bus Timings" -> listOf(
                    "To City: 7:30 AM, 10:00 AM, 2:00 PM",
                    "From City: 9:00 AM, 12:30 PM, 5:00 PM",
                    "Village Shuttle: Every 1 hour from 8 AM"
                )
                "Agriculture Tips" -> listOf(
                    "Wheat: Best time to sow is Nov-Dec.",
                    "Rice: Needs plenty of water during growth.",
                    "Organic Fertilizer: Use cow dung for better yield.",
                    "Pest Control: Use Neem oil for natural protection."
                )
                "Today's Market Prices" -> listOf(
                    "Rice (Basmati): ₹2,300/Quintal",
                    "Wheat (Sharbati): ₹2,500/Quintal",
                    "Maize: ₹2,100/Quintal",
                    "Cotton: ₹7,200/Quintal",
                    "Sugarcane: ₹350/Quintal"
                )
                "Government MSP" -> listOf(
                    "Paddy (Common): ₹2,300",
                    "Wheat: ₹2,425",
                    "Cotton (Long Staple): ₹7,710",
                    "Jowar: ₹3,371"
                )
                "Selling Tips" -> listOf(
                    "1. Dry grains before selling (Moisture < 12%)",
                    "2. Compare prices before choosing a buyer.",
                    "3. Use clean packaging (Gunny bags).",
                    "4. Weigh crops accurately.",
                    "5. Keep sale receipts for future subsidies."
                )
                "Seasonal Crop Calendar" -> listOf(
                    "🌾 Kharif (June-Oct): Rice, Cotton, Maize, Soybean",
                    "🚜 Rabi (Nov-March): Wheat, Chickpea, Mustard, Barley",
                    "🌻 Summer (April-June): Groundnut, Moong, Vegetables"
                )
                "Agriculture Schemes" -> listOf(
                    "✅ PM Fasal Bima Yojana: Crop insurance against natural calamities.",
                    "✅ Soil Health Card: Free soil testing & nutrient advice.",
                    "✅ PM Kisan Samman Nidhi: ₹6,000 annual income support.",
                    "✅ Krishi Sinchai Yojana: Subsidy on drip/sprinkler irrigation."
                )
                "Weather Advice" -> listOf(
                    "🌡 Today: 32°C, Sunny",
                    "💧 Humidity: 45%, Wind: 10 km/h",
                    "📢 Advice: Ideal weather for sowing and fertilizer application.",
                    "⚠️ Note: Rain expected on weekend. Secure harvested crops."
                )
                "Today's Schedule" -> listOf(
                    "🏘 Ward 1: 06:00 AM – 08:00 AM",
                    "🏘 Ward 2: 08:30 AM – 10:30 AM",
                    "🏘 Ward 3: 05:00 PM – 07:00 PM",
                    "🏘 Ward 4: 07:30 PM – 09:30 PM"
                )
                "Weekly Plan" -> listOf(
                    "📅 Mon: Wards 1 & 2",
                    "📅 Tue: Wards 3 & 4",
                    "📅 Wed: Wards 5 & 6",
                    "📅 Thu: Wards 1 & 2 (Repeat)"
                )
                "Water Alerts" -> listOf(
                    "🔴 Maintenance: No supply in Ward 3 today.",
                    "🟡 Delay: Ward 1 supply delayed by 30 mins.",
                    "🟢 Good News: New tank commissioned for North area."
                )
                "Water Saving Tips" -> listOf(
                    "💧 Fix leaking taps immediately.",
                    "💧 Reuse vegetable wash water for plants.",
                    "💧 Turn off tap while brushing teeth.",
                    "💧 Harvest rainwater if possible."
                )
                "Today's Buses" -> listOf(
                    "🚌 101 (Village ➔ Town): 07:00 AM",
                    "🚌 102 (Village ➔ City): 09:00 AM",
                    "🚌 103 (Village ➔ Hospital): 11:30 AM",
                    "🚌 201 (Town ➔ Village): 05:00 PM"
                )
                "Full Timetable" -> listOf(
                    "07:00 AM: Bus 101 to Town",
                    "08:30 AM: Bus 101 Return",
                    "09:00 AM: Bus 102 to City",
                    "12:30 PM: Bus 102 Return",
                    "05:00 PM: Evening Shuttle"
                )
                "Travel Tips" -> listOf(
                    "📍 Reach the bus stop 10 minutes early.",
                    "💰 Carry exact change for the ticket.",
                    "🎒 Keep your belongings safe.",
                    "📞 Save Depot number: 011-99887766"
                )
                "Farmer Schemes" -> listOf(
                    "🌾 PM-KISAN: Financial support of ₹6,000 per year.",
                    "🚜 PM Fasal Bima Yojana: Insurance for crop loss.",
                    "🌱 Soil Health Card: Analysis for better productivity.",
                    "💧 PM-KUSUM: Subsidy for solar water pumps."
                )
                "Required Documents" -> listOf(
                    "🆔 Aadhaar Card (Must)",
                    "🌾 Ration Card (BPL/APL)",
                    "💰 Income Certificate",
                    "🚜 Land Ownership Records (Pahani)",
                    "🏦 Bank Passbook (Linked to Aadhaar)"
                )
                "Apply Process" -> listOf(
                    "Step 1: Gather all required documents.",
                    "Step 2: Visit the local Panchayat Office or CSC Center.",
                    "Step 3: Fill the specific scheme application form.",
                    "Step 4: Submit & obtain an acknowledgement receipt.",
                    "Step 5: Verification by Village Officer.",
                    "Step 6: Direct Benefit Transfer (DBT) to bank account."
                )
                "Lost & Found" -> listOf(
                    "🔍 Lost: Aadhaar Card (ID: 1234) - Contact Gram Panchayat",
                    "🔍 Found: Wallet near Market - Collect from School",
                    "🔍 Lost: Bike Keys near Bank - Contact: 9876543210",
                    "💡 Tip: Post your items at the Panchayat Office."
                )
                "Village Marketplace" -> listOf(
                    "🥛 Fresh Milk: ₹50/Litre - Rama's Farm",
                    "🥬 Organic Spinach: ₹10/bunch - Shyam's Garden",
                    "🥚 Desi Eggs: ₹6/piece - Village Poultry",
                    "🧺 Handmade Baskets: ₹150 - Craft Center"
                )
                "Business Directory" -> listOf(
                    "⚡ Electrician: Ravi - 9988776655",
                    "🚰 Plumber: Salim - 9988776644",
                    "🪚 Carpenter: Arjun - 9988776633",
                    "🧵 Tailor: Meena - 9988776622",
                    "🛠️ Mechanic: Bob - 9988776611"
                )
                "My Documents (Offline)" -> listOf(
                    "📄 Aadhaar Card: Scanned Copy (Local)",
                    "📄 Ration Card: #BPL-2024-X",
                    "📄 Voter ID: Available",
                    "📄 Land Passbook: Village Area Block A",
                    "💡 Note: These documents are stored offline for your safety."
                )
                else -> listOf("Information not available")
            }
        }

        rvInfo.adapter = InfoAdapter(data)
    }

    class InfoAdapter(private val list: List<String>) : RecyclerView.Adapter<InfoAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val text: TextView = view.findViewById(android.R.id.text1)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(android.R.layout.simple_list_item_1, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.text.text = list[position]
        }

        override fun getItemCount() = list.size
    }
}
