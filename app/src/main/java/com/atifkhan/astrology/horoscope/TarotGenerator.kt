package com.atifkhan.astrology.horoscope


import kotlin.random.Random

data class TarotCard(val name: String, val meaning: String)

object TarotGenerator {
    private val tarotDeck = listOf(
        TarotCard("The Fool","New beginnings, optimism, trust in life."),
        TarotCard("The Magician","Skill, logic, concentration, action."),
        TarotCard("The High Priestess","Intuition, secrets, mystery."),
        TarotCard("The Empress","Fertility, creativity, growth."),
        TarotCard("The Emperor","Authority, structure, stability."),
        TarotCard("The Lovers","Love, harmony, partnership.")
        // Add all 78 cards if desired
    )

    fun drawThreeCards(): List<TarotCard> = tarotDeck.shuffled().take(3)
}
