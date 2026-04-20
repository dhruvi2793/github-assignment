package com.app.assignment.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.assignment.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    fun fetch(user: String) {
        if (user.isBlank()) {
            _uiState.update { it.copy(error = "Invalid input") }
            return
        }
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true, error = null
                )
            }
            try {
                val details = repository.fetchUserDetails(user)

                // If user details is null, do not fetch user repositories
                if (details == null) {
                    _uiState.update {
                        it.copy(
                            userDetails = null,
                            userRepos = emptyList(),
                            error = "User not found",
                            isLoading = false
                        )
                    }
                    return@launch
                }

                val repos = try {
                    repository.fetchUserRepos(user)
                } catch (_: Exception) {
                    emptyList()
                }

                _uiState.update {
                    it.copy(
                        userDetails = details, userRepos = repos, isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        userDetails = null,
                        userRepos = emptyList(),
                        error = e.message ?: "Something went wrong",
                        isLoading = false
                    )
                }
            }
        }
    }
}