package com.project.pelisense.infrasctucture.network.movies.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieSpokenLanguageDto(
    @SerialName("iso_639_1")
    val iso: String,
    val name: String
)