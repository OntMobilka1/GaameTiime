package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.ProfileRepository

/**
 * Класс юзкейс вызова функции сетевого слоя
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class GetUsersListUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(): List<ProfileModel> {
        return repo.getAllProfiles()
    }
}