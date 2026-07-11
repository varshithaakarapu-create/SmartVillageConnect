package com.example.smartvillageconnect

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class HealthcareActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_healthcare)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        setupEmergencyButtons()
        setupHealthCenters()
        setupDoctors()
        setupHealthCamps()
        setupAdditionalFeatures()
    }

    private fun setupEmergencyButtons() {
        findViewById<MaterialButton>(R.id.btnCallAmbulance).setOnClickListener { makeCall("108") }
        findViewById<MaterialButton>(R.id.btnPolice).setOnClickListener { makeCall("100") }
        findViewById<MaterialButton>(R.id.btnFire).setOnClickListener { makeCall("101") }
        findViewById<MaterialButton>(R.id.btnWomen).setOnClickListener { makeCall("1091") }
        findViewById<MaterialButton>(R.id.btnChild).setOnClickListener { makeCall("1098") }
    }

    private fun makeCall(number: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:$number")
        startActivity(intent)
    }

    private fun setupHealthCenters() {
        val rv = findViewById<RecyclerView>(R.id.rvHealthCenters)
        val data = listOf(
            HealthCenter("Primary Health Centre (PHC)", "Village West Entrance", "011-2345678", "24 Hours"),
            HealthCenter("Government Hospital", "Tehsil Road, 5km away", "011-8765432", "9 AM - 8 PM"),
            HealthCenter("City Life Pharmacy", "Main Market Shop #4", "9876543210", "8 AM - 10 PM")
        )
        rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rv.adapter = GenericAdapter(data, R.layout.item_health_center) { view, item ->
            view.findViewById<TextView>(R.id.tvName).text = item.name
            view.findViewById<TextView>(R.id.tvAddress).text = item.address
            view.findViewById<MaterialButton>(R.id.btnMap).setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=${item.address}"))
                startActivity(intent)
            }
        }
    }

    private fun setupDoctors() {
        val rv = findViewById<RecyclerView>(R.id.rvDoctors)
        val data = listOf(
            Doctor("Dr. Ravi", "General Physician", "9:00 AM – 1:00 PM", "9988776655"),
            Doctor("Dr. Priya", "Pediatrician", "2:00 PM – 6:00 PM", "9988776644")
        )
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = GenericAdapter(data, R.layout.item_doctor) { view, item ->
            view.findViewById<TextView>(R.id.tvDrName).text = item.name
            view.findViewById<TextView>(R.id.tvSpecialization).text = item.specialization
            view.findViewById<TextView>(R.id.tvTime).text = item.availableTime
            view.findViewById<MaterialButton>(R.id.btnCallDr).setOnClickListener { makeCall(item.phone) }
        }
    }

    private fun setupHealthCamps() {
        val rv = findViewById<RecyclerView>(R.id.rvHealthCamps)
        val data = listOf(
            HealthCamp("Free Eye Check-up", "15 June 2024", "10 AM - 4 PM", "Panchayat Bhawan"),
            HealthCamp("Blood Donation", "20 June 2024", "9 AM - 2 PM", "Government School")
        )
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = GenericAdapter(data, R.layout.item_health_camp) { view, item ->
            view.findViewById<TextView>(R.id.tvCampTitle).text = item.title
            view.findViewById<TextView>(R.id.tvCampDate).text = "${item.date} | ${item.time}"
            view.findViewById<TextView>(R.id.tvCampVenue).text = item.venue
        }
    }

    private fun setupAdditionalFeatures() {
        findViewById<View>(R.id.cardVaccination).setOnClickListener {
            openSimpleList("Vaccination Schedule", listOf("BCG: At Birth", "OPV: At Birth", "Pentavalent: 6, 10, 14 Weeks", "Measles: 9 Months"))
        }
        findViewById<View>(R.id.cardMaternal).setOnClickListener {
            openSimpleList("Maternal Care", listOf("Pregnancy check-ups", "Nutrition Guide", "Government Schemes", "Immunization"))
        }
        findViewById<View>(R.id.cardMedicine).setOnClickListener {
            openSimpleList("Medicine Information", listOf("Paracetamol: Pain & Fever", "Cetirizine: Allergies", "ORS: Dehydration", "Note: Consult doctor before use."))
        }
        findViewById<MaterialButton>(R.id.btnBloodDonors).setOnClickListener {
            Toast.makeText(this, "Opening Blood Donor Directory...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openSimpleList(title: String, items: List<String>) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", title)
        intent.putStringArrayListExtra("INFO_DATA", ArrayList(items))
        startActivity(intent)
    }

    class GenericAdapter<T>(
        private val items: List<T>,
        private val layoutId: Int,
        private val bind: (View, T) -> Unit
    ) : RecyclerView.Adapter<GenericAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view)
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            ViewHolder(LayoutInflater.from(parent.context).inflate(layoutId, parent, false))
        override fun onBindViewHolder(holder: ViewHolder, position: Int) = bind(holder.itemView, items[position])
        override fun getItemCount() = items.size
    }
}
