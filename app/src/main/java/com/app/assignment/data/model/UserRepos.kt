package com.app.assignment.data.model

data class UserRepos(
    val name: String? = null,
    val description: String? = null,
    val updated_at: String? = null,
    val forks: Int = 0,
    val stargazers_count: Int = 0
)