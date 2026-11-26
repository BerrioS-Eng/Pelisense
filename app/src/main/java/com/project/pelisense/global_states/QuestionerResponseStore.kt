package com.project.pelisense.global_states

import com.project.pelisense.domain.data.QuestionerResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuestionerResponseStore @Inject constructor() {
  private val _state = MutableStateFlow<QuestionerResponse?>(null)
  val state = _state.asStateFlow()


  fun updateState(state: QuestionerResponse) {
    _state.value = state
  }

  fun removeState() {
    _state.value = null
  }
}