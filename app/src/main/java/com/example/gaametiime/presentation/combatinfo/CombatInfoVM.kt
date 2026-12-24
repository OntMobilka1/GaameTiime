package com.example.gaametiime.presentation.combatinfo

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.gaametiime.CombatInfo
import com.example.gaametiime.domain.usecase.GetGameByIdUseCase
import com.example.gaametiime.domain.usecase.GetUsersListUseCase
import com.example.gaametiime.domain.usecase.JoinGameUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Класс вьюмодели для экрана комбат инфо
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */


class CombatInfoVM(
    savedStateHandle: SavedStateHandle,
    private val getGameByIdUseCase: GetGameByIdUseCase,
    private val getUsersListUseCase: GetUsersListUseCase,
    private val joinGameUseCase: JoinGameUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CombatInfoState())
    val state: StateFlow<CombatInfoState> = _state.asStateFlow()

    val gameID = savedStateHandle.toRoute<CombatInfo>().gameId

    init {
        viewModelScope.launch {
            try {
                val result = getGameByIdUseCase(gameID)
                val users = getUsersListUseCase()

                val hostData = users.find { it.id == result.creatorId }
                val guestData = users.find { it.id == result.guestId }

                _state.update {
                    it.copy(
                        gameId = result.id,
                        gameName = result.name,
                        gameStatus = result.status,
                        gameWinPrice = result.winPrice,
                        hostName = hostData?.userName ?: "Loading...",
                        hostImg = hostData?.userPic ?: "",
                        guestName = guestData?.userName ?: "No opponent",
                        guestImg = guestData?.userPic ?: "",
                        gameCategory = result.category,
                        gameDescription = result.description,
                        dateFrom = result.dateFrom,
                        dateTo = result.dateTo
                    )
                }
            } catch (e: Exception) {
                Log.e("VM", "Bad news, Walter...")
            }
        }
    }

    fun onJoin() {
        viewModelScope.launch {
            try {
                joinGameUseCase(gameId = gameID)
                _state.update { it.copy(isJoined = true) }
            } catch (e: Exception) {
                Log.e("vm", "Error")
            }
        }
    }


    fun checkedStateUpd() {
        _state.update { it.copy(checkedState = !it.checkedState) }
    }
}