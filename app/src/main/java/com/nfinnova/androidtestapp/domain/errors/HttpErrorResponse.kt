package com.nfinnova.androidtestapp.domain.errors

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HttpErrorResponse(

    @SerialName("message")
    val message: String,

    @SerialName("documentation_url")
    val documentationUrl: String? = null,

    @SerialName("status")
    val status: String? = null
)
