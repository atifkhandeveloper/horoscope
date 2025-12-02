package com.atifkhan.astrology.horoscope



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.google.android.material.button.MaterialButton

class PrivacyPolicyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy_policy)

        val tvPrivacyContent: TextView = findViewById(R.id.tvPrivacyContent)
        val btnBack: MaterialButton = findViewById(R.id.btnBack)

        // Example Privacy Policy text
        tvPrivacyContent.text = """
            Privacy Policy for AstroMaster
            
            Effective Date: December 2, 2025
            
            1. Information Collection
            AstroMaster does not collect any personal information. All input and processing happen locally on your device.
            
            2. Data Usage
            - No personal data is collected.
            - Horoscope, Compatibility, and Tarot calculations are generated algorithmically.
            - Preferences like Dark Mode are stored locally.
            
            3. Third-Party Services
            This app does not use analytics, ads, or external tracking.
            
            4. Changes to this Policy
            We may update this privacy policy from time to time. Changes will be effective immediately upon posting in the app.
            
            5. Contact
            For any questions about this privacy policy, contact us.
        """.trimIndent()

        // Back button closes the activity
        btnBack.setOnClickListener {
            finish()
        }
    }
}
