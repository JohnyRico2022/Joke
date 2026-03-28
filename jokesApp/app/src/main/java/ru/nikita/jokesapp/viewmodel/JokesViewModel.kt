package ru.nikita.jokesapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.nikita.jokesapp.data.JokeResponse
import ru.nikita.jokesapp.network.RetrofitInstance

data class JokesUiState(
    val joke: JokeResponse? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val allShown: Boolean = false,
    val remaining: Int = 0
)

class JokesViewModel(
    private val category: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(JokesUiState())
    val uiState: StateFlow<JokesUiState> = _uiState.asStateFlow()

    private val userId = "device_user_${System.currentTimeMillis()}" // Временно, потом заменим на UserIdManager

    init {
        loadJoke()
    }

    fun loadJoke() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val response = when (category) {
                    "NORRIS" -> RetrofitInstance.api.getNorrisJoke(userId)
                    "STATHAM" -> RetrofitInstance.api.getStathamJoke(userId)
                    "IT" -> RetrofitInstance.api.getItJoke(userId)
                    "RANDOM" -> RetrofitInstance.api.getRandomJoke(userId)
                    else -> null
                }

                response?.let {
                    _uiState.value = _uiState.value.copy(
                        joke = it,
                        isLoading = false,
                        allShown = it.allShown,
                        remaining = it.remaining
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Ошибка сети: ${e.message}"
                )
            }
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.resetProgress(userId)
                _uiState.value = _uiState.value.copy(
                    error = null,
                    allShown = false
                )
                loadJoke() // Загружаем первую шутку после сброса
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Ошибка сброса: ${e.message}"
                )
            }
        }
    }
}

class JokesViewModelFactory(
    private val category: String
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(JokesViewModel::class.java)) {
            return JokesViewModel(category) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}