package com.example.gaametiime.presentation.discover

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gaametiime.presentation.discover.common.DiscoverGameItem
import com.example.gaametiime.presentation.discover.common.DiscoverRowItem
import com.example.gaametiime.presentation.discover.common.DiscoverTopBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun DiscoverScreen(
    vm: DiscoverVM = koinViewModel(),

    ) {
    val state by vm.state.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize()) { inp ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inp)
        ) {
            item { DiscoverTopBar() }
            item {
                Spacer(Modifier.height(24.dp))
                DiscoverRowItem("Trending this week")
                Spacer(Modifier.height(20.dp))
            }
            items(state.gamesList) { game ->
                val hostData = state.usersList.find { it.id == game.creatorId }
                val guestData = state.usersList.find { it.id == game.guestId }

                DiscoverGameItem(
                    hostImg = hostData?.userPic ?: "",
                    hostName = hostData?.userName ?: "Loading...",
                    guestImg = guestData?.userPic ?: "",
                    guestName = guestData?.userName ?: "No opponent",
                    gameName = game.name,
                    gameStatus = game.status,
                    gameWinPrice = game.winPrice
                )
            }
        }
    }
}