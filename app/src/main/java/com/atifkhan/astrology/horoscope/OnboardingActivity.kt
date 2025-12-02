package com.atifkhan.astrology.horoscope


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val btnNext: Button = findViewById(R.id.btnNext)

        val pages = listOf(
            "Daily Horoscope",
            "Zodiac Compatibility",
            "Tarot Card Reading",
            "Settings & Dark Mode"
        )
        val adapter = OnboardingAdapter(pages)
        viewPager.adapter = adapter

        btnNext.setOnClickListener {
            if (viewPager.currentItem < pages.size - 1) {
                viewPager.currentItem += 1
            } else {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}
