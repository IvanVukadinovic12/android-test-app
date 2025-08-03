package com.nfinnova.androidtestapp.data.network.services.github

import com.nfinnova.androidtestapp.data.network.services.github.models.GithubRepoDetailsResponse
import com.nfinnova.androidtestapp.data.network.services.github.models.GithubRepoResponse
import com.nfinnova.androidtestapp.data.network.services.github.models.GithubTagResponse
import com.nfinnova.androidtestapp.data.network.services.github.models.GithubUserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GithubApi {

    @GET("users/{username}")
    suspend fun getUserDetails(
        @Path("username") username: String
    ): Response<GithubUserResponse>

    @GET("users/{username}/repos")
    suspend fun getUserRepos(
        @Path("username") username: String
    ): Response<List<GithubRepoResponse>>

    @GET("repos/{username}/{repo}")
    suspend fun getRepoDetails(
        @Path("username") username: String,
        @Path("repo") repo: String
    ): Response<GithubRepoDetailsResponse>

    @GET("repos/{username}/{repo}/tags")
    suspend fun getRepoTags(
        @Path("username") username: String,
        @Path("repo") repo: String,
        @Query("per_page") perPage: Int
    ): Response<List<GithubTagResponse>>
}