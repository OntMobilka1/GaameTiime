package com.example.gaametiime.presentation.discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gaametiime.domain.usecase.GetGamesListUseCase
import com.example.gaametiime.domain.usecase.GetUsersListUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Класс вьюмодели для экрана дискавер
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */


class DiscoverVM(
    private val getGamesListUseCase: GetGamesListUseCase,
    private val getUsersListUseCase: GetUsersListUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(DiscoverState())
    val state: StateFlow<DiscoverState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val gamesList = getGamesListUseCase()
                val usersList = getUsersListUseCase()

                _state.update {
                    it.copy(
                        gamesList = gamesList,
                        usersList = usersList
                    )
                }
            } catch (e: Error) {

            }
        }
    }
}