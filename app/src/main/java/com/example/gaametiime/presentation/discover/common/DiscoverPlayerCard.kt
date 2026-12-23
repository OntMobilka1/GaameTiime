package com.example.gaametiime.presentation.discover.common

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun DiscoverPlayerCard(
    imgRes: String,
    name: String
) {
    Row(
        modifier = Modifier
            .width(154.dp)
            .clip(RoundedCornerShape(10.dp))
            .border(
                width = 2.dp,
                shape = RoundedCornerShape(10.dp),
                color = UiKitColors.redMainFA5075
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = imgRes,
            contentDescription = null,
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
        )
        Spacer(Modifier.width(7.dp))
        Column() {
            Text(
                text = name,
                fontSize = 6.sp,
                fontFamily = UiKitTypography.poppinsBold,
            )
            Text(
                "Gold Player\nStatus: Online\nCategory’s: Action, Soccer...",
                fontSize = 6.sp,
                fontFamily = UiKitTypography.poppinsReg,
                lineHeight = 7.sp
            )
        }
    }
}