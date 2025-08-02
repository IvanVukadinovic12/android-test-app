package com.nfinnova.androidtestapp.data.network.di

import com.nfinnova.androidtestapp.data.network.UrlProvider
import com.nfinnova.androidtestapp.data.network.UrlProviderInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UrlProviderModule {

    @Provides
    @Singleton
    fun providesUrlProvider(): UrlProviderInterface {

        return UrlProvider()
    }
}