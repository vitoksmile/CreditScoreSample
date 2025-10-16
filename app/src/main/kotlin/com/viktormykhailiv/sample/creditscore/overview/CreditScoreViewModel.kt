package com.viktormykhailiv.sample.creditscore.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.viktormykhailiv.creditscore.domain.CreditScoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CreditScoreViewModel @Inject constructor(
    repository: CreditScoreRepository,
) : ViewModel() {

    val uiState: StateFlow<CreditScoreUiState> =
        repository.getCreditScore()
            .map { result ->
                result
                    .map {
                        CreditScoreUiState.CreditScore(
                            score = it.score,
                            min = it.min,
                            max = it.max,
                        )
                    }
                    .getOrElse {
                        CreditScoreUiState.Failure(it.message ?: "Unknown error")
                    }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = CreditScoreUiState.Loading,
            )

}
