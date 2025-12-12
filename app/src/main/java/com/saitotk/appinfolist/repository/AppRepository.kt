package com.saitotk.appinfolist.repository

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import com.saitotk.appinfolist.data.AppInfo

class AppRepository(private val context: Context) {
    
    fun getInstalledApps(): List<AppInfo> {
        val packageManager = context.packageManager
        val installedApps = packageManager.getInstalledApplications(PackageManager.GET_META_DATA)
        
        return installedApps.map { appInfo ->
            val packageInfo = try {
                packageManager.getPackageInfo(appInfo.packageName, 0)
            } catch (e: PackageManager.NameNotFoundException) {
                null
            }
            
            AppInfo(
                appName = appInfo.loadLabel(packageManager).toString(),
                packageName = appInfo.packageName,
                versionName = packageInfo?.versionName ?: "Unknown",
                versionCode = packageInfo?.longVersionCode ?: 0L,
                icon = appInfo.loadIcon(packageManager)
            )
        }.sortedBy { it.appName }
    }
}