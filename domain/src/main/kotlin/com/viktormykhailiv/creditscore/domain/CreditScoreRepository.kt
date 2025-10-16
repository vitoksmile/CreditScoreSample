package com.viktormykhailiv.creditscore.domain

import kotlinx.coroutines.flow.Flow

interface CreditScoreRepository {

    fun getCreditScore(): Flow<Result<CreditScore>>

}