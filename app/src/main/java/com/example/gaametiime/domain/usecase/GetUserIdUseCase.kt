package com.example.gaametiime.domain.usecase

import com.example.network.domain.repository.ProfileRepository

class GetUserIdUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke() {
        return repo.getSessionId()
    }
}