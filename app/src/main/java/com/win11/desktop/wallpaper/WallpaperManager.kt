package com.win11.desktop.wallpaper

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.win11.desktop.data.BingImageResponse
import com.win11.desktop.data.SettingsDataStore
import com.win11.desktop.data.WallpaperType
import com.win11.desktop.network.BingApiService
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.Request
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

class WallpaperManager(private val context: Context) {

    private val settings = SettingsDataStore(context)

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://www.bing.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val bingApi = retrofit.create(BingApiService::class.java)
    private val okHttpClient = OkHttpClient()

    private val wallpaperDir = File(context.filesDir, "wallpapers").also { it.mkdirs() }
    private val cachedFile = File(wallpaperDir, "bing_wallpaper.jpg")

    suspend fun getWallpaperBitmap(): Bitmap? {
        return when (settings.wallpaperType.first()) {
            WallpaperType.BING -> getBingWallpaper()
            WallpaperType.LOCAL -> getLocalWallpaper()
            WallpaperType.SOLID -> null
        }
    }

    private suspend fun getBingWallpaper(): Bitmap? {
        try {
            val today = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
            val lastDate = settings.lastBingDate.first()

            if (lastDate != today || !cachedFile.exists()) {
                val response = bingApi.getBingImage()
                if (response.images.isNotEmpty()) {
                    val imageUrl = "https://www.bing.com${response.images[0].url}"
                    downloadImage(imageUrl, cachedFile)
                    settings.setLastBingDate(today)
                }
            }

            if (cachedFile.exists()) {
                return BitmapFactory.decodeFile(cachedFile.absolutePath)
            }
        } catch (_: Exception) {
        }

        return if (cachedFile.exists()) {
            BitmapFactory.decodeFile(cachedFile.absolutePath)
        } else null
    }

    private suspend fun getLocalWallpaper(): Bitmap? {
        val uri = settings.localUri.first()
        if (uri.isEmpty()) return null
        return try {
            context.contentResolver.openInputStream(android.net.Uri.parse(uri))?.use { input ->
                BitmapFactory.decodeStream(input)
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun downloadImage(url: String, file: File) {
        try {
            val request = Request.Builder().url(url).build()
            val response = okHttpClient.newCall(request).execute()
            if (response.isSuccessful) {
                response.body?.byteStream()?.use { input ->
                    FileOutputStream(file).use { output ->
                        input.copyTo(output)
                    }
                }
            }
        } catch (_: Exception) {
        }
    }

    suspend fun forceUpdateBing() {
        try {
            cachedFile.delete()
            val response = bingApi.getBingImage()
            if (response.images.isNotEmpty()) {
                val imageUrl = "https://www.bing.com${response.images[0].url}"
                downloadImage(imageUrl, cachedFile)
                val today = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
                settings.setLastBingDate(today)
            }
        } catch (_: Exception) {
        }
    }

    fun getSolidColorIndex(): Int {
        return runBlocking { settings.solidColorIndex.first() }
    }
}
