package com.example.gaametiime.presentation.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gaametiime.R
import com.example.uikit.UiKitColors
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(
    vm: SplashVM = koinViewModel(),
    onNext: () -> Unit,
    onOnBoard: () -> Unit
) {
    val state by vm.state.collectAsState()
    LaunchedEffect(state) {
        delay(3000.milliseconds)
        when (state) {
            true -> onNext()
            false -> onOnBoard()
            null -> TODO()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = UiKitColors.redGradient),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(230.dp))
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = null
        )
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.graphics),
            contentDescription = null,
        )
    }
}