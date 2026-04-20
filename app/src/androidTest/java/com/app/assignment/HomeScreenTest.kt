package com.app.assignment

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.app.assignment.data.model.UserRepos
import com.app.assignment.ui.components.RepoRow
import com.app.assignment.ui.components.SearchBar
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun searchBar_works() {
        var clicked = false

        composeTestRule.setContent {
            MaterialTheme {
                SearchBar(
                    query = "",
                    onQueryChange = {},
                    onSearchClick = { clicked = true }
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithTag("search_field")
            .performTextInput("john")

        composeTestRule
            .onNodeWithTag("search_button")
            .performClick()

        assertTrue(clicked)
    }

    @Test
    fun repoRow_click_triggers_callback() {
        var clicked = false

        composeTestRule.setContent {
            MaterialTheme {
                RepoRow(
                    item = UserRepos(
                        name = "Repo1",
                        description = "Test Description"
                    ),
                    onClick = { clicked = true }
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("Repo1")
            .assertIsDisplayed()
            .performClick()

        assertTrue(clicked)
    }
}