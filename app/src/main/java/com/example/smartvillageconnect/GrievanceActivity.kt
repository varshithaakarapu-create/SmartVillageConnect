package com.example.smartvillageconnect

import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class GrievanceActivity : AppCompatActivity() {

    private lateinit var ivPreview: ImageView
    private lateinit var cardCapture: MaterialCardView
    private lateinit var btnSubmit: MaterialButton

    private val takePictureLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val imageBitmap = result.data?.extras?.get("data") as? Bitmap
            ivPreview.setImageBitmap(imageBitmap)
            ivPreview.scaleType = ImageView.ScaleType.CENTER_CROP
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_grievance)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        ivPreview = findViewById(R.id.ivPreview)
        cardCapture = findViewById(R.id.cardCapture)
        btnSubmit = findViewById(R.id.btnSubmit)

        cardCapture.setOnClickListener {
            val takePictureIntent = android.content.Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            try {
                takePictureLauncher.launch(takePictureIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Camera not available", Toast.LENGTH_SHORT).show()
            }
        }

        btnSubmit.setOnClickListener {
            Toast.makeText(this, "Submitting report with GPS coordinates...", Toast.LENGTH_LONG).show()
            // In a real app, send data to server here
            finish()
        }
    }
}
