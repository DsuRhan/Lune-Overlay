package com.rhan.luneoverlay.ui.navigation

data class NavigationActions(

    val openSettings: () -> Unit,

    val openPermission: () -> Unit,

    val openAbout: () -> Unit,

    val back: () -> Unit

)