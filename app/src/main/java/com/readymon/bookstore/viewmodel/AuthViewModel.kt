package com.readymon.bookstore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.readymon.bookstore.repository.FirebaseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null
)

class AuthViewModel(
    private val repository: FirebaseRepository = FirebaseRepository()
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        val user = repository.getCurrentUser()
        _authState.value = _authState.value.copy(isAuthenticated = user != null)
    }

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)

            val result = repository.signUp(email, password)
            result.fold(
                onSuccess = {
                    _authState.value = AuthState(isLoading = false, isAuthenticated = true)
                },
                onFailure = { exception ->
                    _authState.value = AuthState(
                        isLoading = false,
                        isAuthenticated = false,
                        error = exception.message ?: "Sign up failed"
                    )
                }
            )
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, error = null)

            val result = repository.signIn(email, password)
            result.fold(
                onSuccess = {
                    _authState.value = AuthState(isLoading = false, isAuthenticated = true)
                },
                onFailure = { exception ->
                    _authState.value = AuthState(
                        isLoading = false,
                        isAuthenticated = false,
                        error = exception.message ?: "Sign in failed"
                    )
                }
            )
        }
    }

    fun signOut() {
        repository.signOut()
        _authState.value = AuthState(isAuthenticated = false)
    }

    fun clearError() {
        _authState.value = _authState.value.copy(error = null)
    }
}