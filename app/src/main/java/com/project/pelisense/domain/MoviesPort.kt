package com.project.pelisense.domain

import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviesFilterData

interface MoviesPort {

    suspend fun filterMovies(filterData: MoviesFilterData): MoviePage

    suspend fun getMovie(movieId: Int): MovieDetailed
}