package com.nfinnova.androidtestapp.domain.errors

import com.nfinnova.androidtestapp.data.network.config.NoConnectivityException
import com.nfinnova.androidtestapp.domain.errors.AppError.ConnectivityError
import com.nfinnova.androidtestapp.domain.errors.AppError.TimeoutError
import com.nfinnova.androidtestapp.domain.errors.AppError.UnknownError
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import java.net.SocketTimeoutException

private const val TIMEOUT_ERROR_MESSAGE = "Request timed out"
private const val CONNECTIVITY_ERROR_MESSAGE = "No internet connection"
private const val UNKNOWN_ERROR_MESSAGE = "An unexpected error occurred"
private const val HTTP_ERROR_FORMAT = "HTTP %d: %s"

private val json = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
}

fun Throwable.toAppError(): AppError {

    return when (this) {

        is SocketTimeoutException  -> TimeoutError(TIMEOUT_ERROR_MESSAGE)
        is NoConnectivityException -> ConnectivityError(message ?: CONNECTIVITY_ERROR_MESSAGE)
        is HttpException           -> toAppError()
        else                       -> UnknownError(UNKNOWN_ERROR_MESSAGE)
    }
}

private fun HttpException.toAppError(): AppError {

    val errorBody = response()?.errorBody()?.string()
    val code = code()

    if (errorBody == null) {

        return AppError.HttpError(
            code = code,
            message = HTTP_ERROR_FORMAT.format(code, message())
        )
    }

    return try {

        val errorResponse = json.decodeFromString<HttpErrorResponse>(errorBody)
        AppError.HttpError(
            code = code,
            message = errorResponse.message,
            documentationUrl = errorResponse.documentationUrl
        )

    } catch (e: Exception) {

        AppError.HttpError(
            code = code,
            message = HTTP_ERROR_FORMAT.format(code, message())
        )
    }
}
