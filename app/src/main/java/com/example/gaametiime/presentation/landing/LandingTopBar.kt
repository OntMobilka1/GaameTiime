package com.example.gaametiime.presentation.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.gaametiime.R
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun LandingTopBar(
    imgRes: String,
    name: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(R.drawable.hamburger),
            contentDescription = null
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = imgRes.ifBlank { "https://acefwtwddvqxzrpqqpfu.supabase.co/storage/v1/object/sign/sdf/chess.png?token=eyJraWQiOiI4ZDU1ZDM3OC05MzMzLTQzOWUtODQ4YS00NzJiZDQxNGNkOTUiLCJhbGciOiJFUzI1NiJ9.eyJ1cmwiOiJzZGYvY2hlc3MucG5nIiwic2NvcGUiOiJkb3dubG9hZCIsImlhdCI6MTc5ODAwNzIyMiwiZXhwIjoxODI5NTQzMjIyfQ._wdq3byCQJI4Fxt-ZFpdET3joG0v8VQKKs5JZChg6YHOMBtOUyu-WQoXCdtF_Bgzoxj9ytZPLXlty1ExpPF4NA" },
                contentDescription = null,
                modifier = Modifier
                    .clip(shape = CircleShape)
                    .border(width = 2.dp, color = UiKitColors.redMainFA5075, shape = CircleShape)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = name.ifBlank { "Loading..." },
                fontSize = 10.sp,
                fontFamily = UiKitTypography.poppinsReg
            )
        }
    }
}