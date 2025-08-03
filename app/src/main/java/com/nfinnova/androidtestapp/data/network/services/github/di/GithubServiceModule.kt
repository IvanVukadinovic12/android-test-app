package com.nfinnova.androidtestapp.data.network.services.github.di

import com.nfinnova.androidtestapp.data.network.UrlProviderInterface
import com.nfinnova.androidtestapp.data.network.config.RetrofitBuilder
import com.nfinnova.androidtestapp.data.network.services.github.GithubApi
import com.nfinnova.androidtestapp.data.network.services.github.GithubService
import com.nfinnova.androidtestapp.data.network.services.github.GithubServiceInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
private annotation class InternalGithubServiceModule

@Module
@InstallIn(SingletonComponent::class)
object GithubServiceModule {

    @Provides
    @Singleton
    @InternalGithubServiceModule
    fun provideRetrofit(
        retrofitBuilder: RetrofitBuilder,
        urlProvider: UrlProviderInterface
    ): Retrofit {

        return retrofitBuilder.buildRetrofit(baseUrl = urlProvider.githubBaseUrl())
    }

    @Provides
    @Singleton
    fun provideGithubApi(
        @InternalGithubServiceModule retrofit: Retrofit
    ): GithubApi {

        return retrofit.create(GithubApi::class.java)
    }

    @Provides
    @Singleton
    fun provideGithubService(
        githubApi: GithubApi
    ): GithubServiceInterface {

        return GithubService(githubApi)
    }
}