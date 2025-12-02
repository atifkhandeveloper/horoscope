package com.atifkhan.astrology.horoscope


object CompatibilityChecker {

    private val compatibilityTips = listOf(
        "Great energy together.",
        "Watch out for misunderstandings.",
        "Balance is key today.",
        "You complement each other well.",
        "Patience will improve harmony."
    )

    fun checkCompatibility(sign1: String, sign2: String): Map<String, String> {
        // Generate a random score between 50 and 100
        val score = (50..100).random()

        // Pick a random tip
        val tip = compatibilityTips.random()

        return mapOf(
            "sign1" to sign1,
            "sign2" to sign2,
            "score" to "$score%",
            "tip" to tip
        )
    }
}
