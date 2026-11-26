package com.project.pelisense.domain.data.movies

import kotlinx.serialization.Serializable

@Serializable
data class MoviesFilterData(
  val genres: List<Int>? = null,
  val releaseFrom: String? = null,
  val minRating: Float? = null,
  val minVotes: Int? = 100,
  val sortBy: String = "popularity.desc",
  val page: Int = 1,
  val language: String = "es",

  )
