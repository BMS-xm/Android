package com.example.studying.data

import android.content.ContentValues.TAG
import android.util.Log
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiAppDetailsService {
    @GET("catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): Response<AppDetailsDto>
}

class AppDetailsApi {
    private val retrofit = Retrofit.Builder()
        .baseUrl("http://185.103.109.134/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val apiAppDetailsService = retrofit.create(ApiAppDetailsService::class.java)

    suspend fun get(id: String): AppDetailsDto {
        var app = AppDetailsDto(
            "fa2e31b8-1234-4cf7-9914-108a170a1b01",
            "QuickNote",
            "QuickSoft Inc.",
            "Производительность",
            3,
            8.2,
            "https://fastly.picsum.photos/id/237/200/200.jpg?hmac=zHUGikXUDyLCCmvyww1izLK3R3k8oRYBRiTizZEdyfI",
            listOf(
                "https://fastly.picsum.photos/id/2/200/200.jpg?hmac=isSWZUpv7D1D156XcADPOCZlfCG9mmvb8OlXFdvLdK0",
                "https://fastly.picsum.photos/id/3/200/200.jpg?hmac=N5yYUNYl5gOUcaMmTtnNNtx839TN2qaNM4SaXhQl65U",
                "https://fastly.picsum.photos/id/4/200/200.jpg?hmac=ozRrjh7SMobdmKcOU0f5sWYszFW9Or1c90qeq7uqtuw",
                "https://fastly.picsum.photos/id/5/200/200.jpg?hmac=oN9VtXdJYLSFssji8vCr48JaI-e5Zi4eH9GAiYBB_Ig",
                "https://fastly.picsum.photos/id/6/200/200.jpg?hmac=g4Q9Vcu5Ohm8Rwap3b6HSIxUfIALZ6BasESHhw7VjLE",
            ),
            "QuickNote — практичное приложение для хранения, организации и быстрой фиксации идей."
        )
        val response = apiAppDetailsService.getAppDetails(id)
        if (response.isSuccessful && response.body() != null) {
            app = response.body()!!
        } else {
            Log.e(TAG,  "Ошибка: ${response.code()} - ${response.message()}")
        }
        return app
    }
}