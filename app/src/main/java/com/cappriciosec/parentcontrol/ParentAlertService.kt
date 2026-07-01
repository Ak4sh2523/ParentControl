package com.cappriciosec.parentcontrol

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.ListenerRegistration

class ParentAlertService : Service() {
    private lateinit var familyManager: FamilyManager
    private var listenerRegistration: ListenerRegistration? = null
    private var isInitialLoad = true

    companion object {
        private const val NOTIFICATION_ID = 1001
    }

    override fun onCreate() {
        super.onCreate()
        Log.d("ParentAlertService", "Service onCreate")
        familyManager = FamilyManager(this)
        
        val notification = createForegroundNotification()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val serviceType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
            } else {
                0
            }
            try {
                startForeground(NOTIFICATION_ID, notification, serviceType)
            } catch (e: Exception) {
                Log.e("ParentAlertService", "Error starting foreground service: ${e.message}")
                // Fallback
                startForeground(NOTIFICATION_ID, notification)
            }
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
        
        startAlertListener()
    }

    private fun createForegroundNotification(): Notification {
        NotificationHelper.createNotificationChannel(this)
        
        return NotificationCompat.Builder(this, "emergency_alerts")
            .setContentTitle("MentalGuard Protection")
            .setContentText("Monitoring for alerts in the background...")
            .setSmallIcon(android.R.drawable.ic_lock_idle_lock)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .build()
    }

    private fun startAlertListener() {
        val familyId = familyManager.getFamilyId() ?: return
        Log.d("ParentAlertService", "Starting alert listener for: $familyId")

        listenerRegistration = FirebaseManager.getAlertsQuery(familyId)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.e("ParentAlertService", "Listen failed: ${e.message}")
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    Log.d("ParentAlertService", "Snapshot received. isInitialLoad=$isInitialLoad")
                    if (!isInitialLoad) {
                        for (dc in snapshot.documentChanges) {
                            if (dc.type == DocumentChange.Type.ADDED) {
                                val alert = dc.document.toObject(Alert::class.java)
                                Log.d("ParentAlertService", "New alert detected: ${alert.message}")
                                NotificationHelper.showEmergencyNotification(this, alert.message)
                            }
                        }
                    }
                    isInitialLoad = false
                }
            }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("ParentAlertService", "Service onStartCommand")
        return START_STICKY
    }

    override fun onDestroy() {
        Log.d("ParentAlertService", "Service onDestroy")
        super.onDestroy()
        listenerRegistration?.remove()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
