package com.example.gaametiime.presentation.signup

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gaametiime.R
import com.example.gaametiime.presentation.common.AlertCustom
import com.example.gaametiime.presentation.common.LoadingCustom
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColors
import com.example.uikit.UiKitInputField
import com.example.uikit.UiKitTypography
import org.koin.androidx.compose.koinViewModel

@Composable
fun SignUpScreen(
    vm: SignUpVM = koinViewModel(),
    onSignIn: () -> Unit,
    onNext: () -> Unit
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(state.isRegComplete) {
        if (state.isRegComplete) onNext()
    }

    Scaffold(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(horizontal = 52.dp)
        ) {
            item {
                Spacer(Modifier.height(20.dp))
                Image(
                    painter = painterResource(R.drawable.regimg),
                    contentDescription = null,
                    modifier = Modifier.size(321.dp, 247.dp)
                )
                Spacer(Modifier.height(26.dp))
            }
            item {
                Text(
                    text = "Create Account",
                    fontFamily = UiKitTypography.poppinsBold,
                    color = UiKitColors.redMainFA5075,
                    fontSize = 22.sp
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Hi, kindly fill in the form to proceed combat",
                    fontSize = 12.sp,
                    fontFamily = UiKitTypography.poppinsReg
                )
                Spacer(Modifier.height(34.dp))
            }
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    UiKitInputField(
                        textFieldState = state.fullName,
                        textFiledOnValueChange = vm::fullNameUpdate,
                        placeholderText = "Full Name"
                    )
                    UiKitInputField(
                        textFieldState = state.userName,
                        textFiledOnValueChange = vm::usrNameUpdate,
                        placeholderText = "User Name"
                    )
                    UiKitInputField(
                        textFieldState = state.phoneNumber,
                        textFiledOnValueChange = vm::phoneUpdate,
                        placeholderText = "Your Phone"
                    )
                    UiKitInputField(
                        textFieldState = state.mailInput,
                        textFiledOnValueChange = vm::mailUpdate,
                        placeholderText = "Email"
                    )
                    UiKitInputField(
                        textFieldState = state.passInput,
                        textFiledOnValueChange = vm::passUpdate,
                        placeholderText = "Password",
                    )
                    UiKitInputField(
                        textFieldState = state.passConfirm,
                        textFiledOnValueChange = vm::passConfUpd,
                        placeholderText = "Confirm Password"
                    )
                }
            }
            item {
                Spacer(Modifier.height(44.dp))
                UiKitButton(
                    onClick = vm::onSignUp,
                    text = "Create Account"
                )
            }
            item {
                Spacer(Modifier.height(124.dp))
                Text(
                    "Already have an account? ",
                    fontSize = 12.sp,
                    fontFamily = UiKitTypography.poppinsReg
                )
                Text(
                    "Login",
                    fontSize = 12.sp,
                    color = UiKitColors.redMainFA5075,
                    fontFamily = UiKitTypography.poppinsBold,
                    modifier = Modifier.clickable(onClick = { onSignIn() })
                )
            }

        }


        if (state.isLoading) LoadingCustom()
        if (state.errorMsg.isNotBlank()) AlertCustom(
            onDismissReq = vm::errorClr,
            content = state.errorMsg
        )
    }
}