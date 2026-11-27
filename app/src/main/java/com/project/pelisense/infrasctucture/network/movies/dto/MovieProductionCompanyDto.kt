package com.project.pelisense.infrasctucture.network.movies.dto

import kotlinx.serialization.Serializable

@Serializable
data class MovieProductionCompanyDto(
    val id: Int,
    val name: String
)
