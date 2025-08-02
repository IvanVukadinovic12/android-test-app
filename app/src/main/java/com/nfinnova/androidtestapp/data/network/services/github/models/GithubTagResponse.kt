package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubTagResponse(

    @SerialName("name")
    val name: String,

    @SerialName("zipball_url")
    val zipballUrl: String,

    @SerialName("tarball_url")
    val tarballUrl: String,

    @SerialName("commit")
    val commit: GithubTagCommit,

    @SerialName("node_id")
    val nodeId: String
)

@Serializable
data class GithubTagCommit(
    @SerialName("sha")
    val sha: String,

    @SerialName("url")
    val url: String
)
