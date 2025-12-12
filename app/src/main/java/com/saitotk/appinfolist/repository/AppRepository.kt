package com.saitotk.appinfolist.repository

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import com.saitotk.appinfolist.data.AppInfo
import java.util.Date

class AppRepository(private val context: Context) {
    
    fun getInstalledApps(): List<AppInfo> {
        val packageManager = context.packageManager
        val installedApps = packageManager.getInstalledApplications(PackageManager.GET_META_DATA)
        
        return installedApps.map { appInfo ->
            createAppInfo(appInfo, packageManager)
        }.sortedBy { it.appName }
    }
    
    fun getAppDetails(packageName: String): AppInfo? {
        val packageManager = context.packageManager
        return try {
            val appInfo = packageManager.getApplicationInfo(packageName, PackageManager.GET_META_DATA)
            createDetailedAppInfo(appInfo, packageManager)
        } catch (e: PackageManager.NameNotFoundException) {
            null
        }
    }
    
    private fun createAppInfo(appInfo: ApplicationInfo, packageManager: PackageManager): AppInfo {
        val packageInfo = try {
            packageManager.getPackageInfo(appInfo.packageName, 0)
        } catch (e: PackageManager.NameNotFoundException) {
            null
        }
        
        return AppInfo(
            appName = appInfo.loadLabel(packageManager).toString(),
            packageName = appInfo.packageName,
            versionName = packageInfo?.versionName ?: "Unknown",
            versionCode = packageInfo?.longVersionCode ?: 0L,
            icon = appInfo.loadIcon(packageManager),
            targetSdkVersion = appInfo.targetSdkVersion,
            minSdkVersion = appInfo.minSdkVersion,
            installTime = packageInfo?.firstInstallTime?.let { Date(it) },
            lastUpdateTime = packageInfo?.lastUpdateTime?.let { Date(it) },
            isSystemApp = (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) != 0
        )
    }
    
    private fun createDetailedAppInfo(appInfo: ApplicationInfo, packageManager: PackageManager): AppInfo {
        val packageInfo = try {
            packageManager.getPackageInfo(appInfo.packageName, PackageManager.GET_PERMISSIONS or PackageManager.GET_ACTIVITIES or PackageManager.GET_SERVICES)
        } catch (e: PackageManager.NameNotFoundException) {
            null
        }
        
        val permissions = try {
            packageInfo?.requestedPermissions?.toList() ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
        
        val activities = try {
            packageInfo?.activities?.map { it.name } ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
        
        val services = try {
            packageInfo?.services?.map { it.name } ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
        
        return AppInfo(
            appName = appInfo.loadLabel(packageManager).toString(),
            packageName = appInfo.packageName,
            versionName = packageInfo?.versionName ?: "Unknown",
            versionCode = packageInfo?.longVersionCode ?: 0L,
            icon = appInfo.loadIcon(packageManager),
            targetSdkVersion = appInfo.targetSdkVersion,
            minSdkVersion = appInfo.minSdkVersion,
            installTime = packageInfo?.firstInstallTime?.let { Date(it) },
            lastUpdateTime = packageInfo?.lastUpdateTime?.let { Date(it) },
            dataDir = appInfo.dataDir,
            sourceDir = appInfo.sourceDir,
            isSystemApp = (appInfo.flags and ApplicationInfo.FLAG_SYSTEM) != 0,
            permissions = permissions,
            activities = activities,
            services = services
        )
    }
}