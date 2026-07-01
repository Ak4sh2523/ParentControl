package com.cappriciosec.parentcontrol

import android.app.Application
import android.content.Intent
import android.os.Build
import android.util.Log

class ParentApplication : Application() {
    private lateinit var familyManager: FamilyManager

    override fun onCreate() {
        super.onCreate()
        familyManager = FamilyManager(this)
        NotificationHelper.createNotificationChannel(this)

        // If the device is configured as a parent, start the foreground service
        if (familyManager.isConfigured() && familyManager.getRole() == FamilyManager.ROLE_PARENT) {
            startAlertService()
        }
    }

    fun startAlertService() {
        val intent = Intent(this, ParentAlertService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
        Log.d("ParentApplication", "Foreground Alert Service requested to start")
    }
}
