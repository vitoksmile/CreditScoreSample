package com.viktormykhailiv.sample.creditscore

import app.cash.turbine.test
import com.viktormykhailiv.creditscore.domain.CreditScore
import com.viktormykhailiv.creditscore.domain.CreditScoreRepository
import com.viktormykhailiv.sample.creditscore.overview.CreditScoreUiState
import com.viktormykhailiv.sample.creditscore.overview.CreditScoreViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CreditScoreViewModelTest {

    private val repository: CreditScoreRepository = mockk()
    private lateinit var viewModel: CreditScoreViewModel

    @Test
    fun `initial state is loading`() = runTest {
        // Arrange
        every { repository.getCreditScore() } returns emptyFlow()
        setUp()

        // Verify
        viewModel.uiState.test {
            assertEquals(
                CreditScoreUiState.Loading,
                awaitItem(),
            )
            ensureAllEventsConsumed()
        }
    }

    @Test
    fun `success state`() = runTest {
        // Arrange
        val creditScore = CreditScore(
            score = 514,
            min = 0,
            max = 700,
        )
        every { repository.getCreditScore() } returns flowOf(Result.success(creditScore))
        setUp()

        // Verify
        viewModel.uiState.test {
            skipItems(1)
            assertEquals(
                CreditScoreUiState.CreditScore(score = 514, min = 0, max = 700),
                awaitItem(),
            )
            ensureAllEventsConsumed()
        }
    }

    @Test
    fun `failure state`() = runTest {
        // Arrange
        val error = IllegalStateException("Something went wrong")
        every { repository.getCreditScore() } returns flowOf(Result.failure(error))
        setUp()

        // Verify
        viewModel.uiState.test {
            skipItems(1)
            assertEquals(
                CreditScoreUiState.Failure("Something went wrong"),
                awaitItem(),
            )
            ensureAllEventsConsumed()
        }
    }

    @Test
    fun `failure state with default message`() = runTest {
        // Arrange
        val error = IllegalStateException()
        every { repository.getCreditScore() } returns flowOf(Result.failure(error))
        setUp()

        // Verify
        viewModel.uiState.test {
            skipItems(1)
            assertEquals(
                CreditScoreUiState.Failure("Unknown error"),
                awaitItem(),
            )
            ensureAllEventsConsumed()
        }
    }

    // Note: this method must be called after mocking CreditScoreRepository
    // because the repository is called right after constructor
    private fun setUp() {
        viewModel = CreditScoreViewModel(repository)
    }

}
