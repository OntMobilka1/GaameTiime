package com.example.gaametiime.di

import com.example.gaametiime.domain.usecase.SignInUseCase
import com.example.gaametiime.domain.usecase.SignUpUseCase
import com.example.network.data.repository.AuthRepositoryImpl
import com.example.network.domain.repository.AuthRepository
import org.koin.dsl.module

val AuthModule = module {
    single<AuthRepository> { AuthRepositoryImpl() }

    factory { SignUpUseCase(get()) }
    factory { SignInUseCase(get()) }
}