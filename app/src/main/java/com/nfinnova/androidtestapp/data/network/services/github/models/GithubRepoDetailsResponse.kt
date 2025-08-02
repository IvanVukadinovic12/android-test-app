package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubRepoDetailsResponse(

    @SerialName("name")
    val name: String,

    @SerialName("forks_count")
    val forksCount: Int,

    @SerialName("watchers_count")
    val watchersCount: Int
)