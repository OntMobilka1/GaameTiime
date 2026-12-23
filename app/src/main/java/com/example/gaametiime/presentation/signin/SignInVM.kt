package com.example.gaametiime.presentation.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gaametiime.domain.usecase.SignInUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInVM(
    private val signInUseCase: SignInUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SignInState())
    val state: StateFlow<SignInState> = _state.asStateFlow()

    fun onSignIn() {
        if (_state.value.mailInput.isNotBlank() &&
            _state.value.passInput.isNotBlank()
        )
            viewModelScope.launch {
                _state.update { it.copy(isLoading = true) }
                try {
                    signInUseCase(
                        mail = _state.value.mailInput,
                        pass = _state.value.passInput
                    )
                    _state.update { it.copy(isLoading = false, isAuthComplete = true) }
                } catch (e: Exception) {
                    _state.update { it.copy(isLoading = false, errorMsg = e.message.toString()) }
                }
            }
    }

    fun errorClr() {
        _state.update { it.copy(errorMsg = "") }
    }

    fun mailUpdate(newVal: String) {
        _state.update { it.copy(mailInput = newVal) }
    }

    fun passUpdate(newVal: String) {
        _state.update { it.copy(passInput = newVal) }
    }

}