package com.example.gaametiime.presentation.onboard

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable

@Composable
fun OnBoardScreen() {

    val pagerState = rememberPagerState() { 0 }

    HorizontalPager(
        state = pagerState
    ) {

    }
}