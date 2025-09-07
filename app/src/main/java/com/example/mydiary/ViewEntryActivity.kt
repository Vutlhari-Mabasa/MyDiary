package com.example.mydiary

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ViewEntryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_entry)

        val tvTitle: TextView = findViewById(R.id.tvTitle)
        val tvContent: TextView = findViewById(R.id.tvContent)
        val tvTimestamp: TextView = findViewById(R.id.tvTimestamp)

        val title = intent.getStringExtra("title")
        val content = intent.getStringExtra("content")
        val timestamp = intent.getStringExtra("timestamp")

        tvTitle.text = title
        tvContent.text = content
        tvTimestamp.text = "Saved on: $timestamp"
    }
}

