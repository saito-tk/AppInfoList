package com.saitotk.appinfolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.saitotk.appinfolist.ui.AppDetailScreen
import com.saitotk.appinfolist.ui.AppListScreen
import com.saitotk.appinfolist.ui.theme.AppInfoListTheme
import com.saitotk.appinfolist.viewmodel.AppListViewModel
import com.saitotk.appinfolist.viewmodel.AppDetailViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppInfoListTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "app_list"
    ) {
        composable("app_list") {
            val viewModel: AppListViewModel = viewModel()
            AppListScreen(
                onAppClick = { packageName ->
                    navController.navigate("app_detail/$packageName")
                },
                viewModel = viewModel
            )
        }
        
        composable("app_detail/{packageName}") { backStackEntry ->
            val packageName = backStackEntry.arguments?.getString("packageName") ?: ""
            val viewModel: AppDetailViewModel = viewModel()
            AppDetailScreen(
                packageName = packageName,
                onBackClick = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}