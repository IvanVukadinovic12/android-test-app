package com.nfinnova.androidtestapp.data.network.services.github.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GithubUserResponse(

    @SerialName("login")
    val login: String? = null,

    @SerialName("avatar_url")
    val avatarUrl: String? = null,

    @SerialName("name")
    val name: String? = null
)
