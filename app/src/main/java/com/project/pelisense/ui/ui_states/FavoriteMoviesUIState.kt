package com.project.pelisense.ui.ui_states

import com.project.pelisense.domain.data.movies.MovieDetailed

data class FavoriteMoviesUIState(
  val isLoading: Boolean = true,
  val error: String? = null,
  val movies: List<MovieDetailed>? = null
) {
}