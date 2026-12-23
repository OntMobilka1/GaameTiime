package com.example.gaametiime.presentation.discover.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gaametiime.R
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun DiscoverRowItem(
    title: String
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontFamily = UiKitTypography.poppinsBold,
            fontSize = 12.sp,
            color = UiKitColors.redMainFA5075
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "View All",
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 8.sp,
            )
            Spacer(Modifier.width(8.dp))
            Icon(
                painter = painterResource(R.drawable.access_icon),
                contentDescription = null,
                tint = UiKitColors.redMainFA5075
            )
        }
    }
}