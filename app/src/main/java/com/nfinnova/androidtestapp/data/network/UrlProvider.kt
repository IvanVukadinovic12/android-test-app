package com.nfinnova.androidtestapp.data.network

import com.nfinnova.androidtestapp.BuildConfig.GITHUB_BASE_URL

class UrlProvider : UrlProviderInterface {

    override fun githubBaseUrl(): String {

        return GITHUB_BASE_URL
    }
}