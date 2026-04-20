package com.app.assignment.ui.viewmodel

import com.app.assignment.data.model.User
import com.app.assignment.data.model.UserRepos

data class UserUiState(
    val userDetails: User? = null,
    val userRepos: List<UserRepos> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)