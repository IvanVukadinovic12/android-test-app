package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubRepoResponse(

    @SerialName("name")
    val name: String? = null,

    @SerialName("open_issues_count")
    val openIssuesCount: Int? = null
)