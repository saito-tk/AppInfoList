package com.saitotk.appinfolist.data

import android.graphics.drawable.Drawable
import java.util.Date

data class AppInfo(
    val appName: String,
    val packageName: String,
    val versionName: String,
    val versionCode: Long,
    val icon: Drawable,
    val targetSdkVersion: Int = 0,
    val minSdkVersion: Int = 0,
    val installTime: Date? = null,
    val lastUpdateTime: Date? = null,
    val dataDir: String? = null,
    val sourceDir: String? = null,
    val isSystemApp: Boolean = false,
    val permissions: List<String> = emptyList(),
    val activities: List<String> = emptyList(),
    val services: List<String> = emptyList()
)