package org.autorepair.presentation.loginregister

sealed interface LoginRegisterEvent {
    data object NavigateToLogin : LoginRegisterEvent
    data object NavigateToRegister : LoginRegisterEvent
}