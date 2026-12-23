package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.GameModel
import com.example.network.domain.repository.GameRepository

class GetGameByIdUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long): GameModel {
        return repo.gameInfo(gameId)
    }
}