package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.AuthRepository

/**
 * Класс юзкейс вызова функции сетевого слоя
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class SignUpUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(mail: String, pass: String, profileModel: ProfileModel) {
        return repo.SignUpWithEmail(
            inputEmail = mail,
            inputPass = pass,
            profileModel = profileModel
        )
    }
}