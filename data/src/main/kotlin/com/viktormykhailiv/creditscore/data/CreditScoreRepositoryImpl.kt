package com.viktormykhailiv.creditscore.data

import com.viktormykhailiv.creditscore.data.network.CreditReportApiService
import com.viktormykhailiv.creditscore.domain.CreditScore
import com.viktormykhailiv.creditscore.domain.CreditScoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

internal class CreditScoreRepositoryImpl @Inject constructor(
    private val apiService: CreditReportApiService,
) : CreditScoreRepository {

    override fun getCreditScore(): Flow<Result<CreditScore>> = flow {
        val data = runCatching { apiService.getCreditReport() }
            .map { response ->
                CreditScore(
                    score = response.info.score,
                    min = response.info.min,
                    max = response.info.max,
                )
            }

        emit(data)
    }

}