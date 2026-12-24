package com.example.gaametiime.presentation.circlegame

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.uikit.UiKitColors

@Composable
fun CircleGame(
    modifier: Modifier = Modifier,
    onGameEnded: () -> Unit
) {
    val items = remember {
        listOf(
            CircleData(120.dp, 140.dp, -140.dp, 6.dp),
            CircleData(100.dp, -140.dp, 140.dp, 6.dp),
            CircleData(80.dp, 100.dp, -100.dp, 3.dp),
            CircleData(70.dp, -100.dp, 100.dp, 3.dp),
            CircleData(60.dp, 80.dp, -80.dp, 3.dp),
            CircleData(50.dp, -80.dp, 80.dp, 3.dp),
            CircleData(40.dp, 60.dp, -60.dp, 3.dp),
            CircleData(30.dp, -60.dp, 60.dp, 3.dp),
        )
    }
    val selected = remember { mutableStateListOf<Int>() }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {

        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .border(width = 15.dp, color = UiKitColors.redMainFA5075, shape = CircleShape)
        )

        items.forEachIndexed { index, data ->
            val isDone = index in selected
            Box(
                modifier = Modifier
                    .size(data.size)
                    .offset(x = if (isDone) 0.dp else data.x, y = if (isDone) 0.dp else data.y)
                    .clip(CircleShape)
                    .border(
                        width = data.width,
                        color = UiKitColors.redMainFA5075,
                        shape = CircleShape
                    )
                    .clickable { selected.add(index) }
            )
        }

        if (selected.size == items.size) onGameEnded()
    }
}