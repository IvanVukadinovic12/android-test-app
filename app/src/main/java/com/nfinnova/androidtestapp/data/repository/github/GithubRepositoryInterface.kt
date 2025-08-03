package com.nfinnova.androidtestapp.data.repository.github

import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubUser
import com.nfinnova.androidtestapp.util.Resource
import kotlinx.coroutines.flow.Flow

interface GithubRepositoryInterface {

    suspend fun getUserDetails(userName: String): Flow<Resource<GithubUser?>>

    suspend fun getUserRepos(userName: String): Flow<Resource<List<GithubRepo>>>

    suspend fun getRepoDetails(userName: String, repo: String): Flow<Resource<GithubRepoDetails?>>

    suspend fun getRepoTags(
        userName: String,
        repo: String,
        perPage: Int
    ): Flow<Resource<List<GithubTag>>>
}