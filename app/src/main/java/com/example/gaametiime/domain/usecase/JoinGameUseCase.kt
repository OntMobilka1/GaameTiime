package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.GameRepository

/**
 * Класс юзкейс вызова функции сетевого слоя
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class JoinGameUseCase(private val repo: GameRepository) {
    suspend operator fun invoke(gameId: Long) {
        return repo.connectGame(gameId)
    }
}