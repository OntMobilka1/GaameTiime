package com.example.gaametiime.presentation.combatinfo

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.gaametiime.R
import com.example.gaametiime.presentation.combatinfo.common.CombatDateCard
import com.example.gaametiime.presentation.common.SuccessScreen
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitCheckBox
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitTypography
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun CombatInfoScreen(
    vm: CombatInfoVM = koinViewModel(),
    backClick: () -> Unit,
    onDiscoverClick: () -> Unit
) {
    val state by vm.state.collectAsState()

    Scaffold(modifier = Modifier.fillMaxSize()) { inp ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inp)
                .padding(horizontal = 40.dp)
        ) {
            item {
                Spacer(
                    modifier = Modifier
                        .statusBarsPadding()
                        .height(16.dp)
                )
                Image(
                    painterResource(R.drawable.back_icon),
                    contentDescription = null,
                    modifier = Modifier.clickable(onClick = backClick)
                )
                Spacer(Modifier.height(36.dp))
            }
            item {
                Text(
                    text = "Combat\n" +
                            "Information",
                    fontSize = 22.sp,
                    color = UiKitColors.redMainFA5075,
                    fontFamily = UiKitTypography.poppinsBold
                )
                Spacer(Modifier.height(16.dp))
            }

            // Main card
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .border(
                            2.dp,
                            UiKitColors.redMainFA5075,
                            RoundedCornerShape(10.dp)
                        )
                        .padding(horizontal = 16.dp, vertical = 20.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column() {
                            Text(
                                text = state.gameName,
                                fontSize = 12.sp,
                                fontFamily = UiKitTypography.poppinsBold
                            )
//                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Status: ${state.gameStatus}",
                                fontSize = 6.sp,
                                fontFamily = UiKitTypography.poppinsReg
                            )
                        }

                        Text(
                            text = "$${state.gameWinPrice}",
                            fontSize = 12.sp,
                            fontFamily = UiKitTypography.poppinsBold,
                            color = UiKitColors.redMainFA5075
                        )
                    }
                    Spacer(Modifier.height(32.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        ProfileColumn(
                            imgRes = state.hostImg,
                            name = state.hostName
                        )
                        Text(
                            text = "VS",
                            fontFamily = UiKitTypography.poppinsBold,
                            fontSize = 17.sp,
                            color = UiKitColors.redMainFA5075
                        )
                        ProfileColumn(
                            imgRes = state.guestImg,
                            name = state.guestName
                        )
                    }
                }
            }

            // description
            item {
                Spacer(Modifier.height(27.dp))
                Text(
                    text = "DESCRIPTION",
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 6.sp,
                    color = UiKitColors.redMainFA5075
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = state.gameDescription,
                    fontSize = 10.sp,
                    fontFamily = UiKitTypography.poppinsReg
                )
            }

            // Category
            item {
                Spacer(Modifier.height(27.dp))
                Text(
                    text = "CATEGORY",
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 6.sp,
                    color = UiKitColors.redMainFA5075
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = state.gameCategory,
                    fontSize = 10.sp,
                    fontFamily = UiKitTypography.poppinsReg
                )
            }

            // date section
            item {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CombatDateCard(
                        dateFrom = state.dateFrom,
                        dateTo = state.dateTo
                    )
                }
            }


            // reminders section
            item {
                Spacer(Modifier.height(27.dp))
                Text(
                    text = "REMINDERS",
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 6.sp,
                    color = UiKitColors.redMainFA5075
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    UiKitCheckBox(
                        checkedState = state.checkedState,
                        onCheckedChange = { vm.checkedStateUpd() }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Notification",
                        fontSize = 10.sp,
                        fontFamily = UiKitTypography.poppinsReg
                    )
                }
            }

            item {
                Spacer(Modifier.height(45.dp))
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    UiKitButton(
                        onClick = vm::onJoin,
                        text = "Join Combat!"
                    )
                }
            }

        }

        if (state.isJoined) SuccessScreen(
            title = "Successfully \n" +
                    "Join Combat",
            descri = "Wanna know more \ninformation bout’ this \ncompetition?",
            onClickButton = onDiscoverClick,
            buttonTitle = "Discover combats"
        )


    }
}

@Composable
private fun ProfileColumn(
    imgRes: String,
    name: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(
            model = imgRes.ifBlank { "https://acefwtwddvqxzrpqqpfu.supabase.co/storage/v1/object/sign/sdf/chess.png?token=eyJraWQiOiI4ZDU1ZDM3OC05MzMzLTQzOWUtODQ4YS00NzJiZDQxNGNkOTUiLCJhbGciOiJFUzI1NiJ9.eyJ1cmwiOiJzZGYvY2hlc3MucG5nIiwic2NvcGUiOiJkb3dubG9hZCIsImlhdCI6MTc5ODAwNzIyMiwiZXhwIjoxODI5NTQzMjIyfQ._wdq3byCQJI4Fxt-ZFpdET3joG0v8VQKKs5JZChg6YHOMBtOUyu-WQoXCdtF_Bgzoxj9ytZPLXlty1ExpPF4NA" },
            contentDescription = null,
            modifier = Modifier
                .clip(shape = CircleShape)
                .size(42.dp)
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = name.ifBlank { "Loading..." },
            fontSize = 8.sp,
            fontFamily = UiKitTypography.poppinsBold
        )
    }
}