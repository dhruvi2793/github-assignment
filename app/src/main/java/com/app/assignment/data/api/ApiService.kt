package com.app.assignment.data.api

import com.app.assignment.data.model.User
import com.app.assignment.data.model.UserRepos
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("users/{user}")
    suspend fun getGithubDetails(
        @Path("user") user: String
    ): User?

    @GET("users/{user}/repos")
    suspend fun getUserRepos(@Path("user") user: String): List<UserRepos>
}