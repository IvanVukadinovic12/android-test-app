package com.nfinnova.androidtestapp.data.network.services.github

import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubUser

interface GithubServiceInterface {

    suspend fun getUserDetails(userName: String): GithubUser?

    suspend fun getUserRepos(userName: String): List<GithubRepo>

    suspend fun getRepoDetails(userName: String, repo: String): GithubRepoDetails?

    suspend fun getRepoTags(userName: String, repo: String, perPage: Int): List<GithubTag>
}