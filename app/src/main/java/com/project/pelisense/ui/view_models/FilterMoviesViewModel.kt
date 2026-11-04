package com.project.pelisense.ui.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.pelisense.ui.ui_states.FilterMoviesUIState
import com.project.pelisense.usecases.movies.FilterMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class FilterMoviesViewModel @Inject constructor(
  private val filterMoviesUseCase: FilterMoviesUseCase
) : ViewModel() {

  private val _state = MutableStateFlow(FilterMoviesUIState())
  val state = _state.asStateFlow();

  init {
    retrieveMovies()
  }


  fun retrieveMovies() {
    viewModelScope.launch {
      _state.update { it.copy(isLoading = true) }
      runCatching {
        filterMoviesUseCase.execute()
      }.onSuccess { moviesPage ->
        _state.update { it.copy(movies = moviesPage) }
      }.onFailure { error ->
        _state.update { it.copy(errorMessage = error.message) }
      }
      _state.update { it.copy(isLoading = false) }
    }
  }
}