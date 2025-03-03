package org.autorepair.presentation.loginregister

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class LoginRegisterScreenModel : StateScreenModel<LoginRegisterState>(LoginRegisterState.Init) {

    private val mutableEvent: MutableSharedFlow<LoginRegisterEvent> = MutableSharedFlow()
    val events: SharedFlow<LoginRegisterEvent> = mutableEvent.asSharedFlow()


    fun onLoginClick() {
        screenModelScope.launch {
            mutableEvent.emit(LoginRegisterEvent.NavigateToLogin)
        }
    }

    fun onRegisterClick() {
        screenModelScope.launch {
            mutableEvent.emit(LoginRegisterEvent.NavigateToRegister)
        }
    }
}