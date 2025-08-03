package com.nfinnova.androidtestapp.data.repository.github

import com.nfinnova.androidtestapp.data.network.services.github.GithubServiceInterface
import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubUser
import com.nfinnova.androidtestapp.util.Resource
import com.nfinnova.androidtestapp.util.resourceFlow
import kotlinx.coroutines.flow.Flow

class GithubRepository(
    private val githubService: GithubServiceInterface
) : GithubRepositoryInterface {

    override suspend fun getUserDetails(
        userName: String
    ): Flow<Resource<GithubUser?>> = resourceFlow {

        githubService.getUserDetails(userName)
    }

    override suspend fun getUserRepos(
        userName: String
    ): Flow<Resource<List<GithubRepo>>> = resourceFlow {

        githubService.getUserRepos(userName)
    }

    override suspend fun getRepoDetails(
        userName: String,
        repo: String
    ): Flow<Resource<GithubRepoDetails?>> = resourceFlow {

        githubService.getRepoDetails(userName, repo)
    }

    override suspend fun getRepoTags(
        userName: String,
        repo: String,
        perPage: Int
    ): Flow<Resource<List<GithubTag>>> = resourceFlow {

        githubService.getRepoTags(userName, repo, perPage)
    }
}