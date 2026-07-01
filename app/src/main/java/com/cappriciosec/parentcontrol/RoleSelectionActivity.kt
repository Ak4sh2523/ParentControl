package com.cappriciosec.parentcontrol

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import com.cappriciosec.parentcontrol.databinding.ActivityRoleBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class RoleSelectionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRoleBinding
    private lateinit var familyManager: FamilyManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRoleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        familyManager = FamilyManager(this)

        binding.btnParent.setOnClickListener { showFamilyIdDialog(FamilyManager.ROLE_PARENT) }
        binding.btnChild.setOnClickListener { showFamilyIdDialog(FamilyManager.ROLE_CHILD) }
        
        // Also handle the card clicks for better UX
        binding.cardParent.setOnClickListener { showFamilyIdDialog(FamilyManager.ROLE_PARENT) }
        binding.cardChild.setOnClickListener { showFamilyIdDialog(FamilyManager.ROLE_CHILD) }
    }

    private fun showFamilyIdDialog(role: String) {
        val container = FrameLayout(this)
        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(48, 24, 48, 24)
        
        val input = EditText(this)
        input.layoutParams = params
        input.hint = "Example: family-123"
        
        container.addView(input)
        
        MaterialAlertDialogBuilder(this)
            .setTitle("Enter Family ID")
            .setMessage("Use the same ID on all family devices to stay connected.")
            .setView(container)
            .setPositiveButton("Connect") { _, _ ->
                val familyId = input.text.toString().trim()
                if (familyId.isNotEmpty()) {
                    familyManager.setRole(role)
                    familyManager.setFamilyId(familyId)
                    
                    // If Parent, start the global background listener immediately
                    if (role == FamilyManager.ROLE_PARENT) {
                        (application as? ParentApplication)?.startAlertService()
                    }

                    navigateToDashboard(role)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun navigateToDashboard(role: String) {
        val intent = if (role == FamilyManager.ROLE_PARENT) {
            Intent(this, ParentDashboardActivity::class.java)
        } else {
            Intent(this, ChildActivity::class.java)
        }
        startActivity(intent)
        finish()
    }
}
