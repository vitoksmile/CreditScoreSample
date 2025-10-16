package com.viktormykhailiv.creditscore.data.network

import retrofit2.http.GET

internal interface CreditReportApiService {

    @GET("endpoint.json")
    suspend fun getCreditReport(): CreditReportModel

}
