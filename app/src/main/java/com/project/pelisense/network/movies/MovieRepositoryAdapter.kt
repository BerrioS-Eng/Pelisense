package com.project.pelisense.network.movies

import android.util.Log
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviePreview
import com.project.pelisense.domain.data.movies.MoviesFilterData
import com.project.pelisense.network.movies.dto.MovieGenreDto
import com.project.pelisense.network.movies.dto.MovieResponseDto
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class MovieRepositoryAdapter @Inject constructor(private val moviesApi: MoviesApi) : MoviesPort {

    private lateinit var genres: Map<String, String>

    init {
        runBlocking {
            loadMoviesGenres()
        }
    }

    override suspend fun filterMovies(filterData: MoviesFilterData): MoviePage {
        val result = runCatching {
            val genres = filterData.genres.joinToString(",")
            val movies = moviesApi.discoverMovies(
                genres = genres,
                page = filterData.page,
            )
            MoviePage(
                page = movies.page,
                totalPages = movies.totalPages,
                totalResults = movies.totalResults,
                results = movies.results.map { mapToDomainMoviePreview(it) }
            )
        }
        result.onSuccess {
            return it
        }.onFailure {
            Log.e("MovieRepositoryAdapter", "filterMovies: ${it.message}")
            throw Exception("Error retrieving movies")
        }
        throw Exception("Error retrieving movies")
    }

    private fun mapToDomainMoviePreview(it: MovieResponseDto): MoviePreview = MoviePreview(
        id = it.id,
        title = it.title,
        overview = it.overview,
        genreIds = genres.filter { genre -> it.genreIds.contains(genre.key.toInt()) }.values.toList(),
        posterPath = it.posterPath,
        date = it.date,
        voteAverage = it.voteAverage,
    )


    override suspend fun getMovie(movieId: Int): MovieDetailed {
        TODO("Not yet implemented")
    }

    private suspend fun loadMoviesGenres() {
        val result = runCatching {
            val genres = moviesApi.getMovieGenres()
            genres.associate { it.id.toString() to it.name }
        }
        result.onSuccess {
            genres = it
        }.onFailure {
            Log.e("MovieRepositoryAdapter", "loadMoviesGenres: ${it.message}")
            throw Exception("Error retrieving movies genres")
        }
    }
}