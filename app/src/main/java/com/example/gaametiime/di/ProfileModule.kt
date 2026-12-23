package com.example.gaametiime.di

import com.example.gaametiime.domain.usecase.GetProfileInfoUseCase
import com.example.gaametiime.domain.usecase.GetUserIdUseCase
import com.example.gaametiime.domain.usecase.GetUsersListUseCase
import com.example.network.data.repository.ProfileRepositoryImpl
import com.example.network.domain.repository.ProfileRepository
import org.koin.dsl.module

val ProfileModule = module {
    single<ProfileRepository> { ProfileRepositoryImpl() }

    factory { GetUserIdUseCase(get()) }
    factory { GetProfileInfoUseCase(get()) }
    factory { GetUsersListUseCase(get()) }
}