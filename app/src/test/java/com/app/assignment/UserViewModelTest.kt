package com.app.assignment

import com.app.assignment.data.model.User
import com.app.assignment.data.model.UserRepos
import com.app.assignment.data.repository.UserRepository
import com.app.assignment.ui.viewmodel.UserViewModel
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    private val repository = mockk<UserRepository>()
    private lateinit var viewModel: UserViewModel
    private val testUserName = "octocat"

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = UserViewModel(repository)
    }

    @Test
    fun fetch_repo() = runTest {
        val dummyArray = listOf(UserRepos("Github Repository", "This is a test description"
                , "2026-04-15T02:25:10Z", 25, 0))
        val dummyObject = User(testUserName, "https://www.avatar.com")

        coEvery { repository.fetchUserDetails(testUserName) } returns dummyObject
        coEvery { repository.fetchUserRepos(testUserName) } returns dummyArray

        viewModel.fetch(testUserName)

        assertEquals(testUserName, viewModel.uiState.value.userDetails?.name)
        assertEquals("https://www.avatar.com", viewModel.uiState.value.userDetails?.avatar_url)
        assertEquals(1, viewModel.uiState.value.userRepos.size)
    }
}