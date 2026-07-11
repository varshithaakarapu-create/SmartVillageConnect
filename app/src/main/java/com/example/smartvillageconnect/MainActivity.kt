package com.example.smartvillageconnect

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import java.util.Locale

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var rvDashboard: RecyclerView
    private lateinit var btnVoiceAssistant: MaterialButton
    private lateinit var tvWeather: android.widget.TextView
    private lateinit var tvArea: android.widget.TextView
    private lateinit var tts: TextToSpeech

    private val voiceRecognitionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val results = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spokenText = results?.get(0) ?: ""
            handleVoiceCommand(spokenText)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvWeather = findViewById(R.id.tvWeather)
        tvArea = findViewById(R.id.tvArea)
        tts = TextToSpeech(this, this)
        setupAreaSelector()
        setupDashboard()
        setupVoiceAssistant()
        setupEmergency()
        setupSearchBar()
    }

    private fun setupSearchBar() {
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = v.text.toString().lowercase()
                handleSearch(query)
                true
            } else false
        }
    }

    private fun handleSearch(query: String) {
        when {
            query.contains("hospital") || query.contains("doctor") -> startActivity(Intent(this, HealthcareActivity::class.java))
            query.contains("rice") || query.contains("mandi") || query.contains("price") -> startActivity(Intent(this, EMandiActivity::class.java))
            query.contains("bus") -> startActivity(Intent(this, BusTimingsActivity::class.java))
            query.contains("water") -> startActivity(Intent(this, WaterScheduleActivity::class.java))
            query.contains("scheme") -> startActivity(Intent(this, GovernmentSchemesActivity::class.java))
            query.contains("crop") || query.contains("farming") -> startActivity(Intent(this, AgricultureActivity::class.java))
            else -> Toast.makeText(this, "No specific results for '$query'. Try 'hospital' or 'paddy price'.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.getDefault()
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }

    private fun setupAreaSelector() {
        val areas = arrayOf("North Village", "South Village", "Market Area", "Farm Zone")
        val weatherInfo = mapOf(
            "North Village" to "28°C • Cloudy",
            "South Village" to "30°C • Sunny",
            "Market Area" to "32°C • Humid",
            "Farm Zone" to "26°C • Light Rain"
        )
        
        findViewById<android.view.View>(R.id.layoutAreaSelector).setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Select Your Area")
                .setItems(areas) { _, which ->
                    val selected = areas[which]
                    tvArea.text = selected
                    tvWeather.text = weatherInfo[selected]
                    Toast.makeText(this, "Climate updated for $selected", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }

    private fun setupEmergency() {
        findViewById<MaterialButton>(R.id.fabEmergency).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:108")
            startActivity(intent)
        }
    }

    private fun setupDashboard() {
        rvDashboard = findViewById(R.id.rvDashboard)
        val items = listOf(
            DashboardItem("Agriculture Tips", android.R.drawable.ic_menu_myplaces, 1),
            DashboardItem("E-Mandi", android.R.drawable.ic_menu_view, 2),
            DashboardItem("Water Schedule", android.R.drawable.ic_menu_edit, 8),
            DashboardItem("Bus Timings", android.R.drawable.ic_menu_agenda, 9),
            DashboardItem("Healthcare", android.R.drawable.ic_menu_add, 4),
            DashboardItem("Grievance", android.R.drawable.ic_menu_report_image, 5),
            DashboardItem("Notice Board", android.R.drawable.ic_menu_today, 7),
            DashboardItem("Govt Schemes", android.R.drawable.ic_menu_info_details, 6),
            DashboardItem("Village Info", android.R.drawable.ic_menu_mapmode, 10),
            DashboardItem("Lost & Found", android.R.drawable.ic_menu_help, 12),
            DashboardItem("Marketplace", android.R.drawable.ic_menu_gallery, 13),
            DashboardItem("Business Dir", android.R.drawable.ic_menu_call, 14),
            DashboardItem("My Documents", android.R.drawable.ic_menu_save, 15),
            DashboardItem("My Profile", android.R.drawable.ic_menu_myplaces, 11)
        )

        rvDashboard.layoutManager = GridLayoutManager(this, 2)
        rvDashboard.adapter = DashboardAdapter(items) { item ->
            when (item.id) {
                1 -> startActivity(Intent(this, AgricultureActivity::class.java))
                2 -> startActivity(Intent(this, EMandiActivity::class.java))
                4 -> startActivity(Intent(this, HealthcareActivity::class.java))
                5 -> startActivity(Intent(this, ComplaintActivity::class.java))
                7 -> startActivity(Intent(this, NoticeBoardActivity::class.java))
                8 -> startActivity(Intent(this, WaterScheduleActivity::class.java))
                9 -> startActivity(Intent(this, BusTimingsActivity::class.java))
                6 -> startActivity(Intent(this, GovernmentSchemesActivity::class.java))
                10 -> startActivity(Intent(this, VillageInfoActivity::class.java))
                11 -> startActivity(Intent(this, ProfileActivity::class.java))
                12 -> openInfoActivity("Lost & Found")
                13 -> openInfoActivity("Village Marketplace")
                14 -> openInfoActivity("Business Directory")
                15 -> openInfoActivity("My Documents (Offline)")
                else -> Toast.makeText(this, "Opening ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openInfoActivity(type: String) {
        val intent = Intent(this, SimpleInfoActivity::class.java)
        intent.putExtra("INFO_TYPE", type)
        startActivity(intent)
    }

    private fun setupVoiceAssistant() {
        btnVoiceAssistant = findViewById(R.id.btnVoiceAssistant)
        btnVoiceAssistant.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
                putExtra(RecognizerIntent.EXTRA_PROMPT, "How can I help you today?")
            }
            try {
                voiceRecognitionLauncher.launch(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Voice recognition not supported", Toast.LENGTH_SHORT).show()
                // Fallback to chat if voice fails
                startActivity(Intent(this, ChatActivity::class.java))
            }
        }
    }

    private fun handleVoiceCommand(command: String) {
        val lowerCommand = command.lowercase()
        var targetActivity: Class<*>? = null
        
        val response = when {
            lowerCommand.contains("agriculture") || lowerCommand.contains("farming") || lowerCommand.contains("crop") -> {
                targetActivity = AgricultureActivity::class.java
                "Opening Agriculture section. You can check crop advisors and seasonal calendars there."
            }
            lowerCommand.contains("mandi") || lowerCommand.contains("paddy") || lowerCommand.contains("price") || lowerCommand.contains("sell") -> {
                targetActivity = EMandiActivity::class.java
                "Today's Paddy Price is 2,300 rupees per quintal. Opening E-Mandi for more prices."
            }
            lowerCommand.contains("complain") || lowerCommand.contains("problem") || lowerCommand.contains("grievance") || lowerCommand.contains("report") -> {
                targetActivity = GrievanceActivity::class.java
                "Opening the Grievance Portal. You can report issues with photos here."
            }
            lowerCommand.contains("weather") || lowerCommand.contains("climate") -> {
                "The current climate in ${tvArea.text} is ${tvWeather.text}."
            }
            lowerCommand.contains("health") || lowerCommand.contains("doctor") || lowerCommand.contains("hospital") || lowerCommand.contains("ambulance") || lowerCommand.contains("medical") || lowerCommand.contains("emergency") -> {
                targetActivity = HealthcareActivity::class.java
                "Opening Healthcare Services. For emergencies, call 108. There are 2 doctors available today."
            }
            lowerCommand.contains("notice") || lowerCommand.contains("announcement") || lowerCommand.contains("board") -> {
                targetActivity = NoticeBoardActivity::class.java
                "Opening the Village Notice Board. You have 4 new announcements today."
            }
            lowerCommand.contains("water") || lowerCommand.contains("supply") || lowerCommand.contains("tank") -> {
                targetActivity = WaterScheduleActivity::class.java
                "Opening Water Schedule. Next supply for Ward 1 starts in 2 hours."
            }
            lowerCommand.contains("bus") || lowerCommand.contains("travel") || lowerCommand.contains("timing") || lowerCommand.contains("transport") -> {
                targetActivity = BusTimingsActivity::class.java
                "Opening Bus Timings. The next bus to Town departs at 9:00 AM."
            }
            lowerCommand.contains("scheme") || lowerCommand.contains("government") || lowerCommand.contains("eligibility") || lowerCommand.contains("help") -> {
                targetActivity = GovernmentSchemesActivity::class.java
                "Opening Government Schemes. You can check your eligibility for PM-KISAN and other benefits."
            }
            else -> {
                "I'm not sure about that. Try asking about mandi prices, water schedule, bus timings, or healthcare."
            }
        }
        
        Toast.makeText(this, response, Toast.LENGTH_LONG).show()
        tts.speak(response, TextToSpeech.QUEUE_FLUSH, null, "")
        
        targetActivity?.let {
            startActivity(Intent(this, it))
        }
    }
}
