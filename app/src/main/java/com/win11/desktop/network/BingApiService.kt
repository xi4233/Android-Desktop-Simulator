package com.win11.desktop.network

import com.win11.desktop.data.BingImageResponse
import retrofit2.http.GET

interface BingApiService {
    @GET("HPImageArchive.aspx?format=js&idx=0&n=1&mkt=zh-CN")
    suspend fun getBingImage(): BingImageResponse
}
