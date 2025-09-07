package com.example.mydiary


import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.DateFormat

class DiaryAdapter(private val entries: List<DiaryEntry>) :
    RecyclerView.Adapter<DiaryAdapter.DiaryViewHolder>() {

    inner class DiaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvTimestamp: TextView = itemView.findViewById(R.id.tvTimestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_view_entry, parent, false)
        return DiaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DiaryViewHolder, position: Int) {
        val entry = entries[position]

        holder.tvTitle.text = entry.title
        // show first 50 chars of content
        holder.tvContent.text = if (entry.content.length > 50) {
            entry.content.substring(0, 50) + "..."
        } else {
            entry.content
        }
        holder.tvTimestamp.text = DateFormat.getDateTimeInstance().format(entry.timestamp)

        // Open full entry on click
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, ViewEntryActivity::class.java).apply {
                putExtra("title", entry.title)
                putExtra("content", entry.content)
                putExtra("timestamp", DateFormat.getDateTimeInstance().format(entry.timestamp))
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = entries.size
}
