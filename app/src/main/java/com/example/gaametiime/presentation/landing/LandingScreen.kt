package com.example.gaametiime.presentation.landing

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gaametiime.R
import com.example.uikit.UiKitCard
import com.example.uikit.bottombar.UiKitBottomBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun LandingScreen(
    vm: LandingVM = koinViewModel(),
    onStatisticClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
    onScheduleClick: () -> Unit,
) {
    val state by vm.state.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            LandingTopBar(
                imgRes = state.imgRes,
                name = state.name
            )
        },
        bottomBar = {
            UiKitBottomBar(
                onStatisticClick = onStatisticClick,
                onDiscoverClick = onDiscoverClick,
                onChatClick = onChatClick,
                onProfileClick = onProfileClick,
                onScheduleClick = onScheduleClick
            )
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(horizontal = 30.dp)
        ) {
            item {
                Spacer(Modifier.height(12.dp))
                UiKitCard(
                    title = "Schedule",
                    description = "Easily schedule event/games then find like minded players for battle. You up for it?",
                    imgRes = R.drawable.lan0,
                    onClick = onScheduleClick
                )
                Spacer(Modifier.height(12.dp))
                UiKitCard(
                    title = "Statistics",
                    description = "All data from previous and upcoming games can be found here ",
                    imgRes = R.drawable.lan1,
                    onClick = onStatisticClick
                )
                Spacer(Modifier.height(12.dp))
                UiKitCard(
                    title = "Discover  Combats",
                    description = "Find out what’s new and compete among players with new challenges and earn cash with game points ",
                    imgRes = R.drawable.lan2,
                    onClick = onDiscoverClick
                )
                Spacer(Modifier.height(12.dp))
                UiKitCard(
                    title = "Message Players",
                    description = "Found the profile of a player that interests you? Start a conversation",
                    imgRes = R.drawable.lan3,
                    onClick = onChatClick
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}