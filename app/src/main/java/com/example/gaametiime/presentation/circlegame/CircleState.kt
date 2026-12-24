package com.example.gaametiime.presentation.circlegame

/**
 * Класс данных для экрана игры кружок
 *
 * Дата: 24.12.2026
 *
 * Участник Даня
 */


data class CircleState(
    val msResult: String = "",
    val seconds: Long = 0L,
    val minutes: Long = 0L,
    val timerState: Boolean = false,
    val isGameEnded: Boolean = false,
    val errorMsg: String = "",
)

enum class PlayerType(val correctColumn: String) {
    CREATOR("creator_ms"),
    GUEST("guest_ms")
}