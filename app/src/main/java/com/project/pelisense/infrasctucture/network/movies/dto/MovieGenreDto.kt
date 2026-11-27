package com.project.pelisense.infrasctucture.network.movies.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieGenreDto(
    val id: Int,
    val name: String
)
