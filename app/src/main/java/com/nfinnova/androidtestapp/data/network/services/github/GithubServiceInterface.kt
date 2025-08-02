package com.nfinnova.androidtestapp.data.network.services.github

interface GithubServiceInterface {

    suspend fun getUserDetails()

    suspend fun getUserRepos()

    suspend fun getRepoDetails()

    suspend fun getRepoTags()
}