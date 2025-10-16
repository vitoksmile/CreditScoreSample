package com.viktormykhailiv.creditscore.data.network

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@OptIn(InternalSerializationApi::class)
@Serializable
internal data class CreditReportModel(
    @SerialName("creditReportInfo")
    val info: Info,
) {

    @Serializable
    data class Info(
        @SerialName("score")
        val score: Int,
        @SerialName("minScoreValue")
        val min: Int,
        @SerialName("maxScoreValue")
        val max: Int,
    )

}
