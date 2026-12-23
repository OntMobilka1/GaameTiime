package com.example.gaametiime.presentation.discover

import com.example.network.domain.model.GameModel
import com.example.network.domain.model.ProfileModel

data class DiscoverState(
    val gamesList: List<GameModel> = emptyList(),
    val usersList: List<ProfileModel> = emptyList()
)
