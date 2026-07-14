package com.rhan.luneoverlay.ui.screen.permission

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.rhan.luneoverlay.ui.navigation.NavigationActions


@Composable
fun PermissionScreen(actions: NavigationActions) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Text("Permission")

    }

}