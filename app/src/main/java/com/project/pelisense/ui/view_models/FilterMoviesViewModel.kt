package com.project.pelisense.ui.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.pelisense.ui.ui_states.FilterMoviesUIState
import com.project.pelisense.usecases.movies.FilterMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterMoviesViewModel @Inject constructor(
  private val filterMoviesUseCase: FilterMoviesUseCase
) : ViewModel() {

  private val _state = MutableStateFlow(FilterMoviesUIState())
  val state = _state.asStateFlow()

  init {
    retrieveMovies(page = 1)
  }

  fun retrieveMovies(page: Int) {
    viewModelScope.launch {
      _state.update { it.copy(isLoading = true, errorMessage = null) }
      runCatching {
        filterMoviesUseCase.execute(page = page)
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
