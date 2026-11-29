package com.project.pelisense.usecases.movies

import android.util.Log
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.QuestionerResponse
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviesFilterData
import com.project.pelisense.global_states.QuestionerResponseStore
import com.project.pelisense.infrasctucture.ia.FilterGenerator
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FilterMoviesUseCase @Inject constructor(
  private val moviesRepository: MoviesPort,
  private val filterGenerator: FilterGenerator,
  private val questionerResponseStore: QuestionerResponseStore
) {

  private var cachedFilterData: MoviesFilterData? = null

  fun invalidateCache() {
    cachedFilterData = null
  }

  suspend fun execute(page: Int = 1, forceRefresh: Boolean = false): MoviePage {
    if (cachedFilterData == null || forceRefresh) {
      cachedFilterData = buildMoviesFilterData()
    }
    val filterData = cachedFilterData!!.copy(page = page)
    return moviesRepository.filterMovies(filterData)
  }

  private suspend fun buildMoviesFilterData(): MoviesFilterData {
    val questionerResponse = questionerResponseStore.state.value ?: QuestionerResponse()
    return filterGenerator.generate(questionerResponse).getOrElse { error ->
      Log.e("FilterMoviesUseCase", "buildMoviesFilterData failed", error)
      throw IllegalStateException(
        "No se pudieron generar filtros con IA: ${error.message ?: "error desconocido"}",
        error
      )
    }.also {
      Log.i("FilterMoviesUseCase", "buildMoviesFilterData: $it")
    }
  }
}
