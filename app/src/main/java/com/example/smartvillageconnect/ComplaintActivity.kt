package com.example.smartvillageconnect

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ComplaintActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_complaint)

        val spinner = findViewById<Spinner>(R.id.spinnerCategory)
        val etTitle = findViewById<TextInputEditText>(R.id.etTitle)
        val etWard = findViewById<TextInputEditText>(R.id.etWard)
        val btnSubmit = findViewById<MaterialButton>(R.id.btnSubmitComplaint)
        val tvStatus = findViewById<TextView>(R.id.tvComplaintStatus)

        val categories = arrayOf("Street Light", "Water Supply", "Waste Management", "Road Repair")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        btnSubmit.setOnClickListener {
            if (etTitle.text!!.isNotEmpty() && etWard.text!!.isNotEmpty()) {
                tvStatus.text = """
                    ✅ Complaint Submitted
                    ID: CMP${(100..999).random()}
                    Status: Pending Verification
                """.trimIndent()
                tvStatus.visibility = View.VISIBLE
                Toast.makeText(this, "Complaint Registered Successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
