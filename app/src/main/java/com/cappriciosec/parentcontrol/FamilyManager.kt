package com.cappriciosec.parentcontrol

import android.content.Context
import android.content.SharedPreferences

class FamilyManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("FamilyPrefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_FAMILY_ID = "family_id"
        const val KEY_ROLE = "role"
        const val ROLE_PARENT = "PARENT"
        const val ROLE_CHILD = "CHILD"
    }

    fun setFamilyId(id: String) {
        prefs.edit().putString(KEY_FAMILY_ID, id).apply()
    }

    fun getFamilyId(): String? = prefs.getString(KEY_FAMILY_ID, null)

    fun setRole(role: String) {
        prefs.edit().putString(KEY_ROLE, role).apply()
    }

    fun getRole(): String? = prefs.getString(KEY_ROLE, null)

    fun isConfigured(): Boolean = getFamilyId() != null && getRole() != null
}