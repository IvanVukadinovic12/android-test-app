package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubRepoDetailsResponse(

    @SerialName("name")
    val name: String? = null,

    @SerialName("forks_count")
    val forksCount: Int? = null,

    @SerialName("watchers_count")
    val watchersCount: Int? = null
)