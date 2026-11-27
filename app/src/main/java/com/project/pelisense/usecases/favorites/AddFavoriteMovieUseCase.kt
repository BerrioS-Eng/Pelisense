package com.project.pelisense.usecases.favorites

import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.global_states.UserDataStore
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AddFavoriteMovieUseCase @Inject constructor(
  private val favoriteMoviesRepo: FavoriteMoviesPort,
  userStore: UserDataStore
) {

  private val userId = userStore.state.value?.uid

  suspend fun execute(movieId: Int) {
    if (userId == null)
      throw Exception("Necesitas iniciar sesion para agregar una pelicula a la lista de favoritos")

    this.favoriteMoviesRepo.addFavorite(userId, movieId)
  }
}