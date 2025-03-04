package org.autorepair.presentation.loginsignup

data class LoginSignUpState(
    val formEnabled: Boolean,
    val isLoading: Boolean
) {
    companion object {
        val Init = LoginSignUpState(
            formEnabled = true,
            isLoading = false
        )
    }
}