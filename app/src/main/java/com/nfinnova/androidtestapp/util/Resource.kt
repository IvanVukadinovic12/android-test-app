package com.nfinnova.androidtestapp.util

import com.nfinnova.androidtestapp.domain.errors.AppError

sealed class Resource<out R> {

    data class Success<out T>(val data: T) : Resource<T>()

    data class Error(val error: AppError) : Resource<Nothing>()

    data object Loading : Resource<Nothing>()
}