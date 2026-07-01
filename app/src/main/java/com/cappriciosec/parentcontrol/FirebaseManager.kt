package com.cappriciosec.parentcontrol

import android.util.Log
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

object FirebaseManager {
    private val db = FirebaseFirestore.getInstance()

    fun sendAlert(familyId: String, message: String) {
        val alert = hashMapOf(
            "familyId" to familyId.trim(), // Trim to prevent space issues
            "message" to message,
            "timestamp" to Timestamp.now()
        )
        db.collection("alerts").add(alert)
            .addOnSuccessListener { Log.d("FirebaseManager", "Alert successfully sent!") }
            .addOnFailureListener { e -> Log.e("FirebaseManager", "Error sending alert", e) }
    }

    fun getAlertsQuery(familyId: String): Query {
        // Temporarily removed .orderBy to check if it's an index issue
        return db.collection("alerts")
            .whereEqualTo("familyId", familyId.trim())
    }
}
