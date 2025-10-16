package com.viktormykhailiv.creditscore.data.network

import com.viktormykhailiv.creditscore.data.MISSING_FIELD_RESPONSE
import com.viktormykhailiv.creditscore.data.SUCCESS_RESPONSE
import com.viktormykhailiv.creditscore.data.createApiService
import com.viktormykhailiv.creditscore.data.mockResponse
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.MissingFieldException
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import java.net.HttpURLConnection.HTTP_OK
import java.net.HttpURLConnection.HTTP_BAD_REQUEST

class CreditReportApiServiceTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: CreditReportApiService

    @Before
    fun setUp() {
        mockWebServer = MockWebServer()
        mockWebServer.start()

        apiService = mockWebServer.createApiService()
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `success response`() = runTest {
        // Arrange
        mockWebServer.mockResponse(
            responseCode = HTTP_OK,
            body = SUCCESS_RESPONSE,
        )

        // Act
        val response = apiService.getCreditReport()

        // Verify
        assertEquals(514, response.info.score)
        assertEquals(0, response.info.min)
        assertEquals(700, response.info.max)
    }

    @OptIn(ExperimentalSerializationApi::class)
    @Test(expected = MissingFieldException::class)
    fun `missing field response`() = runTest {
        // Arrange
        mockWebServer.mockResponse(
            responseCode = HTTP_OK,
            body = MISSING_FIELD_RESPONSE,
        )

        // Act
        apiService.getCreditReport()
    }

    @Test(expected = HttpException::class)
    fun `failed response`() = runTest {
        // Arrange
        mockWebServer.mockResponse(
            responseCode = HTTP_BAD_REQUEST,
            body = "",
        )

        // Act
        apiService.getCreditReport()
    }

}