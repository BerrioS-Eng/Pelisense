package com.project.pelisense.ui.view_models

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.pelisense.domain.FavoriteMoviesPort
import com.project.pelisense.global_states.UserDataStore
import com.project.pelisense.ui.ui_states.FavoriteMoviesUIState
import com.project.pelisense.usecases.favorites.RetrieveFavoritesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteMoviesViewModel @Inject constructor(
  private val retrieveFavoriteMoviesUseCase: RetrieveFavoritesUseCase,
) : ViewModel() {


  private val _state = MutableStateFlow(FavoriteMoviesUIState())
  val state = _state.asStateFlow()

  init {
    getFavorites()
  }

  fun getFavorites() {
    viewModelScope.launch(Dispatchers.IO) {
      _state.update { it.copy(isLoading = true) }
      runCatching {
        retrieveFavoriteMoviesUseCase.execute()
      }.onSuccess { movies ->
        _state.update { it.copy(isLoading = false, movies = movies) }
      }.onFailure { error ->
        Log.e("FavoriteMoviesViewModel", "getFavorites: $error")
        _state.update { it.copy(isLoading = false, error = error.message) }
      }
    }
  }

}