package com.app.assignment.data.repository

import com.app.assignment.data.api.ApiService
import com.app.assignment.data.model.User
import com.app.assignment.data.model.UserRepos
import javax.inject.Inject

class UserRepository @Inject constructor(private val apiService: ApiService) {

    suspend fun fetchUserDetails(user: String): User? {
        return apiService.getGithubDetails(user)
    }

    suspend fun fetchUserRepos(user: String): List<UserRepos> {
        return apiService.getUserRepos(user)
    }
}