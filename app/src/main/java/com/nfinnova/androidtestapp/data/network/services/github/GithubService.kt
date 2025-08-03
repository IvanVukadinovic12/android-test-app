package com.nfinnova.androidtestapp.data.network.services.github

import com.nfinnova.androidtestapp.data.network.mappers.toGithubRepoDetails
import com.nfinnova.androidtestapp.data.network.mappers.toGithubRepos
import com.nfinnova.androidtestapp.data.network.mappers.toGithubTags
import com.nfinnova.androidtestapp.data.network.mappers.toGithubUser
import com.nfinnova.androidtestapp.domain.models.GithubRepo
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubUser
import retrofit2.HttpException

class GithubService(
    private val githubApi: GithubApi
) : GithubServiceInterface {

    override suspend fun getUserDetails(userName: String): GithubUser? {

        val response = githubApi.getUserDetails(userName)

        return if (response.isSuccessful) {

            response.body()?.toGithubUser()

        } else {

            throw HttpException(response)
        }
    }

    override suspend fun getUserRepos(userName: String): List<GithubRepo> {

        val response = githubApi.getUserRepos(userName)

        return if (response.isSuccessful) {

            response.body()?.toGithubRepos().orEmpty()

        } else {

            throw HttpException(response)
        }
    }

    override suspend fun getRepoDetails(userName: String, repo: String): GithubRepoDetails? {

        val response = githubApi.getRepoDetails(userName, repo)

        return if (response.isSuccessful) {

            response.body()?.toGithubRepoDetails()

        } else {

            throw HttpException(response)
        }
    }

    override suspend fun getRepoTags(
        userName: String,
        repo: String,
        perPage: Int
    ): List<GithubTag> {

        val response = githubApi.getRepoTags(userName, repo, perPage)

        return if (response.isSuccessful) {

            response.body()?.toGithubTags().orEmpty()

        } else {

            throw HttpException(response)
        }
    }
}