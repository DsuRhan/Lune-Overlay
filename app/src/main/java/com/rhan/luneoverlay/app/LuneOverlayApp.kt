package com.rhan.luneoverlay.app

import androidx.compose.runtime.Composable
import com.rhan.luneoverlay.ui.navigation.AppNavigation
import com.rhan.luneoverlay.ui.theme.LuneOverlayTheme

@Composable
fun LuneOverlayApp() {

    LuneOverlayTheme {

        AppNavigation()

    }

}