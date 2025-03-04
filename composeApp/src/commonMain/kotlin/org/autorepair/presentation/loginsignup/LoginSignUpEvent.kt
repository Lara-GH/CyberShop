package org.autorepair.presentation.loginsignup

sealed interface LoginSignUpEvent {
    data object NavigateToLogin : LoginSignUpEvent
    data object NavigateToSignUp : LoginSignUpEvent
}