package com.example.gaametiime.presentation.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LoadingCustom() {
    Box(
        Modifier
            .fillMaxSize()
            .clickable(onClick = {}),
        contentAlignment = Alignment.Center
    ) {
        LoadingIndicator()
    }
}