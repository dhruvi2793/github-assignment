@file:OptIn(ExperimentalMaterial3Api::class)

package com.app.assignment.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.app.assignment.ui.components.RepoRow
import com.app.assignment.ui.components.SearchBar
import com.app.assignment.ui.viewmodel.UserViewModel
import kotlinx.coroutines.delay

@Composable
fun Home(viewModel: UserViewModel = hiltViewModel(), navController: NavController) {

    // Observe UI state from ViewModel
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // UI animation visibility states
    var query by remember { mutableStateOf("") }

    // Search input state
    var showAvatar by remember { mutableStateOf(false) }
    var showName by remember { mutableStateOf(false) }
    var showList by remember { mutableStateOf(false) }

    // Handle sequential UI visibility after data load
    LaunchedEffect(uiState.isLoading, uiState.userDetails) {
        if (!uiState.isLoading && uiState.userDetails != null) {
            showAvatar = true
            delay(300)
            showName = true
            delay(300)
            showList = true
        } else if (uiState.isLoading) {
            showAvatar = false
            showName = false
            showList = false
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
        // Top app bar for Home screen
        TopAppBar(
            title = { Text("Take Home", color = Color.White) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
    }) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            // Search bar for GitHub user input
            SearchBar(query = query, onQueryChange = { query = it }, onSearchClick = {
                viewModel.fetch(query)
            })

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AnimatedVisibility(
                    visible = showAvatar, enter = fadeIn(tween(600)) + scaleIn(
                        initialScale = 0.7f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                    )
                ) {
                    AsyncImage(
                        model = uiState.userDetails?.avatar_url ?: "",
                        modifier = Modifier
                            .width(150.dp)
                            .height(150.dp),
                        contentScale = ContentScale.Inside,
                        contentDescription = "Avatar URL",
                    )
                }

                AnimatedVisibility(
                    visible = showName, enter = fadeIn(tween(600)) + slideInVertically(
                        initialOffsetY = { 40 },
                        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy)
                    )
                ) {
                    Text(
                        text = uiState.userDetails?.name ?: "",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Repo list (shown after animations complete)
            if (showList) {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    itemsIndexed(
                        uiState.userRepos, key = { _, repo -> repo.name ?: "" }) { _, repo ->
                        RepoRow(repo) {

                            // Navigate to details screen with selected repo data
                            navController.navigate(
                                "details/${repo.name}/${repo.forks}"
                            ){
                                popUpTo("main")
                                launchSingleTop = true
                            }
                        }
                    }
                }
            }
        }
    }
}