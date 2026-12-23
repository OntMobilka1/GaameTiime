package com.example.gaametiime

import android.app.Application
import com.example.gaametiime.di.AuthModule
import com.example.gaametiime.di.GameModule
import com.example.gaametiime.di.ProfileModule
import com.example.gaametiime.di.ViewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

/**
 * Класс приложения запуска иньекции зависимостей Koin
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            androidLogger(Level.DEBUG)
            modules(ViewModelModule, ProfileModule, AuthModule, GameModule)
        }
    }
}