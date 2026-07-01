package com.cappriciosec.parentcontrol

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val familyManager = FamilyManager(this)
        
        if (familyManager.isConfigured()) {
            val role = familyManager.getRole()
            val intent = if (role == FamilyManager.ROLE_PARENT) {
                Intent(this, ParentDashboardActivity::class.java)
            } else {
                Intent(this, ChildActivity::class.java)
            }
            startActivity(intent)
        } else {
            startActivity(Intent(this, RoleSelectionActivity::class.java))
        }
        finish()
    }
}