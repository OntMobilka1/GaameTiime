package com.example.gaametiime.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gaametiime.R
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography

@Composable
fun SuccessScreen(
    title: String,
    descri: String,
    onClickButton: () -> Unit,
    buttonTitle: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = {})
            .background(UiKitColors.redMainFA5075.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(154.dp))
            Image(painterResource(R.drawable.succes_con), contentDescription = null)
            Spacer(Modifier.height(38.dp))
            Text(
                text = title,
                fontSize = 22.sp,
                fontFamily = UiKitTypography.poppinsBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(21.dp))
            Text(
                text = descri,
                fontSize = 14.sp,
                fontFamily = UiKitTypography.poppinsReg,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            UiKitButton(onClick = onClickButton, text = buttonTitle)
        }
    }
}