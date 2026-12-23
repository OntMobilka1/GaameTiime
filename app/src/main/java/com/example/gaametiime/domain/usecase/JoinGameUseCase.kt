package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.GameRepository

class JoinGameUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long) {
        return repo.connectGame(gameId)
    }
}