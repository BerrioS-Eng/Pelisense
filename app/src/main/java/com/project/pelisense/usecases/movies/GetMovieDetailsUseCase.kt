package com.project.pelisense.usecases.movies

import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.network.movies.MoviesApi
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetMovieDetailsUseCase @Inject constructor(
  private val movieRepo: MoviesPort
) {

  suspend fun execute(movieId: Int): MovieDetailed {
    return movieRepo.getMovie(movieId)
  }
}