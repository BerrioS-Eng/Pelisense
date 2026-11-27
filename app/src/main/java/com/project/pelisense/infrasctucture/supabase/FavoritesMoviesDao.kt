package com.project.pelisense.infrasctucture.supabase

import android.util.Log
import com.project.pelisense.infrasctucture.supabase.entities.FavoriteMovieEntity
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.cancellation.CancellationException


@Singleton
class FavoritesMoviesDao @Inject constructor() {
  private val TABLE_NAME = "favorite_movies"
  private val supabaseClient = createSupabaseClient(
    supabaseUrl = "https://qyscsccqufaxjvvmrktx.supabase.co",
    supabaseKey = "sb_publishable_9hx0BYe9PSzcfikjMp_f5Q_31gQ0sJN"
  ) {
    install(Postgrest)
  }

  suspend fun insertNewFavoriteMovie(userId: String, movieId: Int) {
    val entity = FavoriteMovieEntity(userId = userId, movieId = movieId)
    try {
      supabaseClient.from(TABLE_NAME).insert(entity)
    } catch (e: CancellationException) {
      throw e
    } catch (e: RestException) {
      Log.e("FavoritesMoviesDao", "insertNewFavoriteMovie: $e")
    }
  }

  suspend fun findByUserIdAndMovieId(userId: String, movieId: Int): FavoriteMovieEntity? {
    runCatching {
      supabaseClient.from(TABLE_NAME).select {
        filter {
          and {
            eq("user_id", userId)
            eq("movie_id", movieId)
          }
        }
      }.decodeSingleOrNull<FavoriteMovieEntity>()
    }.onSuccess {
      return it
    }.onFailure {
      Log.e("FavoritesMoviesDao", "findByUserIdAndMovieId: $it")
    }
    throw Exception("Error retrieving favorite movie")
  }

  suspend fun findFavoritesByUserId(userId: String): List<FavoriteMovieEntity> {
    runCatching {
      supabaseClient.from(TABLE_NAME).select {
        filter { eq("user_id", userId) }
      }.decodeList<FavoriteMovieEntity>()
    }.onSuccess { return it }
      .onFailure { Log.e("MovieDao", "findFavoritesByUserId: $it") }
    throw Exception("Error retrieving favorite movies")
  }
}