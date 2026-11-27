package com.project.pelisense.infrasctucture.supabase.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class FavoriteMovieEntity(
  val id: Int? = null,

  @SerialName("movie_id")
  val movieId: Int,

  @SerialName("user_id")
  val userId: String
)
