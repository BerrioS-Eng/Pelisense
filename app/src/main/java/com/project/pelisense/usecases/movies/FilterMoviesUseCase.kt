package com.project.pelisense.usecases.movies

import android.util.Log
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.QuestionerResponse
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviesFilterData
import com.project.pelisense.global_states.QuestionerResponseStore
import com.project.pelisense.infrasctucture.ia.FilterGenerator
import javax.inject.Inject

class FilterMoviesUseCase @Inject constructor(
  private val moviesRepository: MoviesPort,
  private val filterGenerator: FilterGenerator,
  private val questionerResponseStore: QuestionerResponseStore
) {

  suspend fun execute(): MoviePage {
    val filterData = buildMoviesFilterData()
    return moviesRepository.filterMovies(filterData)
  }

  private suspend fun buildMoviesFilterData(): MoviesFilterData {
    val questionerResponse = questionerResponseStore.state.value ?: QuestionerResponse()
    // if questioner response state  == null
    // default recommendations
    filterGenerator.generate(questionerResponse).onSuccess {
      Log.i("FilterMoviesUseCase", "buildMoviesFilterData: $it")
      return it
    }.onFailure { error ->
      Log.e("FilterMoviesUseCase", "buildMoviesFilterData: $error")
    }
    return MoviesFilterData()
  }
}