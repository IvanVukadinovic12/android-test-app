package com.nfinnova.androidtestapp.data.network.mappers

import com.nfinnova.androidtestapp.data.network.services.github.models.GithubUserResponse
import com.nfinnova.androidtestapp.domain.models.GithubUser

fun GithubUserResponse?.toGithubUser(): GithubUser? {

    return this?.let {

        GithubUser(
            login = login.orEmpty(),
            avatarUrl = avatarUrl.orEmpty(),
            name = name
        )
    }
}
