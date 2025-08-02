package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubTagResponse(

    @SerialName("name")
    val name: String? = null,

    @SerialName("commit")
    val commit: GithubTagCommit? = null
)

@Serializable
data class GithubTagCommit(
    @SerialName("sha")
    val sha: String? = null,

    @SerialName("url")
    val url: String? = null
)
