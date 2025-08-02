package com.nfinnova.androidtestapp.data.network.services.github.di

import com.nfinnova.androidtestapp.data.network.services.github.GithubApi
import com.nfinnova.androidtestapp.data.network.services.github.GithubService
import com.nfinnova.androidtestapp.data.network.services.github.GithubServiceInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object GithubServiceModule {

    @Provides
    @Singleton
    fun provideGithubService(
        githubApi: GithubApi
    ): GithubServiceInterface {

        return GithubService(githubApi)
    }
}