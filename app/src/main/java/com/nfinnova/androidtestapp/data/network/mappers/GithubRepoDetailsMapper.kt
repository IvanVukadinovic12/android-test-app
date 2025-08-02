package com.nfinnova.androidtestapp.data.network.mappers

import com.nfinnova.androidtestapp.data.network.services.github.models.GithubRepoDetailsResponse
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails

fun GithubRepoDetailsResponse?.toGithubRepoDetails(): GithubRepoDetails? {

    return this?.let {

        GithubRepoDetails(
            name = name.orEmpty(),
            forksCount = forksCount ?: 0,
            watchersCount = watchersCount ?: 0
        )
    }
}
