package com.example.gaametiime.presentation.discover

import com.example.network.domain.model.GameModel
import com.example.network.domain.model.ProfileModel

/**
 * Класс данных для экрана discover
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */


data class DiscoverState(
    val gamesList: List<GameModel> = emptyList(),
    val usersList: List<ProfileModel> = emptyList()
)
