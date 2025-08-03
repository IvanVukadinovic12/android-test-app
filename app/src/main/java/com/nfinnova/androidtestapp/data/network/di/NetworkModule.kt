package com.nfinnova.androidtestapp.data.network.di

import android.content.Context
import android.net.ConnectivityManager
import com.nfinnova.androidtestapp.data.network.config.ConnectivityInterceptor
import com.nfinnova.androidtestapp.data.network.config.RetrofitBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideConnectivityManager(@ApplicationContext context: Context): ConnectivityManager {

        return context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    }

    @Provides
    fun provideConnectivityInterceptor(
        connectivityManager: ConnectivityManager
    ): ConnectivityInterceptor {

        return ConnectivityInterceptor(connectivityManager)
    }

    @Provides
    fun providesRetrofitBuilder(
        connectivityInterceptor: ConnectivityInterceptor,
    ): RetrofitBuilder {

        return RetrofitBuilder(
            connectivityInterceptor
        )
    }
}
