package com.project.pelisense.infrasctucture.network.movies.dto

import kotlinx.serialization.Serializable

/**
 * TMDB devuelve los géneros dentro de un objeto:
 * { "genres": [ { "id": 28, "name": "Action" }, ... ] }
 */
@Serializable
data class MovieGenresResponseDto(
    val genres: List<MovieGenreDto> = emptyList()
)
