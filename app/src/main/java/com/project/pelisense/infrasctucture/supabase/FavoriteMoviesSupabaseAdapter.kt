package com.project.pelisense.infrasctucture.supabase

import android.util.Log
import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.exceptions.AlreadySavedFavoriteMovie
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import javax.inject.Inject


class FavoriteMoviesSupabaseAdapter @Inject constructor(
  private val favoritesMoviesDao: FavoritesMoviesDao,
  private val moviesRepository: MoviesPort
) : FavoriteMoviesPort {

  override suspend fun getFavorites(userId: String): List<MovieDetailed> = coroutineScope {
    val favoriteMovies = favoritesMoviesDao.findFavoritesByUserId(userId).map { it.movieId }

    val semaphore = Semaphore(10)
    favoriteMovies.map { id ->
      async {
        semaphore.withPermit {
          runCatching {
            moviesRepository.getMovie(id)
          }.onFailure { Log.e("FavoriteMoviesSupabaseAdapter", "getFavorites: $it") }
            .getOrNull()
        }
      }
    }.awaitAll().filterNotNull()
  }

  override suspend fun addFavorite(userId: String, movieId: Int) {
    val savedMovie = favoritesMoviesDao.findByUserIdAndMovieId(
      userId = userId,
      movieId = movieId
    )

    if (savedMovie != null) {
      throw AlreadySavedFavoriteMovie("Movie was already saved as favorite")
    }

    favoritesMoviesDao.insertNewFavoriteMovie(userId, movieId)
  }

}