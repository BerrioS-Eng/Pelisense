package com.project.pelisense.network.movies

import android.util.Log
import com.project.pelisense.domain.MoviesPort
import com.project.pelisense.domain.data.movies.MovieDetailed
import com.project.pelisense.domain.data.movies.MoviePage
import com.project.pelisense.domain.data.movies.MoviePreview
import com.project.pelisense.domain.data.movies.MoviesFilterData
import com.project.pelisense.network.movies.dto.MovieDetailedDto
import com.project.pelisense.network.movies.dto.MovieResponseDto
import kotlinx.coroutines.runBlocking
import java.time.LocalDate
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
        posterPath = it.posterPath ?: "",
        date = it.releaseDate.toLocalDateOrNull(),
        voteAverage = it.voteAverage,
    )

    private fun String.toLocalDateOrNull(): LocalDate? =
        takeIf { it.isNotBlank() }?.let { runCatching { LocalDate.parse(it) }.getOrNull() }


    override suspend fun getMovie(movieId: Int): MovieDetailed {
        val result = runCatching {
            val movie = moviesApi.getMovie(movieId)
            mapToDetailedMovieDomain(movie)
        }
        result.onSuccess {
            return it
        }.onFailure {
            Log.e("MovieRepositoryAdapter", "getMovie: ${it.message}")
            throw Exception("Error retrieving movie")
        }
        throw Exception("Error retrieving movie")
    }

    private fun mapToDetailedMovieDomain(movie: MovieDetailedDto): MovieDetailed {
        val genres = movie.genres.map { it.name }
        val productionCompanies = movie.productionCompanies.map { it.name }
        val spokenLanguages = movie.spokenLanguages.map { it.name }
        return MovieDetailed(
            id = movie.id,
            title = movie.title,
            tagline = movie.tagline,
            overview = movie.overview,
            releaseDate = movie.releaseDate,
            runtime = movie.runtime,
            budget = movie.budget,
            revenue = movie.revenue,
            voteAverage = movie.voteAverage,
            voteCount = movie.voteCount,
            posterPath = movie.posterPath,
            backdropPath = movie.backdropPath,
            genres = genres,
            productionCompanies = productionCompanies,
            spokenLanguages = spokenLanguages
        )
    }


    private suspend fun loadMoviesGenres() {
        val result = runCatching {
            val response = moviesApi.getMovieGenres()
            response.genres.associate { it.id.toString() to it.name }
        }
        result.onSuccess {
            genres = it
        }.onFailure {
            Log.e("MovieRepositoryAdapter", "loadMoviesGenres: ${it.message}")
            throw Exception("Error retrieving movies genres")
        }
    }
}
