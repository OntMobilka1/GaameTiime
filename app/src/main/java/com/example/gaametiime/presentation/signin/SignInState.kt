package com.example.gaametiime.presentation.signin

data class SignInState(
    val mailInput: String = "",
    val passInput: String = "",
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val isAuthComplete: Boolean = false
)