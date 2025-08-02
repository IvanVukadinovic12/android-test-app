package com.nfinnova.androidtestapp.data.network.mappers

import com.nfinnova.androidtestapp.data.network.services.github.models.GithubTagResponse
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubTagCommit
import com.nfinnova.androidtestapp.data.network.services.github.models.GithubTagCommit as GithubTagCommitResponse

fun List<GithubTagResponse>.toGithubTags(): List<GithubTag> {

    return mapNotNull { it.toGithubTag() }
}

fun GithubTagResponse.toGithubTag(): GithubTag {

    return GithubTag(
        name = name.orEmpty(),
        commit = commit.toGithubTagCommit()
    )
}

fun GithubTagCommitResponse?.toGithubTagCommit(): GithubTagCommit? {

    return this?.let {

        GithubTagCommit(
            sha = sha.orEmpty(),
            url = url.orEmpty()
        )
    }
}
