package com.example.blutty.shared

import com.example.blutty.BuildConfig

data class AppBuildInfo(val versionName: String, val versionCode: Int)

fun GetAppVersion(): AppBuildInfo {
    return AppBuildInfo(BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE)
}