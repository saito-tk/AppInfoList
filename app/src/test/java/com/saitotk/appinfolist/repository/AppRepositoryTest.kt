package com.saitotk.appinfolist.repository

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.*

class AppRepositoryTest {

    @Mock
    private lateinit var mockContext: Context

    @Mock
    private lateinit var mockPackageManager: PackageManager

    @Mock
    private lateinit var mockDrawable: Drawable

    private lateinit var appRepository: AppRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        whenever(mockContext.packageManager).thenReturn(mockPackageManager)
        appRepository = AppRepository(mockContext)
    }

    @Test
    fun `repository initialization works`() {
        // Given & When
        val repository = AppRepository(mockContext)

        // Then
        assertNotNull(repository)
    }

    @Test
    fun `getInstalledApps handles empty list gracefully`() {
        // Given
        whenever(mockPackageManager.getInstalledApplications(PackageManager.GET_META_DATA))
            .thenReturn(emptyList())

        // When
        val result = appRepository.getInstalledApps()

        // Then
        assertEquals(0, result.size)
    }

    @Test
    fun `getInstalledApps handles PackageManager exception`() {
        // Given
        whenever(mockPackageManager.getInstalledApplications(PackageManager.GET_META_DATA))
            .thenThrow(RuntimeException("Test exception"))

        // When & Then - 例外が再度投げられることを確認
        try {
            appRepository.getInstalledApps()
            fail("Expected exception to be thrown")
        } catch (e: RuntimeException) {
            assertEquals("Test exception", e.message)
        }
    }

    @Test
    fun `getAppDetails returns null when app not found`() {
        // Given
        val packageName = "com.nonexistent.app"
        whenever(mockPackageManager.getApplicationInfo(eq(packageName), any<Int>()))
            .thenThrow(PackageManager.NameNotFoundException())

        // When
        val result = appRepository.getAppDetails(packageName)

        // Then
        assertNull(result)
    }

    @Test
    fun `getAppDetails handles general exception`() {
        // Given
        val packageName = "com.error.app"
        whenever(mockPackageManager.getApplicationInfo(eq(packageName), any<Int>()))
            .thenThrow(RuntimeException("Test exception"))

        // When & Then - 例外が再度投げられることを確認
        try {
            appRepository.getAppDetails(packageName)
            fail("Expected exception to be thrown")
        } catch (e: RuntimeException) {
            assertEquals("Test exception", e.message)
        }
    }
}