package com.project.pelisense.infrasctucture.network.movies

import com.project.pelisense.BuildConfig
import com.project.pelisense.infrasctucture.network.movies.dto.MovieDetailedDto
import com.project.pelisense.infrasctucture.network.movies.dto.MovieGenresResponseDto
import com.project.pelisense.infrasctucture.network.movies.dto.MoviesPageDto
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path
import retrofit2.http.Query

interface MoviesApi {

    @GET("discover/movie")
    @Headers("Authorization: Bearer ${BuildConfig.AUTHENTICATION_TOKEN}")
    suspend fun discoverMovies(
        @Query("with_genres") genres: String? = null,
        @Query("primary_release_date.gte") releaseFrom: String? = null,
        @Query("vote_average.gte") minRating: Float? = null,
        @Query("vote_count.gte") minVotes: Int? = 100,
        @Query("sort_by") sortBy: String = "popularity.desc",
        @Query("page") page: Int = 1,
        @Query("language") language: String = "es-Mx"
    ): MoviesPageDto

    @GET("movie/{id}")
    @Headers("Authorization: Bearer ${BuildConfig.AUTHENTICATION_TOKEN}")
    suspend fun getMovie(
        @Path("id") movieId: Int,
        @Query("language") language: String = "es-Mx"
    ): MovieDetailedDto

    @GET("genre/movie/list")
    @Headers("Authorization: Bearer ${BuildConfig.AUTHENTICATION_TOKEN}")
    suspend fun getMovieGenres(
        @Query("language") language: String = "es"
    ): MovieGenresResponseDto
}