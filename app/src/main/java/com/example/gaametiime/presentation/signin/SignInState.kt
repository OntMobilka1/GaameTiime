package com.example.gaametiime.presentation.signin

/**
 * Класс данных дл экрана авторизации
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

data class SignInState(
    val mailInput: String = "",
    val passInput: String = "",
    val isLoading: Boolean = false,
    val errorMsg: String = "",
    val isAuthComplete: Boolean = false
)