package com.viktormykhailiv.creditscore.data.network

import com.viktormykhailiv.creditscore.data.BuildConfig
import com.viktormykhailiv.creditscore.data.CreditScoreRepositoryImpl
import com.viktormykhailiv.creditscore.domain.CreditScoreRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create

@Module
@InstallIn(SingletonComponent::class)
internal class NetworkModule {

    @Provides
    fun provideRepository(
        impl: CreditScoreRepositoryImpl
    ): CreditScoreRepository = impl

    @Provides
    fun provideJson(): Json =
        Json {
            ignoreUnknownKeys = true
        }

    @Provides
    fun converterFactory(
        json: Json,
    ): Converter.Factory =
        json.asConverterFactory("application/json; charset=UTF8".toMediaType())

    @Provides
    fun provideRetrofit(
        converterFactory: Converter.Factory,
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .addConverterFactory(converterFactory)
            .build()

    @Provides
    fun provideApiService(
        retrofit: Retrofit,
    ): CreditReportApiService =
        retrofit.create()

}
