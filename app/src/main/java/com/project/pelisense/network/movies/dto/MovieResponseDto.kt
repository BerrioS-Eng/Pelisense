package com.project.pelisense.network.movies.dto

import kotlinx.serialization.SerialName
import java.time.LocalDate

data class MovieResponseDto(
    val id: Int,
    val title: String,
    val overview: String,
    @SerialName("genre_ids")
    val genreIds: List<Int>,
    @SerialName("poster_path")
    val posterPath: String,
    val date: LocalDate,
    @SerialName("vote_average")
    val voteAverage: Double
)
