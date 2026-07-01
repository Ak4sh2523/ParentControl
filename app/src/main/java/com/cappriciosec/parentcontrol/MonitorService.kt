package com.cappriciosec.parentcontrol

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

class MonitorService : AccessibilityService() {

    private lateinit var familyManager: FamilyManager

    override fun onServiceConnected() {
        super.onServiceConnected()
        familyManager = FamilyManager(this)
        RiskDetector.init(this) // Pre-load the risky phrases
        Log.d("MonitorService", "Accessibility Service Connected")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.eventType == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            val typedText = event.text.joinToString(" ")
            Log.d("MonitorService", "Detected text: $typedText")
            
            if (RiskDetector.containsRisk(this, typedText)) {
                val familyId = familyManager.getFamilyId()
                Log.d("MonitorService", "Risk detected! Sending alert for Family ID: $familyId")

                if (familyId != null) {
                    FirebaseManager.sendAlert(familyId, "Risky text detected: $typedText")
                }
            }
        }
    }

    override fun onInterrupt() {
        Log.d("MonitorService", "Service Interrupted")
    }
}
