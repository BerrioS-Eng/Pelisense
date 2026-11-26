package com.project.pelisense.ui.ui_states

import com.project.pelisense.domain.data.movies.MovieDetailed

data class MoviesDetailUIState(
  val isLoading: Boolean = true,
  val error: String? = null,
  val movie: MovieDetailed? = null
)