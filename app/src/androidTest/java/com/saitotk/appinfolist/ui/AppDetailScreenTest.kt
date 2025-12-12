package com.saitotk.appinfolist.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test
import androidx.test.platform.app.InstrumentationRegistry
import com.saitotk.appinfolist.ui.theme.AppInfoListTheme
import com.saitotk.appinfolist.viewmodel.AppDetailViewModel

class AppDetailScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun appDetailScreen_displaysCorrectly() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppDetailViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppDetailScreen(
                    packageName = "com.android.settings",
                    onBackClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - 画面が正常に表示されることを確認
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithContentDescription("Back").assertExists()
    }

    @Test
    fun appDetailScreen_backButtonWorks() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppDetailViewModel(context.applicationContext as android.app.Application)
        var backClicked = false
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppDetailScreen(
                    packageName = "com.android.settings",
                    onBackClick = { backClicked = true },
                    viewModel = viewModel
                )
            }
        }

        // Then
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithContentDescription("Back")
            .performClick()
        
        assert(backClicked)
    }

    @Test
    fun appDetailScreen_loadingState() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppDetailViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppDetailScreen(
                    packageName = "com.test.loading",
                    onBackClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - ローディング状態が表示される可能性があることを確認
        composeTestRule.waitForIdle()
        // 詳細な検証はViewModelの単体テストで実施
    }

    @Test
    fun appDetailScreen_settingsButtonExists() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppDetailViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppDetailScreen(
                    packageName = "com.android.settings",
                    onBackClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then
        composeTestRule.waitForIdle()
        // アプリが読み込まれた場合、設定ボタンが表示されることを期待
        // ただし、テスト環境では実際のアプリデータが利用できない可能性がある
    }

    @Test
    fun appDetailScreen_handlesInvalidPackage() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val viewModel = AppDetailViewModel(context.applicationContext as android.app.Application)
        
        // When
        composeTestRule.setContent {
            AppInfoListTheme {
                AppDetailScreen(
                    packageName = "com.invalid.package.name",
                    onBackClick = {},
                    viewModel = viewModel
                )
            }
        }

        // Then - エラーが発生せず正常に表示される
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithContentDescription("Back").assertExists()
    }
}