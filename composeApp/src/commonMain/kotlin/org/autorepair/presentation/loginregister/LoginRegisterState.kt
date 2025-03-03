package org.autorepair.presentation.loginregister

data class LoginRegisterState(
    val formEnabled: Boolean,
    val isLoading: Boolean
) {
    companion object {
        val Init = LoginRegisterState(
            formEnabled = true,
            isLoading = false
        )
    }
}