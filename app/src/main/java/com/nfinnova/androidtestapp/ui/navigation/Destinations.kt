package com.nfinnova.androidtestapp.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object UserReposRoute

@Serializable
data class RepoDetailsRoute(
    val userName: String,
    val repoName: String
)
