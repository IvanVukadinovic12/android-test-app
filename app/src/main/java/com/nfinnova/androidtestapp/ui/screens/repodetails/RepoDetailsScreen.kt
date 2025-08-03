package com.nfinnova.androidtestapp.ui.screens.repodetails

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nfinnova.androidtestapp.ui.screens.repodetails.components.RepoDetailsContent

@Composable
fun RepoDetailsScreen(
    userName: String,
    repoName: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RepoDetailsViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(userName, repoName) {
        viewModel.loadRepoDetails(userName, repoName)
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is RepoDetailsEvent.OnBackClicked -> {
                    onBackClick()
                }
                null -> { /* No event */ }
            }
        }
    }

    RepoDetailsContent(
        uiState = uiState,
        onBackClick = viewModel::onBackClicked,
        onRetryClick = viewModel::onRetryClicked,
        modifier = modifier
    )
}
