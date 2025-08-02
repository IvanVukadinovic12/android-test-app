package com.nfinnova.androidtestapp.domain.models

data class GithubTag(
    val name: String,
    val commit: GithubTagCommit?
)

data class GithubTagCommit(
    val sha: String,
    val url: String
)
