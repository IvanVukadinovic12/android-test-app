package com.nfinnova.androidtestapp.domain.errors

import kotlinx.serialization.json.Json
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

private const val TIMEOUT_ERROR_MESSAGE = "Request timed out"
private const val NETWORK_ERROR_MESSAGE = "No network connection"
private const val UNKNOWN_ERROR_MESSAGE = "An unexpected error occurred"
private const val HTTP_ERROR_FORMAT = "HTTP %d: %s"

private val json = Json {
    ignoreUnknownKeys = true
    coerceInputValues = true
}

fun Throwable.toAppError(): AppError {

    return when (this) {

        is SocketTimeoutException -> AppError.TimeoutError(TIMEOUT_ERROR_MESSAGE)
        is IOException -> AppError.NetworkError(NETWORK_ERROR_MESSAGE)
        is HttpException -> toAppError()
        else -> AppError.UnknownError(UNKNOWN_ERROR_MESSAGE)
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
