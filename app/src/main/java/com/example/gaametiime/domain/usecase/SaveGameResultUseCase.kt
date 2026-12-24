package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.GameRepository

/**
 * Юзкейс для вызова функции сетевого слоя
 *
 * Дата: 24.12.2026
 *
 * Участник Даня
 */

class SaveGameResultUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long, winnerId: String) {
        return repo.saveResult(
            gameId = gameId,
            winnerId = winnerId
        )
    }
}