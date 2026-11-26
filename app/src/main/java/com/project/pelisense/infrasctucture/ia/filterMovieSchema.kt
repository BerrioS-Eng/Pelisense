package com.project.pelisense.infrasctucture.ia

import com.google.firebase.ai.type.Schema


val filterMovieSchema =Schema.obj(
  mapOf(
    "genres" to Schema.array(Schema.integer(), nullable = true),
    "releaseFrom" to Schema.string("Formato YYYY-MM-DD", nullable = true),
    "minRating" to Schema.float("Nota mínima de 0 a 10", nullable = true),
    "minVotes" to Schema.integer(nullable = true),
    "sortBy" to Schema.enumeration(
      listOf("popularity.desc", "vote_average.desc", "primary_release_date.desc")
    ),
    "page" to Schema.integer(),
    "language" to Schema.string()
  ),
  optionalProperties = listOf("genres", "releaseFrom", "minRating", "minVotes", "page", "language")
)