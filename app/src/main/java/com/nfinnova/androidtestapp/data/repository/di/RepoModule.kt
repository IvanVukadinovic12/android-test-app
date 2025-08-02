package com.nfinnova.androidtestapp.data.repository.di

import com.nfinnova.androidtestapp.data.network.services.github.GithubServiceInterface
import com.nfinnova.androidtestapp.data.repository.github.GithubRepository
import com.nfinnova.androidtestapp.data.repository.github.GithubRepositoryInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepoModule {

    @Provides
    @Singleton
    fun provideGithubRepository(
        githubService: GithubServiceInterface
    ): GithubRepositoryInterface {

        return GithubRepository(githubService)
    }
}