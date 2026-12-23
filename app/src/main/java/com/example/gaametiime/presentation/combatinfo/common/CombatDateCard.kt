package com.example.gaametiime.presentation.combatinfo.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun CombatDateCard(
    dateFrom: String,
    dateTo: String
) {
    Column(
        modifier = Modifier
            .width(252.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(UiKitColors.redGradient, shape = RoundedCornerShape(10.dp))
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painter = painterResource(R.drawable.time_icon), contentDescription = null)
            Text(
                text = "TIME INTERVAL",
                fontFamily = UiKitTypography.poppinsBold,
                fontSize = 10.sp,
                color = Color.White
            )
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = "FROM",
            fontFamily = UiKitTypography.poppinsBold,
            fontSize = 6.sp,
            color = Color.White
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = dateFrom,
            fontFamily = UiKitTypography.poppinsReg,
            fontSize = 10.sp,
            color = Color.White
        )
        Spacer(Modifier.height(24.dp))
        Text(
            text = "TO",
            fontFamily = UiKitTypography.poppinsBold,
            fontSize = 6.sp,
            color = Color.White
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = dateTo,
            fontFamily = UiKitTypography.poppinsReg,
            fontSize = 10.sp,
            color = Color.White
        )
    }
}