package com.project.pelisense.domain.data.movies

import java.time.LocalDate

data class MoviePreview(
    val id: Int,
    val title: String,
    val overview: String,
    val genreIds: List<String>,
    val posterPath: String,
    val date: LocalDate,
    val voteAverage: Double,
)

