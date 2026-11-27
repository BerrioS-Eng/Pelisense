package com.project.pelisense.infrasctucture.network.movies.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MovieDetailedDto(
    val id: Int,
    val title: String,
    val tagline: String,
    val overview: String,

    @SerialName("release_date")
    val releaseDate: String,

    val runtime: Int,
    val budget: Int,
    val revenue: Int,

    @SerialName("vote_average")
    val voteAverage: Double,

    @SerialName("vote_count")
    val voteCount: Int,

    @SerialName("poster_path")
    val posterPath: String,

    @SerialName("backdrop_path")
    val backdropPath: String,


    val genres: List<MovieGenreDto>,

    @SerialName("production_companies")
    val productionCompanies: List<MovieProductionCompanyDto>,

    @SerialName("spoken_languages")
    val spokenLanguages: List<MovieSpokenLanguageDto>
)
