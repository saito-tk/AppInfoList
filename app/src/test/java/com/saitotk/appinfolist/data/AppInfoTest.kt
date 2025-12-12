package com.saitotk.appinfolist.data

import android.graphics.drawable.Drawable
import org.junit.Test
import org.junit.Assert.*
import org.mockito.Mockito.mock
import java.util.Date

class AppInfoTest {

    @Test
    fun `AppInfo creation with all parameters`() {
        // Given
        val mockDrawable = mock(Drawable::class.java)
        val installTime = Date(System.currentTimeMillis() - 86400000) // 1日前
        val updateTime = Date(System.currentTimeMillis())
        
        // When
        val appInfo = AppInfo(
            appName = "Test App",
            packageName = "com.test.app",
            versionName = "1.0.0",
            versionCode = 100L,
            icon = mockDrawable,
            targetSdkVersion = 34,
            minSdkVersion = 24,
            installTime = installTime,
            lastUpdateTime = updateTime,
            dataDir = "/data/data/com.test.app",
            sourceDir = "/system/app/TestApp/TestApp.apk",
            isSystemApp = false,
            permissions = listOf("android.permission.INTERNET", "android.permission.CAMERA"),
            activities = listOf("com.test.app.MainActivity", "com.test.app.SettingsActivity"),
            services = listOf("com.test.app.BackgroundService")
        )
        
        // Then
        assertEquals("Test App", appInfo.appName)
        assertEquals("com.test.app", appInfo.packageName)
        assertEquals("1.0.0", appInfo.versionName)
        assertEquals(100L, appInfo.versionCode)
        assertEquals(mockDrawable, appInfo.icon)
        assertEquals(34, appInfo.targetSdkVersion)
        assertEquals(24, appInfo.minSdkVersion)
        assertEquals(installTime, appInfo.installTime)
        assertEquals(updateTime, appInfo.lastUpdateTime)
        assertEquals("/data/data/com.test.app", appInfo.dataDir)
        assertEquals("/system/app/TestApp/TestApp.apk", appInfo.sourceDir)
        assertEquals(false, appInfo.isSystemApp)
        assertEquals(2, appInfo.permissions.size)
        assertEquals(2, appInfo.activities.size)
        assertEquals(1, appInfo.services.size)
    }

    @Test
    fun `AppInfo creation with minimal parameters`() {
        // Given
        val mockDrawable = mock(Drawable::class.java)
        
        // When
        val appInfo = AppInfo(
            appName = "Minimal App",
            packageName = "com.minimal.app",
            versionName = "1.0",
            versionCode = 1L,
            icon = mockDrawable
        )
        
        // Then
        assertEquals("Minimal App", appInfo.appName)
        assertEquals("com.minimal.app", appInfo.packageName)
        assertEquals("1.0", appInfo.versionName)
        assertEquals(1L, appInfo.versionCode)
        assertEquals(mockDrawable, appInfo.icon)
        assertEquals(0, appInfo.targetSdkVersion) // default value
        assertEquals(0, appInfo.minSdkVersion) // default value
        assertEquals(null, appInfo.installTime) // default value
        assertEquals(null, appInfo.lastUpdateTime) // default value
        assertEquals(null, appInfo.dataDir) // default value
        assertEquals(null, appInfo.sourceDir) // default value
        assertEquals(false, appInfo.isSystemApp) // default value
        assertEquals(emptyList<String>(), appInfo.permissions) // default value
        assertEquals(emptyList<String>(), appInfo.activities) // default value
        assertEquals(emptyList<String>(), appInfo.services) // default value
    }

    @Test
    fun `AppInfo equality test`() {
        // Given
        val mockDrawable1 = mock(Drawable::class.java)
        val mockDrawable2 = mock(Drawable::class.java)
        
        val appInfo1 = AppInfo(
            appName = "Test App",
            packageName = "com.test.app",
            versionName = "1.0.0",
            versionCode = 100L,
            icon = mockDrawable1
        )
        
        val appInfo2 = AppInfo(
            appName = "Test App",
            packageName = "com.test.app", 
            versionName = "1.0.0",
            versionCode = 100L,
            icon = mockDrawable1
        )
        
        val appInfo3 = AppInfo(
            appName = "Different App",
            packageName = "com.test.app",
            versionName = "1.0.0", 
            versionCode = 100L,
            icon = mockDrawable2
        )
        
        // Then
        assertEquals(appInfo1, appInfo2)
        assertNotEquals(appInfo1, appInfo3)
    }

    @Test
    fun `AppInfo copy test`() {
        // Given
        val mockDrawable = mock(Drawable::class.java)
        val originalApp = AppInfo(
            appName = "Original App",
            packageName = "com.original.app",
            versionName = "1.0.0",
            versionCode = 100L,
            icon = mockDrawable,
            isSystemApp = false
        )
        
        // When
        val copiedApp = originalApp.copy(appName = "Copied App", isSystemApp = true)
        
        // Then
        assertEquals("Copied App", copiedApp.appName)
        assertEquals("com.original.app", copiedApp.packageName) // unchanged
        assertEquals(true, copiedApp.isSystemApp)
        assertEquals(originalApp.versionName, copiedApp.versionName) // unchanged
        assertEquals(originalApp.versionCode, copiedApp.versionCode) // unchanged
    }
}