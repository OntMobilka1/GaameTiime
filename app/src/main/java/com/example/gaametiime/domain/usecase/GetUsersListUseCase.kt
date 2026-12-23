package com.example.gaametiime.domain.usecase

import com.example.network.domain.model.ProfileModel
import com.example.network.domain.repository.ProfileRepository

class GetUsersListUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(): List<ProfileModel> {
        return repo.getAllProfiles()
    }
}