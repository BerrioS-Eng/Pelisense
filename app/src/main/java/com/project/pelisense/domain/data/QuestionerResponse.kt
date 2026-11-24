package com.project.pelisense.domain.data

import kotlinx.serialization.Serializable

@Serializable
enum class Feelings(val emoji: String) {
    HAPPY("😊"),
    SAD("☹️"),
    STRESSED( "😵"),
    BORED("😐"),
    ANXIOUS("😟"),
    ANGRY("😡"),
    NOSTALGIC("⌛"),
    ROMANTIC("💙"),
    EXCITED("🎉"),
    RELAXED("🧘"),
    LONELY("👤"),
    ENERGETIC("⚡")
}

@Serializable
enum class Tone {
    POSITIVE,
    DARK
}

@Serializable
enum class EnergyLevel {
    CALM,
    INTENSE
}

@Serializable
data class QuestionerResponse(
    val feelings: List<Feelings> = listOf(),
    val tone: Tone? = null,
    val energyLevel: EnergyLevel? = null,
    val toViewAccompanied: Boolean? = null,
    val improveMood: Boolean? = null,
    val forThinking: Boolean? = null
)