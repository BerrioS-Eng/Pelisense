package com.project.pelisense.ui.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.ui.events.FavoriteMoviesEvent
import com.project.pelisense.ui.ui_states.FilterMoviesUIState
import com.project.pelisense.usecases.favorites.AddFavoriteMovieUseCase
import com.project.pelisense.usecases.movies.FilterMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterMoviesViewModel @Inject constructor(
  private val filterMoviesUseCase: FilterMoviesUseCase,
  private val addFavoriteMovieUseCase: AddFavoriteMovieUseCase
) : ViewModel() {

  private val _state = MutableStateFlow(FilterMoviesUIState())
  val state = _state.asStateFlow()


  private val _events = Channel<FavoriteMoviesEvent>(Channel.BUFFERED)
  val events = _events.receiveAsFlow()

  init {
    retrieveMovies(page = 1)
  }

  fun retrieveMovies(page: Int, forceRefresh: Boolean = false) {
    viewModelScope.launch {
      _state.update { it.copy(isLoading = true, errorMessage = null) }
      runCatching {
        filterMoviesUseCase.execute(page = page, forceRefresh = forceRefresh)
      }.onSuccess { moviesPage ->
        _state.update {
          it.copy(
            movies = moviesPage,
            currentPage = moviesPage.page,
            totalPages = moviesPage.totalPages
          )
        }
      }.onFailure { error ->
        _state.update { it.copy(errorMessage = error.message) }
      }
      _state.update { it.copy(isLoading = false) }
    }
  }

  fun onAddToWatchlist(movieId: Int) {
    viewModelScope.launch(Dispatchers.IO) {
      runCatching { addFavoriteMovieUseCase.execute(movieId) }
        .onSuccess { _events.send(FavoriteMoviesEvent.OnSuccess) }
        .onFailure { _events.send(FavoriteMoviesEvent.OnError(it.message ?: "Error desconocido")) }
    }
  }

  fun nextPage() {
    val currentState = _state.value
    if (currentState.currentPage < currentState.totalPages) {
      retrieveMovies(currentState.currentPage + 1)
    }
  }

  fun previousPage() {
    val currentState = _state.value
    if (currentState.currentPage > 1) {
      retrieveMovies(currentState.currentPage - 1)
    }
  }
}
