package com.nfinnova.androidtestapp.util

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

inline fun <T> resourceFlow(
    crossinline valueFromAction: suspend () -> T
): Flow<Resource<T>> = flow {

    emit(Resource.Loading)

    try {

        val response = valueFromAction()

        emit(Resource.Success(response))

    } catch (t: Throwable) {

        emit(Resource.Error(t.toString()))
    }
}