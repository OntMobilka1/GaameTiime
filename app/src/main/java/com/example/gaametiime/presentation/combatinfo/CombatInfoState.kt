package com.example.gaametiime.presentation.combatinfo

import com.example.network.domain.model.GameModel

/**
 * Класс данных для экрана комбат инфо
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */


data class CombatInfoState(
    val gameId: Long = 0L,
    val gameName: String = "",
    val gameStatus: String = "",
    val gameWinPrice: String = "",
    val hostName: String = "",
    val hostImg: String = "",
    val guestName: String = "",
    val guestImg: String = "",
    val gameCategory: String = "",
    val gameDescription: String = "",
    val dateFrom: String = "",
    val dateTo: String = "",
    val checkedState: Boolean = false,
    val isJoined: Boolean = false,
    val isLoading: Boolean = false
)