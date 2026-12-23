package com.example.gaametiime.presentation.landing

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gaametiime.domain.usecase.GetProfileInfoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Класс вьюмодель для экрана лэндинг
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class LandingVM(
    private val getProfileInfoUseCase: GetProfileInfoUseCase
): ViewModel() {
    private val _state = MutableStateFlow(LandingState())
    val state: StateFlow<LandingState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val result = getProfileInfoUseCase()
                _state.update {
                    it.copy(
                        name = result.userName,
                        imgRes = result.userPic
                    )
                }
            } catch (e: Exception) {
                Log.e("VM", "Error")
            }
        }
    }
}