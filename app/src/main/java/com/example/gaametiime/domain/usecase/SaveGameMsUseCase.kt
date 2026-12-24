package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.GameRepository

/**
 * Юзкейс для вызова функции сетевого слоя
 *
 * Дата: 24.12.2026
 *
 * Участник Даня
 */


class SaveGameMsUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long, column: String, msResult: String) {
        return repo.saveMs(
            gameId = gameId,
            column = column,
            msResult = msResult
        )
    }
}