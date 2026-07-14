package com.rhan.luneoverlay.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val actions = NavigationActions(

        openSettings = {
            navController.navigate(AppDestination.Settings.route)
        },

        openPermission = {
            navController.navigate(AppDestination.Permission.route)
        },

        openAbout = {
            navController.navigate(AppDestination.About.route)
        },

        back = {
            navController.popBackStack()
        }

    )

}