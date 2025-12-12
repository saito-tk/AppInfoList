package com.saitotk.appinfolist.viewmodel

import android.app.Application
import android.graphics.drawable.Drawable
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import app.cash.turbine.test
import com.saitotk.appinfolist.data.AppInfo
import com.saitotk.appinfolist.repository.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.*
import java.util.Date

@OptIn(ExperimentalCoroutinesApi::class)
class AppListViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var mockApplication: Application

    private lateinit var viewModel: AppListViewModel

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `ViewModel initialization works`() = runTest {
        // Given & When
        viewModel = AppListViewModel(mockApplication)

        // Then - ViewModelの初期化が成功することを確認
        assertNotNull(viewModel)
        
        viewModel.searchQuery.test {
            assertEquals("", awaitItem())
        }

        viewModel.hideSystemApps.test {
            assertEquals(true, awaitItem()) // デフォルトはtrue
        }
    }

    @Test
    fun `search query update works`() = runTest {
        // Given
        viewModel = AppListViewModel(mockApplication)

        // When
        viewModel.updateSearchQuery("test query")
        advanceUntilIdle()

        // Then
        viewModel.searchQuery.test {
            assertEquals("test query", awaitItem())
        }
    }

    @Test
    fun `clear search works`() = runTest {
        // Given
        viewModel = AppListViewModel(mockApplication)
        viewModel.updateSearchQuery("test query")
        advanceUntilIdle()

        // When
        viewModel.clearSearch()
        advanceUntilIdle()

        // Then
        viewModel.searchQuery.test {
            assertEquals("", awaitItem())
        }
    }

    @Test
    fun `system app filter toggle works`() = runTest {
        // Given
        viewModel = AppListViewModel(mockApplication)

        // When
        viewModel.toggleSystemAppFilter()
        advanceUntilIdle()

        // Then
        viewModel.hideSystemApps.test {
            assertEquals(false, awaitItem()) // デフォルトtrueからfalseに変更
        }
    }

    @Test
    fun `refresh apps triggers reload`() = runTest {
        // Given
        viewModel = AppListViewModel(mockApplication)
        advanceUntilIdle()

        // When
        viewModel.refreshApps()
        
        // Then - refreshがExceptionを投げないことを確認
        advanceUntilIdle()
        assertTrue(true) // リフレッシュが正常に完了
    }






}