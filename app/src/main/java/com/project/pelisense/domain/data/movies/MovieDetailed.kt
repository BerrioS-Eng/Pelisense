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
)