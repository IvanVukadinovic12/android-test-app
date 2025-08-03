package com.nfinnova.androidtestapp.ui.screens.userrepos.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.ui.theme.AndroidTestAppTheme

@Composable
fun ReposContent(
    repos: List<GithubRepo>,
    onRepoClick: (GithubRepo) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(
            items = repos,
            key = { repo -> repo.name }
        ) { repo ->
            RepoItem(
                repo = repo,
                onClick = { onRepoClick(repo) }
            )
        }
    }
}

@Preview(showBackground = true, name = "Repos Content")
@Composable
private fun ReposContentPreview() {
    AndroidTestAppTheme {
        ReposContent(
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
            onRepoClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Loading State")
@Composable
private fun ReposContentLoadingPreview() {
    AndroidTestAppTheme {
        ReposContent(
            repos = listOf(
                GithubRepo(
                    name = "Hello-World",
                    openIssuesCount = 5
                )
            ),
            onRepoClick = {}
        )
    }
}
