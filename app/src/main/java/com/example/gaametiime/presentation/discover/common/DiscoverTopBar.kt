package com.example.gaametiime.presentation.discover.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gaametiime.R
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun DiscoverTopBar(
    modifier: Modifier = Modifier,
    backClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(266.dp)
            .background(brush = UiKitColors.redGradient)
            .padding(horizontal = 30.dp)
    ) {
        Spacer(Modifier
            .statusBarsPadding()
            .height(16.dp))
        Icon(
            painter = painterResource(R.drawable.back_icon),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.clickable(onClick = backClick)
        )
        Spacer(Modifier.height(36.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Discover \nCombats",
                fontSize = 22.sp,
                color = Color.White,
                fontFamily = UiKitTypography.poppinsBold
            )
            Text(
                text = "FILTER",
                fontSize = 12.sp,
                color = Color.White,
                fontFamily = UiKitTypography.poppinsBold
            )
        }
        Spacer(Modifier.height(20.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp)
                .clip(CircleShape)
                .background(color = Color.White, shape = CircleShape),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(18.dp))
            Icon(
                painter = painterResource(R.drawable.search_icon),
                contentDescription = null,
                tint = UiKitColors.redMainFA5075
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Search Combat",
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 12.sp,
                color = Color(0xFFC9C9C9)
            )
        }
    }
}