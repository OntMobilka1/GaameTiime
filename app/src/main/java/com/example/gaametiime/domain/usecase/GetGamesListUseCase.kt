package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.GameModel
import com.example.network.domain.repository.GameRepository

class GetGamesListUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(): List<GameModel> {
        return repo.gamesList()
    }
}