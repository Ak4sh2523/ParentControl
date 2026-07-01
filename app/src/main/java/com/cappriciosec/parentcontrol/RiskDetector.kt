package com.cappriciosec.parentcontrol

import android.content.Context
import android.util.Log
import java.io.BufferedReader
import java.io.InputStreamReader

object RiskDetector {
    private var riskyPhrases: List<String> = emptyList()

    fun init(context: Context) {
        if (riskyPhrases.isNotEmpty()) return
        
        try {
            val phrases = mutableListOf<String>()
            val inputStream = context.assets.open("risky_phrases.txt")
            val reader = BufferedReader(InputStreamReader(inputStream))
            
            var line: String? = reader.readLine()
            while (line != null) {
                if (line.trim().isNotEmpty()) {
                    phrases.add(line.trim().lowercase())
                }
                line = reader.readLine()
            }
            reader.close()
            riskyPhrases = phrases
            Log.d("RiskDetector", "Loaded ${riskyPhrases.size} risky phrases from assets")
        } catch (e: Exception) {
            Log.e("RiskDetector", "Error loading risky phrases", e)
            // Fallback to hardcoded defaults if file reading fails
            riskyPhrases = listOf("suicide", "kill myself", "i want to die")
        }
    }

    fun containsRisk(context: Context, text: String): Boolean {
        if (riskyPhrases.isEmpty()) {
            init(context)
        }
        
        val lowerText = text.lowercase()
        return riskyPhrases.any { phrase -> 
            lowerText.contains(phrase)
        }
    }
}
