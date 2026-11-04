package com.project.pelisense.usecases.movies

import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviesFilterData
import javax.inject.Inject

class FilterMoviesUseCase @Inject constructor(
    private val moviesRepository: MoviesPort
) {

    suspend fun execute(): MoviePage {
        val filterData = buildMoviesFilterData()
        return moviesRepository.filterMovies(filterData)
    }

    private fun buildMoviesFilterData(): MoviesFilterData {
        return MoviesFilterData(
            genres = listOf(1, 2, 3, 4),
        )
    }
}