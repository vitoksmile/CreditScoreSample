package com.viktormykhailiv.sample.creditscore.overview

sealed interface CreditScoreUiState {

    data object Loading : CreditScoreUiState

    data class Failure(
        val message: String,
    ) : CreditScoreUiState

    data class CreditScore(
        val score: Int,
        val min: Int,
        val max: Int,
    ) : CreditScoreUiState

}
