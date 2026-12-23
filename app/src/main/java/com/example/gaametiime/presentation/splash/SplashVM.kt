package com.example.gaametiime.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gaametiime.domain.usecase.GetUserIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Класс вьюмодель для экрана сплеш
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class SplashVM(
    private val getUserIdUseCase: GetUserIdUseCase
): ViewModel() {

    private val _state = MutableStateFlow(SplashState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val result = getUserIdUseCase()
            _state.update { it.copy(userId = result.toString()) }
        }
    }

}