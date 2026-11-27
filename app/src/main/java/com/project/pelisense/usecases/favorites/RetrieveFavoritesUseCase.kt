package com.project.pelisense.usecases.favorites

import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.global_states.UserDataStore
import jakarta.inject.Inject
import jakarta.inject.Singleton
import java.util.UUID

@Singleton
class RetrieveFavoritesUseCase @Inject constructor(
  private val favoriteMoviesRepo: FavoriteMoviesPort,
  userStore: UserDataStore
) {

  private val userId = userStore.state.value?.uid


  suspend fun execute(): List<MovieDetailed> {
    if (userId == null)
      throw Error("Necesitas iniciar sesion para agregar una pelicula a la lista de favoritos")


    return this.favoriteMoviesRepo.getFavorites(userId)
  }

}
