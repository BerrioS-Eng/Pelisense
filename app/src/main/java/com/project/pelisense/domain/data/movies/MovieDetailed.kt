package com.project.pelisense.domain.data.movies

data class MovieDetailed(
    val id: Int,
    val title: String,
    val tagline: String,
    val overview: String,
    val releaseDate: String,
    val runtime: Int,
    val budget: Int,
    val revenue: Int,
    val voteAverage: Double,
    val voteCount: Int,
    val posterPath: String,
    val backdropPath: String,
    val genres: List<String>,
    val productionCompanies: List<String>,
    val spokenLanguages: List<String>
) {
    val year: String get() = if (releaseDate.length >= 4) releaseDate.substring(0, 4) else releaseDate
    val duration: String get() = if (runtime > 0) "${runtime / 60}H ${runtime % 60}M" else "N/A"
    val matchPercentage: Int get() = (voteAverage * 10).toInt().coerceIn(0, 100)
    val ratingFormatted: String get() = String.format(java.util.Locale.US, "%.1f", voteAverage)
    val formattedBudget: String get() = if (budget > 0) "$%,d".format(java.util.Locale.US, budget) else "N/A"
    val formattedRevenue: String get() = if (revenue > 0) "$%,d".format(java.util.Locale.US, revenue) else "N/A"
    val fullPosterUrl: String get() = if (posterPath.startsWith("http")) posterPath else "https://image.tmdb.org/t/p/w500$posterPath"
    val fullBackdropUrl: String get() = if (backdropPath.startsWith("http")) backdropPath else "https://image.tmdb.org/t/p/w1280$backdropPath"
}