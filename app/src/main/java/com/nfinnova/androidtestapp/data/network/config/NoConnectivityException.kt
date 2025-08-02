package com.nfinnova.androidtestapp.data.network.config

import java.io.IOException

/**
 * Custom exception thrown when there's no network connectivity
 */
class NoConnectivityException(message: String = "No internet connection available") : IOException(message)
