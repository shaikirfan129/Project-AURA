package com.aura.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aura.app.di.AppContainer
import com.aura.app.ui.home.HomeScreen
import com.aura.app.ui.home.SystemInfoScreen

private object AuraRoute {
    const val HOME = "home"
    const val SYSTEM_INFO = "system-info"
}

@Composable
fun AuraNavHost(appContainer: AppContainer) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AuraRoute.HOME
    ) {
        composable(AuraRoute.HOME) {
            HomeScreen(
                appName = appContainer.appName,
                onOpenSystemInfo = { navController.navigate(AuraRoute.SYSTEM_INFO) }
            )
        }

        composable(AuraRoute.SYSTEM_INFO) {
            SystemInfoScreen(onBack = { navController.popBackStack() })
        }
    }
}
