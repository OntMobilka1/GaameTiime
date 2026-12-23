package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.AuthRepository

class SignInUseCase(private val repo: AuthRepository) {
    suspend operator fun invoke(mail: String, pass: String) {
        return repo.SignInWithEmail(
            inputEmail = mail,
            inputPass = pass
        )
    }
}