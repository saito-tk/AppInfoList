package com.saitotk.appinfolist.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import com.saitotk.appinfolist.ui.theme.AppInfoListTheme
import com.saitotk.appinfolist.viewmodel.AppListViewModel
import org.junit.Rule
import org.junit.Test

class AppListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun appListScreen_displaysCorrectly() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppListViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppListScreen(
                    onAppClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - 画面が正常に表示されることを確認
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("インストール済みアプリ", substring = true).assertIsDisplayed()
    }

    @Test
    fun appListScreen_searchFieldExists() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppListViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppListScreen(
                    onAppClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - ローディングが完了するまで待機
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 10000) {
            composeTestRule.onAllNodesWithContentDescription("Search apps").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithContentDescription("Search apps").assertExists()
    }

    @Test
    fun appListScreen_systemAppToggleExists() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppListViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppListScreen(
                    onAppClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - ローディングが完了するまで待機
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 10000) {
            composeTestRule.onAllNodesWithContentDescription("Toggle system apps visibility").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithContentDescription("Toggle system apps visibility").assertExists()
    }

    @Test
    fun appListScreen_searchInput() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppListViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppListScreen(
                    onAppClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - ローディングが完了するまで待機
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 10000) {
            composeTestRule.onAllNodesWithContentDescription("Search apps").fetchSemanticsNodes().isNotEmpty()
        }
        
        composeTestRule.onNodeWithContentDescription("Search apps")
            .performTextInput("test")
        
        composeTestRule.onNodeWithContentDescription("Search apps")
            .assertTextContains("test")
    }

    @Test
    fun appListScreen_systemAppToggleClick() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppListViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppListScreen(
                    onAppClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - ローディングが完了するまで待機
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 10000) {
            composeTestRule.onAllNodesWithContentDescription("Toggle system apps visibility").fetchSemanticsNodes().isNotEmpty()
        }
        
        composeTestRule.onNodeWithContentDescription("Toggle system apps visibility")
            .performClick()
        
        // クリックが正常に処理されることを確認（クラッシュしない）
        composeTestRule.waitForIdle()
    }
}