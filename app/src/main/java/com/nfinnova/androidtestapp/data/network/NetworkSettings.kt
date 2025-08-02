package com.nfinnova.androidtestapp.data.network

object NetworkSettings {

    const val CACHE_FILE = ".network_cache"
    const val CACHE_SIZE = 10485760L // = 10 MB

    const val DEFAULT_CONNECTION_TIMEOUT = 30L
    const val DEFAULT_WRITE_TIMEOUT = 15L
    const val DEFAULT_READ_TIMEOUT = 60L
}