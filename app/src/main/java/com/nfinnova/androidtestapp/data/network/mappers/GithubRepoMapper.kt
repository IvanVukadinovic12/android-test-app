package com.nfinnova.androidtestapp.data.network.mappers

import com.nfinnova.androidtestapp.data.network.services.github.models.GithubRepoResponse
import com.nfinnova.androidtestapp.domain.models.GithubRepo

fun List<GithubRepoResponse>.toGithubRepos(): List<GithubRepo> {

    return mapNotNull { it.toGithubRepo() }
}

fun GithubRepoResponse?.toGithubRepo(): GithubRepo? {

    return this?.let {

        GithubRepo(
            name = name.orEmpty(),
            openIssuesCount = openIssuesCount ?: 0
        )
    }
}
