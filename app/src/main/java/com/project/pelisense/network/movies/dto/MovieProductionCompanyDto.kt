package com.project.pelisense.network.movies.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieProductionCompanyDto(
    val id: Int,
    val name: String
)
