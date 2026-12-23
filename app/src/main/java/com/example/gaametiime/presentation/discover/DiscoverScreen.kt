package com.example.gaametiime.presentation.discover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gaametiime.presentation.discover.common.DiscoverGameItem
import com.example.gaametiime.presentation.discover.common.DiscoverPlayerCard
import com.example.gaametiime.presentation.discover.common.DiscoverRowItem
import com.example.gaametiime.presentation.discover.common.DiscoverTopBar
import com.example.uikit.bottombar.UiKitBottomBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun DiscoverScreen(
    vm: DiscoverVM = koinViewModel(),
    onGameClick: (Long) -> Unit,
    onStatisticClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
    onScheduleClick: () -> Unit,
    backClick: () -> Unit
) {
    val state by vm.state.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            UiKitBottomBar(
                onStatisticClick = onStatisticClick,
                onDiscoverClick = onDiscoverClick,
                onChatClick = onChatClick,
                onProfileClick = onProfileClick,
                onScheduleClick = onScheduleClick
            )
        }) { inp ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inp)
        ) {
            item {
                DiscoverTopBar(
                    backClick = backClick
                )
            }
            item {
                Spacer(Modifier.height(24.dp))
                DiscoverRowItem("Trending this week")
                Spacer(Modifier.height(20.dp))
            }
            items(state.gamesList.take(4)) { game ->
                val hostData = state.usersList.find { it.id == game.creatorId }
                val guestData = state.usersList.find { it.id == game.guestId }

                Spacer(Modifier.height(10.dp))
                DiscoverGameItem(
                    hostImg = hostData?.userPic ?: "",
                    hostName = hostData?.userName ?: "Loading...",
                    guestImg = guestData?.userPic ?: "",
                    guestName = guestData?.userName ?: "No opponent",
                    gameName = game.name,
                    gameStatus = game.status,
                    gameWinPrice = game.winPrice,
                    onClick = { onGameClick(game.id) }
                )
            }

            item {
                Spacer(Modifier.height(34.dp))
                DiscoverRowItem("Most Popular Players")
                Spacer(Modifier.height(20.dp))
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    items(state.usersList.take(2)) {
                        DiscoverPlayerCard(
                            imgRes = it.userPic,
                            name = it.userName
                        )
                    }
                }
            }

            item {
                Spacer(Modifier.height(34.dp))
                DiscoverRowItem("Latest Combats")
                Spacer(Modifier.height(20.dp))
            }

            items(state.gamesList.take(4)) { game ->
                val hostData = state.usersList.find { it.id == game.creatorId }
                val guestData = state.usersList.find { it.id == game.guestId }

                Spacer(Modifier.height(10.dp))
                DiscoverGameItem(
                    hostImg = hostData?.userPic ?: "",
                    hostName = hostData?.userName ?: "Loading...",
                    guestImg = guestData?.userPic ?: "",
                    guestName = guestData?.userName ?: "No opponent",
                    gameName = game.name,
                    gameStatus = game.status,
                    gameWinPrice = game.winPrice,
                    onClick = { onGameClick(game.id) }
                )
            }
        }
    }
}