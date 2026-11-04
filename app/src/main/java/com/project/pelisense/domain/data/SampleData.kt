package com.project.pelisense.domain.data

import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.movies.MoviePreview
import java.time.LocalDate

data class UserProfile(
    val name: String = "Alex Cypher",
    val email: String = "alex.cypher@example.com",
    val uid: String = "abc123def456",
    val provider: String = "google.com",
    val isVerified: Boolean = true,
    val accountType: String = "Registered User",
    val isAnonymous: Boolean = false,
    val accountCreated: String = "Oct 12, 2023",
    val lastSignIn: String = "Today, 10:45 AM"
)

object SampleData {
    val sampleUser = UserProfile()

    val heroMovieDetailed = MovieDetailed(
        id = 101,
        title = "NEON HORIZON",
        tagline = "The future is a memory waiting to be overwritten.",
        overview = "In a sprawling metropolis where synthetic memories are traded on the black market, a disillusioned memory extraction specialist discovers a hidden code within a high-profile client's mind.",
        releaseDate = "2042-11-15",
        runtime = 135,
        budget = 120000000,
        revenue = 485320000,
        voteAverage = 8.7,
        voteCount = 2450,
        posterPath = "/neon_horizon_poster.jpg",
        backdropPath = "/neon_horizon_backdrop.jpg",
        genres = listOf("SCI-FI", "THRILLER"),
        productionCompanies = listOf("Cyberpunk Studios", "Neon Vision Labs"),
        spokenLanguages = listOf("Spanish", "English")
    )

    val sampleMovieDetaileds = listOf(
        heroMovieDetailed,
        MovieDetailed(
            id = 102,
            title = "SILENT ECHOES",
            tagline = "Listen closely to the void.",
            overview = "A deep space mission encounters an unexpected signal from the abyss, unravelling cosmic mysteries.",
            releaseDate = "2024-05-20",
            runtime = 134,
            budget = 85000000,
            revenue = 310000000,
            voteAverage = 8.5,
            voteCount = 1890,
            posterPath = "/silent_echoes.jpg",
            backdropPath = "/silent_echoes_bg.jpg",
            genres = listOf("SCI-FI", "THRILLER"),
            productionCompanies = listOf("Abyss Productions"),
            spokenLanguages = listOf("English")
        ),
        MovieDetailed(
            id = 103,
            title = "OPTIC MIRROR",
            tagline = "Perception is the ultimate weapon.",
            overview = "Visual hacking becomes the new frontier of corporate espionage, as perception itself is hacked.",
            releaseDate = "2040-08-12",
            runtime = 118,
            budget = 65000000,
            revenue = 220000000,
            voteAverage = 9.2,
            voteCount = 3120,
            posterPath = "/optic_mirror.jpg",
            backdropPath = "/optic_mirror_bg.jpg",
            genres = listOf("THRILLER", "CYBERPUNK"),
            productionCompanies = listOf("Optic Labs"),
            spokenLanguages = listOf("English", "Japanese")
        ),
        MovieDetailed(
            id = 104,
            title = "ASCENSION",
            tagline = "Rise above the deep.",
            overview = "Uncovering secrets at the bottom of the oceanic trench in a high-tech underwater facility.",
            releaseDate = "2024-01-30",
            runtime = 125,
            budget = 110000000,
            revenue = 400000000,
            voteAverage = 7.8,
            voteCount = 1420,
            posterPath = "/ascension.jpg",
            backdropPath = "/ascension_bg.jpg",
            genres = listOf("ACTION", "CYBERPUNK"),
            productionCompanies = listOf("Oceanic Deep Media"),
            spokenLanguages = listOf("English", "Spanish")
        )
    )

    val heroMoviePreview = MoviePreview(
        id = 101,
        title = "NEON HORIZON",
        overview = "In a sprawling metropolis where synthetic memories are traded on the black market...",
        genreIds = listOf("SCI-FI", "THRILLER"),
        posterPath = "/neon_horizon_poster.jpg",
        date = LocalDate.of(2042, 11, 15),
        voteAverage = 8.7,
        runtime = 135
    )

    val sampleMoviePreviews = listOf(
        heroMoviePreview,
        MoviePreview(
            id = 102,
            title = "SILENT ECHOES",
            overview = "A deep space mission encounters an unexpected signal from the abyss...",
            genreIds = listOf("SCI-FI", "THRILLER"),
            posterPath = "/silent_echoes.jpg",
            date = LocalDate.of(2024, 5, 20),
            voteAverage = 8.5,
            runtime = 134
        ),
        MoviePreview(
            id = 103,
            title = "OPTIC MIRROR",
            overview = "Visual hacking becomes the new frontier of corporate espionage...",
            genreIds = listOf("THRILLER", "CYBERPUNK"),
            posterPath = "/optic_mirror.jpg",
            date = LocalDate.of(2040, 8, 12),
            voteAverage = 9.2,
            runtime = 118
        ),
        MoviePreview(
            id = 104,
            title = "ASCENSION",
            overview = "Uncovering secrets at the bottom of the oceanic trench...",
            genreIds = listOf("ACTION", "CYBERPUNK"),
            posterPath = "/ascension.jpg",
            date = LocalDate.of(2024, 1, 30),
            voteAverage = 7.8,
            runtime = 125
        )
    )

    val moodOptions = listOf(
        "Happy" to "😊",
        "Sad" to "☹️",
        "Stressed" to "😵",
        "Bored" to "😐",
        "Anxious" to "😟",
        "Angry" to "😡",
        "Nostalgic" to "⌛",
        "Romantic" to "💙",
        "Excited" to "🎉",
        "Relaxed" to "🧘",
        "Lonely" to "👤",
        "Energetic" to "⚡"
    )

    val contextPills = listOf(
        "Solo", "Acompañado", "Mejorar ánimo", "Acompañarlo", "Pensar", "Desconectar"
    )
}
