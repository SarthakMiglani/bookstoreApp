package com.readymon.bookstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.readymon.bookstore.model.Book
import com.readymon.bookstore.repository.FirebaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class FavoritesState(
    val favorites: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class FavoritesViewModel(
    private val repository: FirebaseRepository = FirebaseRepository()
) : ViewModel() {

    private val _favoritesState = MutableStateFlow(FavoritesState())
    val favoritesState: StateFlow<FavoritesState> = _favoritesState.asStateFlow()

    private var favoritesJob: kotlinx.coroutines.Job? = null

    init {
        loadFavorites()
    }

    private fun loadFavorites() {

        favoritesJob?.cancel()

        favoritesJob = viewModelScope.launch {
            _favoritesState.value = _favoritesState.value.copy(isLoading = true)
            try {
                repository.getFavorites().collect { favorites ->
                    _favoritesState.value = FavoritesState(
                        favorites = favorites,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _favoritesState.value = FavoritesState(
                    isLoading = false,
                    error = e.message ?: "Failed to load favorites"
                )
            }
        }
    }

    fun refreshFavorites() {
        loadFavorites()
    }

    override fun onCleared() {
        super.onCleared()
        favoritesJob?.cancel()
    }

    fun addToFavorites(book: Book) {
        viewModelScope.launch {
            repository.addToFavorites(book)
        }
    }

    fun removeFromFavorites(bookId: String) {
        viewModelScope.launch {
            repository.removeFromFavorites(bookId)
        }
    }

    suspend fun isFavorite(bookId: String): Boolean {
        return repository.isFavorite(bookId)
    }
}