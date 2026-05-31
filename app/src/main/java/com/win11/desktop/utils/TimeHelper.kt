package com.win11.desktop.utils

import java.text.SimpleDateFormat
import java.util.*

object TimeHelper {
    fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }

    fun getCurrentDate(): String {
        val sdf = SimpleDateFormat("MM月dd日 EEEE", Locale.CHINESE)
        return sdf.format(Date())
    }

    fun getTodayKey(): String {
        val sdf = SimpleDateFormat("yyyyMMdd", Locale.getDefault())
        return sdf.format(Date())
    }
}
