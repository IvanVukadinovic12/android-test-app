package com.nfinnova.androidtestapp.ui.screens.userrepos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nfinnova.androidtestapp.ui.screens.userrepos.components.UserReposContent

@Composable
fun UserReposScreen(
    modifier: Modifier = Modifier,
    viewModel: UserReposViewModel = hiltViewModel(),
    onNavigateToRepoDetails: (userName: String, repoName: String) -> Unit
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {

        viewModel.events.collect { event ->

            when (event) {

                is UserReposEvent.NavigateToRepoDetails -> {

                    onNavigateToRepoDetails(event.userName, event.repoName)
                }

                null -> { /* No event */ }
            }
        }
    }

    UserReposContent(
        uiState = uiState,
        onRefreshClick = viewModel::onRefreshReposClicked,
        onRetryClick = viewModel::onRetryClicked,
        onRepoClick = viewModel::onUserRepoClicked,
        onSubmitUserName = viewModel::onSubmitUserName,
        modifier = modifier
    )
}
