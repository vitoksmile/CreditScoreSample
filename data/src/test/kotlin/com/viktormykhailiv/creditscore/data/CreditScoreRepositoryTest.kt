package com.viktormykhailiv.creditscore.data

import com.viktormykhailiv.creditscore.data.network.CreditReportApiService
import com.viktormykhailiv.creditscore.domain.CreditScoreRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.MissingFieldException
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import java.net.HttpURLConnection.HTTP_OK
import java.net.HttpURLConnection.HTTP_BAD_REQUEST

class CreditScoreRepositoryTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: CreditReportApiService
    private lateinit var repository: CreditScoreRepository

    @Before
    fun setUp() {
        mockWebServer = MockWebServer()
        mockWebServer.start()

        apiService = mockWebServer.createApiService()

        repository = CreditScoreRepositoryImpl(apiService)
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
        val result = repository.getCreditScore().first()

        // Verify
        assertTrue(result.isSuccess)
        val creditScore = result.getOrThrow()
        assertEquals(514, creditScore.score)
        assertEquals(0, creditScore.min)
        assertEquals(700, creditScore.max)
    }

    @OptIn(ExperimentalSerializationApi::class)
    @Test
    fun `missing field response`() = runTest {
        // Arrange
        mockWebServer.mockResponse(
            responseCode = HTTP_OK,
            body = MISSING_FIELD_RESPONSE,
        )

        // Act
        val result = repository.getCreditScore().first()

        // Verify
        assertTrue(result.isFailure)
        assertEquals(MissingFieldException::class, result.exceptionOrNull()!!::class)
    }

    @Test
    fun `failed response`() = runTest {
        // Arrange
        mockWebServer.mockResponse(
            responseCode = HTTP_BAD_REQUEST,
            body = "",
        )

        // Act
        val result = repository.getCreditScore().first()

        // Verify
        assertTrue(result.isFailure)
        assertEquals(HttpException::class, result.exceptionOrNull()!!::class)

    }

}