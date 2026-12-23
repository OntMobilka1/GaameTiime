package com.example.gaametiime.presentation.onboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitPagination
import com.example.uikit.UiKitTypography

@Composable
fun OnBoardContent(onBoardModel: OnBoardModel) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Spacer(Modifier.height(100.dp))
            Image(
                painter = painterResource(onBoardModel.imgRes),
                contentDescription = null
            )
            Spacer(Modifier.height(35.dp))
            Text(
                text = onBoardModel.title,
                fontSize = 24.sp,
                color = UiKitColors.redMainFA5075,
                fontFamily = UiKitTypography.poppinsBold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(36.dp))
            Text(
                text = onBoardModel.description,
                fontSize = 14.sp,
                fontFamily = UiKitTypography.poppinsReg,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.weight(1f))
            UiKitPagination()
        }
    }
}