package org.autorepair.presentation.loginsignup

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class LoginSignUpScreenModel : StateScreenModel<LoginSignUpState>(LoginSignUpState.Init) {

    private val mutableEvent: MutableSharedFlow<LoginSignUpEvent> = MutableSharedFlow()
    val events: SharedFlow<LoginSignUpEvent> = mutableEvent.asSharedFlow()


    fun onLoginClick() {
        screenModelScope.launch {
            mutableEvent.emit(LoginSignUpEvent.NavigateToLogin)
        }
    }

    fun onSignUpClick() {
        screenModelScope.launch {
            mutableEvent.emit(LoginSignUpEvent.NavigateToSignUp)
        }
    }
}