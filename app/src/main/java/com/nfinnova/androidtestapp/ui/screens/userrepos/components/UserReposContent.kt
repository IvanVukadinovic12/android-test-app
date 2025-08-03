package com.nfinnova.androidtestapp.ui.screens.userrepos.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nfinnova.androidtestapp.R
import com.nfinnova.androidtestapp.domain.errors.AppError
import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.ui.screens.userrepos.UserReposUiState
import com.nfinnova.androidtestapp.ui.theme.AndroidTestAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserReposContent(
    uiState: UserReposUiState,
    onRefreshClick: () -> Unit,
    onRetryClick: () -> Unit,
    onRepoClick: (GithubRepo) -> Unit,
    onSubmitUserName: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (uiState.userName.isNotEmpty()) {
                            stringResource(R.string.user_repos_title, uiState.userName)
                        } else {
                            stringResource(R.string.repositories)
                        }
                    )
                }
            )
        },
        floatingActionButton = {
            if (!uiState.isLoading && uiState.hasRepos) {
                FloatingActionButton(
                    onClick = onRefreshClick
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null
                    )
                }
            }
        },
        modifier = modifier
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            UserNameInputSection(
                isLoading = uiState.isLoading,
                defaultUserName = uiState.userName,
                onSubmitUserName = onSubmitUserName
            )

            UserReposContentSection(
                uiState = uiState,
                onRetryClick = onRetryClick,
                onRepoClick = onRepoClick,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun UserNameInputSection(
    isLoading: Boolean,
    onSubmitUserName: (String) -> Unit,
    defaultUserName: String = "octocat",
    modifier: Modifier = Modifier
) {

    var inputUserName by remember { mutableStateOf(defaultUserName) }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        OutlinedTextField(
            value = inputUserName,
            onValueChange = { inputUserName = it },
            label = { Text(stringResource(R.string.github_username)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = null
                )
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = { onSubmitUserName(inputUserName) }
            ),
            singleLine = true,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = { onSubmitUserName(inputUserName) },
            enabled = inputUserName.trim().isNotEmpty() && !isLoading
        ) {

            Text(stringResource(R.string.search))
        }
    }
}

@Composable
private fun UserReposContentSection(
    uiState: UserReposUiState,
    onRetryClick: () -> Unit,
    onRepoClick: (GithubRepo) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {

        when {
            uiState.hasError -> {
                ErrorContent(
                    error = uiState.error ?: AppError.UnknownError(),
                    onRetryClick = onRetryClick,
                    modifier = Modifier.fillMaxSize()
                )
            }

            uiState.isLoading -> {
                LoadingContent(
                    modifier = Modifier.fillMaxSize()
                )
            }

            uiState.hasRepos -> {
                ReposContent(
                    repos = uiState.repos,
                    isLoading = false,
                    onRepoClick = onRepoClick,
                    modifier = Modifier.fillMaxSize()
                )
            }

            else -> {
                EmptyContent(
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Success State")
@Composable
private fun UserReposContentSuccessPreview() {
    AndroidTestAppTheme {
        UserReposContent(
            uiState = UserReposUiState(
                userName = "octocat",
                repos = listOf(
                    GithubRepo(
                        name = "Hello-World",
                        openIssuesCount = 5
                    ),
                    GithubRepo(
                        name = "git-consortium",
                        openIssuesCount = 12
                    ),
                    GithubRepo(
                        name = "linguist",
                        openIssuesCount = 23
                    )
                ),
                isLoading = false,
                error = null
            ),
            onRefreshClick = {},
            onRetryClick = {},
            onRepoClick = {},
            onSubmitUserName = {}
        )
    }
}

@Preview(showBackground = true, name = "Loading State")
@Composable
private fun UserReposContentLoadingPreview() {
    AndroidTestAppTheme {
        UserReposContent(
            uiState = UserReposUiState(
                userName = "octocat",
                repos = emptyList(),
                isLoading = true,
                error = null
            ),
            onRefreshClick = {},
            onRetryClick = {},
            onRepoClick = {},
            onSubmitUserName = {}
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun UserReposContentErrorPreview() {
    AndroidTestAppTheme {
        UserReposContent(
            uiState = UserReposUiState(
                userName = "octocat",
                repos = emptyList(),
                isLoading = false,
                error = AppError.NetworkError("Network error occurred")
            ),
            onRefreshClick = {},
            onRetryClick = {},
            onRepoClick = {},
            onSubmitUserName = {}
        )
    }
}

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun UserReposContentEmptyPreview() {
    AndroidTestAppTheme {
        UserReposContent(
            uiState = UserReposUiState(
                userName = "octocat",
                repos = emptyList(),
                isLoading = false,
                error = null
            ),
            onRefreshClick = {},
            onRetryClick = {},
            onRepoClick = {},
            onSubmitUserName = {}
        )
    }
}
