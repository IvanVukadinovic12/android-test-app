package com.nfinnova.androidtestapp.data.network

import com.nfinnova.androidtestapp.BuildConfig.BASE_URL

class UrlProvider : UrlProviderInterface {

    override fun baseUrl(): String {

        return BASE_URL
    }
}