package com.nfinnova.androidtestapp.data.network.config

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.nfinnova.androidtestapp.data.network.config.NetworkSettings.DEFAULT_CONNECTION_TIMEOUT
import com.nfinnova.androidtestapp.data.network.config.NetworkSettings.DEFAULT_READ_TIMEOUT
import com.nfinnova.androidtestapp.data.network.config.NetworkSettings.DEFAULT_WRITE_TIMEOUT
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.logging.HttpLoggingInterceptor.Level.BODY
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit.SECONDS

class RetrofitBuilder(
    private val connectivityInterceptor: ConnectivityInterceptor
) {

    companion object {

        private const val JSON_FILE_TYPE = "application/json"
    }

    private val okHttpClient: OkHttpClient by lazy {

        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().setLevel(BODY))
            .addInterceptor(connectivityInterceptor)
            .connectTimeout(DEFAULT_CONNECTION_TIMEOUT, SECONDS)
            .readTimeout(DEFAULT_READ_TIMEOUT, SECONDS)
            .writeTimeout(DEFAULT_WRITE_TIMEOUT, SECONDS)
            .build()
    }

    private val contentType = JSON_FILE_TYPE.toMediaType()

    private val json = Json {

        ignoreUnknownKeys = true
        coerceInputValues = true
        encodeDefaults = true
        allowSpecialFloatingPointValues = true
    }

    fun buildRetrofit(baseUrl: String): Retrofit {

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(json.asConverterFactory(contentType))
            .client(okHttpClient)
            .build()
    }
}
