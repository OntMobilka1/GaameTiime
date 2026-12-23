package com.example.gaametiime.presentation.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.uikit.UiKitColors

@Composable
fun SuccessScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = {})
            .background(UiKitColors.redMainFA5075.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {

    }
}