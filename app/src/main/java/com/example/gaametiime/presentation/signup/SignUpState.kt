package com.example.gaametiime.presentation.signup

data class SignUpState(
    val fullName: String = "",
    val userName: String = "",
    val phoneNumber: String = "",
    val mailInput: String = "",
    val passInput: String = "",
    val passConfirm: String = "",
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val isRegComplete: Boolean = false
)
