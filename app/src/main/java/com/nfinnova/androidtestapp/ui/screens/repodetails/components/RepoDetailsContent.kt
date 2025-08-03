package com.nfinnova.androidtestapp.ui.screens.repodetails.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nfinnova.androidtestapp.R
import com.nfinnova.androidtestapp.domain.errors.AppError
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubTagCommit
import com.nfinnova.androidtestapp.domain.models.GithubUser
import com.nfinnova.androidtestapp.ui.screens.repodetails.RepoDetailsUiState
import com.nfinnova.androidtestapp.ui.theme.AndroidTestAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepoDetailsContent(
    uiState: RepoDetailsUiState,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.repository_details))
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when {

                uiState.hasError -> {

                    RepoDetailsErrorContent(
                        error = uiState.error ?: AppError.UnknownError(),
                        onRetryClick = onRetryClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                uiState.isLoading -> {

                    RepoDetailsLoadingContent(
                        modifier = Modifier.fillMaxSize()
                    )
                }

                uiState.hasData -> {

                    RepoDetailsSuccessContent(
                        user = uiState.user,
                        repoDetails = uiState.repoDetails,
                        tags = uiState.tags,
                        hasTags = uiState.hasTags,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                else -> {

                    RepoDetailsErrorContent(
                        error = AppError.UnknownError(),
                        onRetryClick = onRetryClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun RepoDetailsSuccessContent(
    user: GithubUser?,
    repoDetails: GithubRepoDetails?,
    tags: List<GithubTag>,
    hasTags: Boolean,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {

        item {

            RepoDetailsHeader(
                user = user,
                repoDetails = repoDetails,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 16.dp)
            )
        }

        item {

            Text(
                text = stringResource(R.string.tags),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        if (!hasTags) {

            item {
                EmptyTagsItem()
            }

        } else {

            items(
                items = tags,
                key = { tag -> tag.name }
            ) { tag ->

                TagItem(
                    tag = tag,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Success State")
@Composable
private fun RepoDetailsContentSuccessPreview() {
    AndroidTestAppTheme {
        RepoDetailsContent(
            uiState = RepoDetailsUiState(
                userName = "octocat",
                repoName = "Hello-World",
                isLoading = false,
                user = GithubUser(
                    login = "octocat",
                    name = "The Octocat",
                    avatarUrl = "https://github.com/images/error/octocat_happy.gif"
                ),
                repoDetails = GithubRepoDetails(
                    name = "Hello-World",
                    forksCount = 1234,
                    watchersCount = 5678
                ),
                tags = listOf(
                    GithubTag(
                        name = "v1.0.0",
                        commit = GithubTagCommit(
                            sha = "abcd1234567890abcdef1234567890abcdef1234"
                        )
                    ),
                    GithubTag(
                        name = "v0.9.0",
                        commit = GithubTagCommit(
                            sha = "efgh5678901234567890efgh5678901234567890"
                        )
                    )
                ),
                error = null
            ),
            onBackClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Loading State")
@Composable
private fun RepoDetailsContentLoadingPreview() {
    AndroidTestAppTheme {
        RepoDetailsContent(
            uiState = RepoDetailsUiState(
                userName = "octocat",
                repoName = "Hello-World",
                isLoading = true,
                error = null
            ),
            onBackClick = {},
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun RepoDetailsContentErrorPreview() {
    AndroidTestAppTheme {
        RepoDetailsContent(
            uiState = RepoDetailsUiState(
                userName = "octocat",
                repoName = "Hello-World",
                isLoading = false,
                error = AppError.HttpError(404, "Repository not found")
            ),
            onBackClick = {},
            onRetryClick = {}
        )
    }
}
