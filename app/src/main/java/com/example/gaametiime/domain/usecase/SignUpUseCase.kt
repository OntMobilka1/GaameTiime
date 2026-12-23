package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.AuthRepository

class SignUpUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(mail: String, pass: String, profileModel: ProfileModel) {
        return repo.SignUpWithEmail(
            inputEmail = mail,
            inputPass = pass,
            profileModel = profileModel
        )
    }
}