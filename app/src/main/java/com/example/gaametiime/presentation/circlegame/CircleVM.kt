package com.example.gaametiime.presentation.circlegame

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.gaametiime.CircleGame
import com.example.gaametiime.domain.usecase.GetGameByIdUseCase
import com.example.gaametiime.domain.usecase.GetProfileInfoUseCase
import com.example.gaametiime.domain.usecase.SaveGameMsUseCase
import com.example.gaametiime.domain.usecase.SaveGameResultUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

/**
 * Класс вьюмодели для экрана игры кружок
 *
 * Дата: 24.12.2026
 *
 * Участник Даня
 */


class CircleVM(
    savedStateHandle: SavedStateHandle,
    private val saveGameMsUseCase: SaveGameMsUseCase,
    private val getGameByIdUseCase: GetGameByIdUseCase,
    private val getProfileInfoUseCase: GetProfileInfoUseCase,
    private val saveGameResultUseCase: SaveGameResultUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CircleState())
    val state: StateFlow<CircleState> = _state.asStateFlow()

    val gameID = savedStateHandle.toRoute<CircleGame>().gameId

    fun saveGameMs() {
        viewModelScope.launch {
            try {
                val game = getGameByIdUseCase(gameID)
                val userId = getProfileInfoUseCase().id
                val column = when (userId) {
                    game.creatorId -> PlayerType.CREATOR.correctColumn
                    game.guestId -> PlayerType.GUEST.correctColumn

                    else -> ""
                }

                saveGameMsUseCase(
                    gameId = game.id,
                    column = column,
                    msResult = _state.value.msResult
                )

                checkGameWin()

                _state.update { it.copy(isGameEnded = true) }
            } catch (e: Exception) {
                Log.e("Circle", e.message.toString())
                _state.update { it.copy(errorMsg = e.message.toString(), isGameEnded = true) }
            }
        }
    }

    init {
        timerLaunch()
    }

    fun timerLaunch() {
        viewModelScope.launch {
            _state.update { it.copy(timerState = true) }
            while (_state.value.timerState) {
                delay(1000.milliseconds)
                if (_state.value.seconds < 60) {
                    _state.update { it.copy(seconds = _state.value.seconds + 1) }
                } else _state.update { it.copy(seconds = 0, minutes = _state.value.minutes + 1) }
            }
        }
    }

    fun stopTimer() {
        viewModelScope.launch {
            val result: String = "${_state.value.minutes}:${_state.value.seconds}"

            _state.update { it.copy(msResult = result, timerState = false) }

            saveGameMs()
        }
    }

    fun checkGameWin() {
        viewModelScope.launch {
            val updatedGame = getGameByIdUseCase(gameID)

            if (updatedGame.creatorMs.isNotBlank() &&
                updatedGame.guestMs.isNotBlank()
            ) {
                val winId: String =
                    if (updatedGame.creatorMs < updatedGame.guestMs) updatedGame.creatorId else updatedGame.guestId
                try {
                    saveGameResultUseCase(gameId = gameID, winnerId = winId)
                } catch (e: Exception) {
                    Log.e("Circle", e.message.toString())
                }
            }
        }
    }

    fun errorClr() {
        _state.update { it.copy(errorMsg = "") }
    }
}