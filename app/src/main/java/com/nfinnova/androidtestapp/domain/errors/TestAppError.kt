package com.nfinnova.androidtestapp.domain.errors

data class TestAppError(
    val error: ErrorMessages,
    val messages: List<String> = emptyList(),
    val timeStamp: String = ""
)
