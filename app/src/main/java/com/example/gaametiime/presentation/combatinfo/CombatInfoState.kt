package com.example.gaametiime.presentation.combatinfo

import com.example.network.domain.model.GameModel

data class CombatInfoState(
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