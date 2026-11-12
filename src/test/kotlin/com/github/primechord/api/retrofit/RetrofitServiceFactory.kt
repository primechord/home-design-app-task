package com.github.primechord.api.retrofit

import com.github.primechord.common.API_BASE_URL
import com.github.primechord.common.PLANNER_API_KEY
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit

fun authInterceptor() = Interceptor { chain ->
    val request: Request = chain.request()
        .newBuilder()
        .header("Authorization", "Bearer $PLANNER_API_KEY")
        .build()
    chain.proceed(request)
}

object RetrofitServiceFactory {
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor())
        .build()

    val json = Json { ignoreUnknownKeys = true }
    val converterFactory = json.asConverterFactory("application/json".toMediaType())

    fun <T> createService(service: Class<T>): T =
        Retrofit.Builder()
            .baseUrl(API_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(converterFactory)
            .build()
            .create(service)
}
