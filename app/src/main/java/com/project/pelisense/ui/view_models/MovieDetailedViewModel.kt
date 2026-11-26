package com.project.pelisense.ui.view_models

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.pelisense.ui.ui_states.MoviesDetailUIState
import com.project.pelisense.usecases.movies.GetMovieDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailedViewModel @Inject constructor(
  savedStateHandle: SavedStateHandle,
  private val getMovieDetailsUseCase: GetMovieDetailsUseCase
) : ViewModel() {
  private val movieId: Int = checkNotNull(savedStateHandle["movieId"])


  private val _state = MutableStateFlow(MoviesDetailUIState())
  val state = _state.asStateFlow()

  init {
    loadMovieDetailed()
  }

  fun loadMovieDetailed() {
    viewModelScope.launch(Dispatchers.IO) {
      _state.update { it.copy(isLoading = true) }
      runCatching {
        getMovieDetailsUseCase.execute(movieId)
      }.onSuccess { movie ->
        _state.update { it.copy(isLoading = false, movie = movie) }
      }.onFailure { error ->
        _state.update { it.copy(isLoading = false, error = error.message) }
      }
    }
  }
}