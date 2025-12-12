package com.saitotk.appinfolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.saitotk.appinfolist.ui.AppListScreen
import com.saitotk.appinfolist.ui.theme.AppInfoListTheme
import com.saitotk.appinfolist.viewmodel.AppListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppInfoListTheme {
                val viewModel: AppListViewModel = viewModel()
                AppListScreen(viewModel = viewModel)
            }
        }
    }
}