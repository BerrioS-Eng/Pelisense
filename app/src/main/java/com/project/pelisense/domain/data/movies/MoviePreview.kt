package com.project.pelisense.domain.data.movies

import java.time.LocalDate

data class MoviePreview(
    val id: Int,
    val title: String,
    val overview: String,
    val genreIds: List<String>? = null,
    val posterPath: String,
    val date: LocalDate?,
    val voteAverage: Double,
    val runtime: Int = 0
) {
    val year: String get() = date?.year?.toString() ?: "N/A"
    val matchPercentage: Int get() = (voteAverage * 10).toInt().coerceIn(0, 100)
    val ratingFormatted: String get() = String.format(java.util.Locale.US, "%.1f", voteAverage)
    val duration: String get() = if (runtime > 0) "${runtime / 60}H ${runtime % 60}M" else year
    val fullPosterUrl: String get() = if (posterPath.startsWith("http")) posterPath else "https://image.tmdb.org/t/p/w500$posterPath"
}

