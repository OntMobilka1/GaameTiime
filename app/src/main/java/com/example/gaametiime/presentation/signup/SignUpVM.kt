package com.example.gaametiime.presentation.signup

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gaametiime.domain.usecase.SignUpUseCase
import com.example.network.domain.model.ProfileModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Класс вьюмодель для экрана регитрации
 *
 * Дата: 23.12.2026
 *
 * Участник номер 1
 */

class SignUpVM(
    private val signUpUseCase: SignUpUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SignUpState())
    val state: StateFlow<SignUpState> = _state.asStateFlow()

    fun onSignUp() {
        if (Patterns.EMAIL_ADDRESS.matcher(_state.value.mailInput).matches() &&
            _state.value.passInput == _state.value.passConfirm
        ) {

            _state.update { it.copy(isLoading = true) }
            viewModelScope.launch {
                try {
                    signUpUseCase(
                        mail = _state.value.mailInput,
                        pass = _state.value.passInput,
                        profileModel = ProfileModel(
                            userName = _state.value.userName,
                            fullName = _state.value.fullName,
                            phoneNumber = _state.value.phoneNumber
                        )
                    )
                    _state.update { it.copy(isLoading = false, isRegComplete = true) }
                } catch (e: Exception) {
                    _state.update { it.copy(isLoading = false, errorMsg = e.message.toString()) }
                }
            }
        } else {
            _state.update { it.copy(errorMsg = "Bad Email") }
        }
    }


    fun errorClr() {
        _state.update { it.copy(errorMsg = "") }
    }
    fun fullNameUpdate(newVal: String) {
        _state.update { it.copy(fullName = newVal) }
    }

    fun usrNameUpdate(newVal: String) {
        _state.update { it.copy(userName = newVal) }
    }

    fun phoneUpdate(newVal: String) {
        _state.update { it.copy(phoneNumber = newVal) }
    }

    fun mailUpdate(newVal: String) {
        _state.update { it.copy(mailInput = newVal) }
    }

    fun passUpdate(newVal: String) {
        _state.update { it.copy(passInput = newVal) }
    }

    fun passConfUpd(newVal: String) {
        _state.update { it.copy(passConfirm = newVal) }
    }

}