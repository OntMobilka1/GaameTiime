package com.example.gaametiime.presentation.circlegame

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gaametiime.presentation.common.AlertCustom
import com.example.gaametiime.presentation.common.SuccessScreen
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTimer
import com.example.uikit.UiKitTypography
import org.koin.androidx.compose.koinViewModel

@Composable
fun CircleScreen(
    vm: CircleVM = koinViewModel(),
    onDiscoverClick: () -> Unit
) {
    val state by vm.state.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize()) { inp ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inp)
                .safeDrawingPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Game  Circle",
                fontFamily = UiKitTypography.poppinsBold,
                fontSize = 22.sp,
                color = UiKitColors.redMainFA5075
            )
            Spacer(Modifier.height(30.dp))
            UiKitTimer(
                minutes = state.minutes.toString(),
                secundes = state.seconds.toString()
            )
            Spacer(Modifier.height(130.dp))
            CircleGame(
                onGameEnded = vm::stopTimer
            )
            Spacer(Modifier.height(190.dp))
            UiKitButton(
                onClick = vm::stopTimer,
                text = "Surrender"
            )
        }

        if (state.isGameEnded) SuccessScreen(
            title = "You Winner",
            descri = "",
            onClickButton = onDiscoverClick,
            buttonTitle = "Discover combats"
        )
        if (state.errorMsg.isNotBlank()) AlertCustom(
            onDismissReq = vm::errorClr,
            content = state.errorMsg
        )
    }
}