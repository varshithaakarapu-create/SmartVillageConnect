package com.example.smartvillageconnect

import android.os.Bundle
import android.speech.tts.TextToSpeech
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
import java.util.Locale

class NoticeBoardActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var rvNotices: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notices)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        tts = TextToSpeech(this, this)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        rvNotices = findViewById(R.id.rvNotices)
        val notices = listOf(
            Notice("ఆరోగ్య శిబిరం (Health Camp)", "28 May 2024", "ఈ నెల 28న పాఠశాల ప్రాంగణంలో ఉచిత ఆరోగ్య శిబిరం ఉదయం 10 నుండి సాయంత్రం 4 వరకు నిర్వహించబడుతుంది."),
            Notice("కొత్త సబ్సిడీ (New Subsidy)", "25 May 2024", "రైతులు ఇప్పుడు స్థానిక కార్యాలయంలో కొత్త సోలార్ పంప్ సబ్సిడీ కోసం దరఖాస్తు చేసుకోవచ్చు."),
            Notice("నీటి సరఫరా (Water Supply)", "24 May 2024", "నిర్వహణ పనుల కారణంగా రేపు ఉదయం 8 నుండి మధ్యాహ్నం 12 వరకు నీటి సరఫరా నిలిపివేయబడుతుంది."),
            Notice("గ్రామ జాతర (Village Fair)", "20 May 2024", "వచ్చే సోమవారం నుండి వార్షిక గ్రామ జాతర ప్రారంభమవుతుంది. అందరికీ ఆహ్వానం!")
        )

        rvNotices.layoutManager = LinearLayoutManager(this)
        rvNotices.adapter = NoticeAdapter(notices) { content ->
            tts.speak(content, TextToSpeech.QUEUE_FLUSH, null, "")
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale("te", "IN")) // Set language to Telugu
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(this, "Telugu language is not supported on this device", Toast.LENGTH_SHORT).show()
                tts.language = Locale.getDefault()
            }
        }
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }

    class NoticeAdapter(
        private val notices: List<Notice>,
        private val onListenClick: (String) -> Unit
    ) : RecyclerView.Adapter<NoticeAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvDate: TextView = view.findViewById(R.id.tvDate)
            val tvTitle: TextView = view.findViewById(R.id.tvNoticeTitle)
            val tvContent: TextView = view.findViewById(R.id.tvNoticeContent)
            val btnListen: MaterialButton = view.findViewById(R.id.btnListen)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_notice, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val notice = notices[position]
            holder.tvDate.text = notice.date
            holder.tvTitle.text = notice.title
            holder.tvContent.text = notice.content
            holder.btnListen.setOnClickListener { onListenClick(notice.content) }
        }

        override fun getItemCount() = notices.size
    }
}
