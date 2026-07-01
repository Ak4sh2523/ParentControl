package com.cappriciosec.parentcontrol

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Timestamp
import java.text.SimpleDateFormat
import java.util.*

data class Alert(
    val familyId: String = "",
    val message: String = "",
    val timestamp: Timestamp = Timestamp.now()
)

class AlertAdapter(private var alerts: List<Alert>) : RecyclerView.Adapter<AlertAdapter.AlertViewHolder>() {

    class AlertViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val message: TextView = view.findViewById(R.id.tvAlertMessage)
        val timestamp: TextView = view.findViewById(R.id.tvTimestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.alert_item, parent, false)
        return AlertViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlertViewHolder, position: Int) {
        val alert = alerts[position]
        holder.message.text = alert.message
        
        val date = alert.timestamp.toDate()
        val format = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
        holder.timestamp.text = format.format(date)
    }

    override fun getItemCount() = alerts.size

    fun updateAlerts(newAlerts: List<Alert>) {
        this.alerts = newAlerts
        notifyDataSetChanged()
    }
}
