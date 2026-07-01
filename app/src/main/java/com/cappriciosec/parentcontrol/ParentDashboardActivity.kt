package com.cappriciosec.parentcontrol

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.cappriciosec.parentcontrol.databinding.ActivityParentBinding
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.ListenerRegistration

class ParentDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityParentBinding
    private lateinit var familyManager: FamilyManager
    private lateinit var adapter: AlertAdapter
    private var listenerRegistration: ListenerRegistration? = null
    private var isInitialLoad = true

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Log.d("ParentDashboard", "Notification permission granted")
        } else {
            Log.w("ParentDashboard", "Notification permission denied")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityParentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        familyManager = FamilyManager(this)

        NotificationHelper.createNotificationChannel(this)
        checkNotificationPermission()

        val familyId = (familyManager.getFamilyId() ?: "").trim()
        binding.tvFamilyId.text = "Family ID: $familyId"
        Log.d("ParentDashboard", "Starting listener for Family ID: '$familyId'")

        adapter = AlertAdapter(emptyList())
        binding.rvAlerts.layoutManager = LinearLayoutManager(this)
        binding.rvAlerts.adapter = adapter

        startListeningForAlerts(familyId)
    }

    private fun checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    private fun startListeningForAlerts(familyId: String) {
        listenerRegistration = FirebaseManager.getAlertsQuery(familyId)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.e("ParentDashboard", "Listen failed: ${e.message}", e)
                    return@addSnapshotListener
                }
                
                if (snapshot != null) {
                    Log.d("ParentDashboard", "Received ${snapshot.size()} documents from Firestore")
                    
                    // Show notifications for new alerts (only after initial load)
                    if (!isInitialLoad) {
                        for (dc in snapshot.documentChanges) {
                            if (dc.type == DocumentChange.Type.ADDED) {
                                val alert = dc.document.toObject(Alert::class.java)
                                NotificationHelper.showEmergencyNotification(this, alert.message)
                            }
                        }
                    }
                    isInitialLoad = false

                    val alerts = snapshot.documents.mapNotNull { doc ->
                        try {
                            doc.toObject(Alert::class.java)
                        } catch (ex: Exception) {
                            Log.e("ParentDashboard", "Mapping error for doc ${doc.id}: ${ex.message}")
                            null
                        }
                    }
                    
                    val sortedAlerts = alerts.sortedByDescending { it.timestamp }
                    adapter.updateAlerts(sortedAlerts)
                }
            }
    }

    override fun onDestroy() {
        super.onDestroy()
        listenerRegistration?.remove()
    }
}
