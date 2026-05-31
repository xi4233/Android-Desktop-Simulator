package com.win11.desktop.data

import com.google.gson.annotations.SerializedName

data class BingImageResponse(
    val images: List<BingImage> = emptyList()
)

data class BingImage(
    val url: String = "",
    val copyright: String = "",
    val laststartdate: String = ""
)
