package com.project.pelisense.ui.events

sealed interface FavoriteMoviesEvent {
  data class OnError(val message: String) : FavoriteMoviesEvent
  object OnSuccess : FavoriteMoviesEvent
}