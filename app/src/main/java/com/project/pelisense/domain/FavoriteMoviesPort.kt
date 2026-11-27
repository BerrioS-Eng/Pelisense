package com.project.pelisense.domain

import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.movies.MoviePreview

interface FavoriteMoviesPort {
  suspend fun getFavorites(userId: String): List<MovieDetailed>
  suspend fun addFavorite(userId: String, movieId: Int)
}