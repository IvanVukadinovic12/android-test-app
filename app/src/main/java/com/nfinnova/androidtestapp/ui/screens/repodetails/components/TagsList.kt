package com.nfinnova.androidtestapp.ui.screens.repodetails.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubTagCommit
import com.nfinnova.androidtestapp.ui.theme.AndroidTestAppTheme

@Composable
fun TagsList(
    tags: List<GithubTag>,
    modifier: Modifier = Modifier
) {

    if (tags.isEmpty()) {

        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "No tags found",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
                
                Text(
                    text = "This repository doesn't have any tags yet",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }

    } else {

        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            item {

                Text(
                    text = "Tags (${tags.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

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

@Preview(showBackground = true, name = "Tags List")
@Composable
private fun TagsListPreview() {
    AndroidTestAppTheme {
        TagsList(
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
                ),
                GithubTag(
                    name = "v0.8.1",
                    commit = GithubTagCommit(
                        sha = "ijkl9012345678901234ijkl9012345678901234"
                    )
                )
            )
        )
    }
}

@Preview(showBackground = true, name = "Empty Tags")
@Composable
private fun TagsListEmptyPreview() {
    AndroidTestAppTheme {
        TagsList(tags = emptyList())
    }
}
