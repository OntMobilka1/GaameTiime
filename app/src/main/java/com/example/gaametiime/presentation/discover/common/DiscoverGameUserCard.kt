package com.example.gaametiime.presentation.discover.common

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
fun DiscoverGameUserCard(
    imgRes: String,
    name: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(
            model = imgRes.ifBlank { "https://acefwtwddvqxzrpqqpfu.supabase.co/storage/v1/object/sign/sdf/chess.png?token=eyJraWQiOiI4ZDU1ZDM3OC05MzMzLTQzOWUtODQ4YS00NzJiZDQxNGNkOTUiLCJhbGciOiJFUzI1NiJ9.eyJ1cmwiOiJzZGYvY2hlc3MucG5nIiwic2NvcGUiOiJkb3dubG9hZCIsImlhdCI6MTc5ODAwNzIyMiwiZXhwIjoxODI5NTQzMjIyfQ._wdq3byCQJI4Fxt-ZFpdET3joG0v8VQKKs5JZChg6YHOMBtOUyu-WQoXCdtF_Bgzoxj9ytZPLXlty1ExpPF4NA" },
            contentDescription = null,
            modifier = Modifier
                .clip(shape = CircleShape)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = name.ifBlank { "Loading..." },
            fontSize = 10.sp,
            fontFamily = UiKitTypography.poppinsReg
        )
    }
}