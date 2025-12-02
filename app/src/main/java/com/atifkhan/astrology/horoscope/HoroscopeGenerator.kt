package com.atifkhan.astrology.horoscope


import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import kotlin.random.Random

object HoroscopeGenerator {

    private val starters = listOf(
        "Today is a great day to",
        "You might find yourself",
        "Expect to",
        "A surprising event will",
        "Energy flows your way and you will"
    )

    private val actions = listOf(
        "focus on your work.",
        "meet someone important.",
        "learn something new.",
        "solve a lingering problem.",
        "take a bold step forward.",
        "reconnect with an old friend.",
        "have fun and enjoy life."
    )

    private val advice = listOf(
        "Your lucky number is",
        "Your lucky color is",
        "Today is perfect for",
        "Avoid conflicts with",
        "Take care of your health, especially",
        "Good news may come through"
    )

    private val numbers = (1..99).toList()
    private val colors = listOf("Red", "Blue", "Green", "Yellow", "Purple", "Orange", "Pink")

    @RequiresApi(Build.VERSION_CODES.O)
    fun generateHoroscope(sign: String): Map<String, String> {
        // Seed random generator so horoscope is consistent per day
        val daySeed = LocalDate.now().dayOfYear + sign.hashCode()
        val random = Random(daySeed)

        val starter = starters.random(random)
        val action = actions.random(random)
        val adviceText = advice.random(random)
        val luckyNumber = numbers.random(random)
        val luckyColor = colors.random(random)

        val horoscopeText = "$starter $action $adviceText."

        return mapOf(
            "sign" to sign,
            "horoscope" to horoscopeText,
            "lucky_number" to luckyNumber.toString(),
            "lucky_color" to luckyColor
        )
    }
}
