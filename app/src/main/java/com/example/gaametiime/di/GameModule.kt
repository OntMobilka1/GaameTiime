package com.example.gaametiime.di

import com.example.gaametiime.domain.usecase.GetGameByIdUseCase
import com.example.gaametiime.domain.usecase.GetGamesListUseCase
import com.example.gaametiime.domain.usecase.JoinGameUseCase
import com.example.gaametiime.domain.usecase.SaveGameMsUseCase
import com.example.gaametiime.domain.usecase.SaveGameResultUseCase
import com.example.network.data.repository.GameRepositoryImpl
import com.example.network.domain.repository.GameRepository
import org.koin.dsl.module

val GameModule = module {
    single<GameRepository> { GameRepositoryImpl() }

    factory { GetGamesListUseCase(get()) }
    factory { GetGameByIdUseCase(get()) }
    factory { JoinGameUseCase(get()) }
    factory { SaveGameMsUseCase(get()) }
    factory { SaveGameResultUseCase(get()) }
}