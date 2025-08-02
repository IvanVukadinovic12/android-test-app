package com.nfinnova.androidtestapp.data.network.di

import android.content.Context
import android.content.Context.CONNECTIVITY_SERVICE
import android.net.ConnectivityManager
import com.nfinnova.androidtestapp.data.network.config.ConnectivityInterceptor
import com.nfinnova.androidtestapp.data.network.config.RetrofitBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun providesConnectivityInterceptor(
        connectivityManager: ConnectivityManager
    ): ConnectivityInterceptor {

        return ConnectivityInterceptor(connectivityManager)
    }

    @Provides
    @Singleton
    fun providesConnectivityManager(
        @ApplicationContext context: Context
    ): ConnectivityManager {

        return context.getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager
    }

    @Provides
    @Singleton
    fun providesRetrofitBuilder(
        connectivityInterceptor: ConnectivityInterceptor
    ): RetrofitBuilder {

        return RetrofitBuilder(connectivityInterceptor)
    }

    @Provides
    @Singleton
    @Named("retrofit")
    fun providesRetrofit(
        retrofitBuilder: RetrofitBuilder
    ): Retrofit {

        return retrofitBuilder.retrofit
    }
}
