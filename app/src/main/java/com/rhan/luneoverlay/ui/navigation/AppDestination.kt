package com.rhan.luneoverlay.ui.navigation

sealed class AppDestination(val route: String) {

    data object Home : AppDestination("home")

    data object Permission : AppDestination("permission")

    data object Settings : AppDestination("settings")

    data object About : AppDestination("about")
}