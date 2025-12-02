package com.atifkhan.astrology.horoscope


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        CoroutineScope(Dispatchers.Main).launch {
            delay(2500) // 2.5 seconds splash
            val prefs = getSharedPreferences("astro_prefs", MODE_PRIVATE)
            val firstLaunch = prefs.getBoolean("firstLaunch", true)
            if (firstLaunch) {
                startActivity(Intent(this@SplashActivity, OnboardingActivity::class.java))
                prefs.edit().putBoolean("firstLaunch", false).apply()
            } else {
                startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            }
            finish()
        }
    }
}
