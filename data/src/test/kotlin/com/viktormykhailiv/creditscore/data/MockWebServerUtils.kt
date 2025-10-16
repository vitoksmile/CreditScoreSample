package com.viktormykhailiv.creditscore.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

@Suppress("JSON_FORMAT_REDUNDANT")
inline fun <reified T : Any> MockWebServer.createApiService(): T {
    val converterFactory = Json { ignoreUnknownKeys = true }
        .asConverterFactory("application/json; charset=UTF8".toMediaType())
    return Retrofit.Builder()
        .baseUrl(url("/"))
        .addConverterFactory(converterFactory)
        .build()
        .create<T>()
}

fun MockWebServer.mockResponse(responseCode: Int, body: String) {
    val response = MockResponse()
        .setResponseCode(responseCode)
        .setBody(body)

    enqueue(response)
}
