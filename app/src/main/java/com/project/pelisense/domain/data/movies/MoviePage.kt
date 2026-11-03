package com.project.pelisense.domain.data.movies

data class MoviePage(
    val page: Int,
    val totalPages: Int,
    val totalResults: Int,
    val results: List<MoviePreview>
)