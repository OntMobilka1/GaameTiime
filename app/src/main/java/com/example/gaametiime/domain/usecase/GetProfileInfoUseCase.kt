package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.ProfileRepository

class GetProfileInfoUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(): ProfileModel {
        return repo.getProfileInfo()
    }
}