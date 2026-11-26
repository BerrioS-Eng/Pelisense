package com.project.pelisense.ui.ui_states

import com.project.pelisense.domain.data.movies.MoviePage

data class FilterMoviesUIState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val movies: MoviePage? = null,
    val currentPage: Int = 1,
    val totalPages: Int = 1
)
