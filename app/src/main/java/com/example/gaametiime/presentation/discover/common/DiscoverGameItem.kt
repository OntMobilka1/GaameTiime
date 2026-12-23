package com.example.gaametiime.presentation.discover.common

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun DiscoverGameItem(
    hostImg: String,
    hostName: String,
    guestImg: String,
    guestName: String,
    gameName: String,
    gameStatus: String,
    gameWinPrice: String,
    onClick: () -> Unit
    ) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 30.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(
                width = 2.dp,
                color = UiKitColors.redMainFA5075,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DiscoverGameUserCard(
            imgRes = hostImg,
            name = hostName
        )
        Text(
            text = "VS",
            fontFamily = UiKitTypography.poppinsBold,
            fontSize = 20.sp,
            color = UiKitColors.redMainFA5075
        )
        DiscoverGameUserCard(
            imgRes = guestImg,
            name = guestName
        )
        StatusItem(
            title = "Game  Name:",
            descr = gameName
        )
        StatusItem(
            title = "Status:",
            descr = gameStatus
        )
        StatusItem(
            title = "Winning Price:",
            descr = gameWinPrice
        )
    }
}

@Composable
private fun StatusItem(
    title: String,
    descr: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = title,
            fontSize = 6.sp,
            fontFamily = UiKitTypography.poppinsReg
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = descr,
            fontSize = 6.sp,
            fontFamily = UiKitTypography.poppinsBold,
            color = UiKitColors.redMainFA5075
        )
    }
}