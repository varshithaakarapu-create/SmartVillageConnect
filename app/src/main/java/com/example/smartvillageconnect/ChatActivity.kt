package com.example.smartvillageconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartvillageconnect.databinding.ActivityChatBinding

class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        adapter = ChatAdapter(messages)
        binding.rvChat.layoutManager = LinearLayoutManager(this)
        binding.rvChat.adapter = adapter

        binding.btnSend.setOnClickListener {
            val text = binding.etMessage.text.toString()
            if (text.isNotEmpty()) {
                addMessage(ChatMessage(text, true))
                binding.etMessage.text.clear()
                getAIResponse(text)
            }
        }
    }

    private fun addMessage(message: ChatMessage) {
        messages.add(message)
        adapter.notifyItemInserted(messages.size - 1)
        binding.rvChat.scrollToPosition(messages.size - 1)
    }

    private fun getAIResponse(userText: String) {
        val lowerText = userText.lowercase()
        val response = when {
            lowerText.contains("water") -> "Today's Water Timing for Ward 1 is 6:00 AM to 8:00 AM. Ward 2 is 5:00 PM."
            lowerText.contains("bus") && lowerText.contains("hyderabad") -> "Bus 101 to Hyderabad departs at 7:00 AM from Main Stand."
            lowerText.contains("rice") || lowerText.contains("price") -> "Today's Rice price is ₹2,300 per Quintal at the local Mandi."
            lowerText.contains("hospital") -> "The nearest hospital is the Primary Health Centre at Village West. It is 1km away."
            lowerText.contains("scheme") || lowerText.contains("kisan") -> "You can apply for PM-Kisan if you have land records and Aadhaar. Benefit is ₹6,000/year."
            lowerText.contains("weather") -> "Today's weather is 31°C with 40% chance of rain. Good day for sowing!"
            lowerText.contains("hi") || lowerText.contains("hello") -> "Namaste! I am your Village Assistant. How can I help you today?"
            else -> "I can help with bus timings, water schedule, mandi prices, and hospital info. Ask me anything!"
        }
        addMessage(ChatMessage(response, false))
    }

    data class ChatMessage(val text: String, val isUser: Boolean)

    class ChatAdapter(private val list: List<ChatMessage>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
        override fun getItemViewType(position: Int) = if (list[position].isUser) 1 else 0

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val layout = if (viewType == 1) android.R.layout.simple_list_item_1 else android.R.layout.simple_list_item_1
            val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
            return object : RecyclerView.ViewHolder(view) {}
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
            (holder.itemView as TextView).text = list[position].text
            if (list[position].isUser) {
                holder.itemView.setBackgroundColor(0xFFE3F2FD.toInt())
            } else {
                holder.itemView.setBackgroundColor(0xFFF1F1F1.toInt())
            }
        }

        override fun getItemCount() = list.size
    }
}
