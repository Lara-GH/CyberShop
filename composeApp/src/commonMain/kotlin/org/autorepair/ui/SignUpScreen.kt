package org.autorepair.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import dev.icerock.moko.resources.compose.fontFamilyResource
import dev.icerock.moko.resources.compose.painterResource
import dev.icerock.moko.resources.compose.stringResource
import org.autorepair.MR
import org.autorepair.presentation.signup.SignUpEvent
import org.autorepair.presentation.signup.SignUpScreenModel
import org.autorepair.ui.features.SnackbarComponent
import org.autorepair.ui.manager.ManagerTabScreen
import org.autorepair.ui.mechanic.MechanicTabScreen
import org.autorepair.ui.theme.CustomTypography

object SignUpScreen : Screen {
    @Composable
    override fun Content() {
        SignUpContent()
    }
}

@Composable
fun Screen.SignUpContent() {
    val screenModel = getScreenModel<SignUpScreenModel>()
    val state by screenModel.state.collectAsState()

    val navigator = LocalNavigator.currentOrThrow
    val snackBarHostState = remember { SnackbarHostState() }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val boxHeight = maxHeight
        Image(
            painter = painterResource(MR.images.signup),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(boxHeight * 0.14f))
                Image(
                    painter = painterResource(MR.images.logo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.72f),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(boxHeight * 0.01f))
                SignUpHeader()
                Spacer(modifier = Modifier.height(boxHeight * 0.059f))
                SignUpForm(
                    enabled = state.formEnabled,
                    isLoading = state.isLoading,
                    email = state.email,
                    password = state.password,
                    confirmPassword = state.confirmPassword,
                    onEmailChange = screenModel::onEmailChanged,
                    onPasswordChange = screenModel::onPasswordChanged,
                    onConfirmPasswordChange = screenModel::onConfirmPasswordChanged,
                    onSignUpClick = screenModel::onSignUpClick,
                    boxHeight = boxHeight
                )
                Spacer(modifier = Modifier.height(boxHeight * 0.07f))
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(0.66f)
                        .height(58.dp),
                    shape = RectangleShape,
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)
                ) {
                    Text(
                        text = stringResource(MR.strings.next),
                        color = MaterialTheme.colorScheme.background,
                        style = TextStyle(
                            fontFamily = fontFamilyResource(MR.fonts.ChakraPetch.bold),
                            fontSize = 20.sp,
                        )
                    )
                }
                Spacer(modifier = Modifier.height(boxHeight * 0.015f))

                SignUpFooter(
                    onSignInClick = screenModel::onSignInClick
                )
                Spacer(modifier = Modifier.height(boxHeight * 0.06f))

                Row(
                    modifier = Modifier.fillMaxWidth(0.66f),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    Text(
                        text = stringResource(MR.strings.continue_with),
                        color = MaterialTheme.colorScheme.background,
                        style = TextStyle(
                            fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
                            fontSize = 16.sp,
                        )
                    )
                }

                Spacer(modifier = Modifier.height(boxHeight * 0.01f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.44f),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Image(
                        painter = painterResource(MR.images.google),
                        contentDescription = null,
                        modifier = Modifier
                            .size(44.dp),
                        contentScale = ContentScale.Crop
                    )
                    Image(
                        painter = painterResource(MR.images.fb),
                        contentDescription = null,
                        modifier = Modifier
                            .size(44.dp),
                        contentScale = ContentScale.Crop
                    )
                    Image(
                        painter = painterResource(MR.images.apple),
                        contentDescription = null,
                        modifier = Modifier
                            .size(44.dp),
                        contentScale = ContentScale.Crop
                    )
                }


                Spacer(modifier = Modifier.height(boxHeight * 0.1f))

                Text(
                    text = stringResource(MR.strings.version),
                    color = MaterialTheme.colorScheme.background,
                    style = TextStyle(
                        fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
                        fontSize = 14.sp,
                    )
                )
                Spacer(modifier = Modifier.height(boxHeight * 0.03f))
            }
        }
    }

    LaunchedEffect(true) {
        screenModel.events.collect { event ->
            when (event) {
                is SignUpEvent.NavigateToUserHome -> navigator.replace(UserTabScreen)
                is SignUpEvent.NavigateToMechanicHome -> navigator.replace(MechanicTabScreen)
                is SignUpEvent.NavigateToManagerHome -> navigator.replace(ManagerTabScreen)
                is SignUpEvent.NavigateToLogin -> navigator.replace(LoginScreen)
                is SignUpEvent.ShowSnackBar -> {
                    snackBarHostState.showSnackbar(event.text)
                }
            }
        }
    }
    SnackbarComponent(snackBarHostState)
}

@Composable
fun SignUpForm(
    enabled: Boolean,
    isLoading: Boolean,
    email: String,
    password: String,
    confirmPassword: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onSignUpClick: (String) -> Unit,
    boxHeight: Dp
) {
    val focusedField = remember { mutableStateOf(FocusedField.NONE) }

    Column(
        modifier = Modifier
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    focusedField.value = FocusedField.NONE // Сбросить фокус при нажатии вне полей
                })
            }
    ) {

        CustomTextField(
            modifier = Modifier.fillMaxWidth(0.66f)
                .height(70.dp),
            focusedField = focusedField.value,
            onFocusChanged = { field ->
                if (field == FocusedField.PASSWORD) focusedField.value = FocusedField.PASSWORD
            },
            enabled = enabled,
            value = password,
            onValueChange = onPasswordChange,
            labelText = stringResource(MR.strings.your_phone),
            textStyle1 = CustomTypography().body1,
            textStyle2 = CustomTypography().body2,
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
                unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                cursorColor = MaterialTheme.colorScheme.primary
            )
        )
        Spacer(modifier = Modifier.height(boxHeight * 0.023f))

        CustomTextField(
            modifier = Modifier.fillMaxWidth(0.66f)
                .height(70.dp),
            focusedField = focusedField.value,
            onFocusChanged = { field ->
                if (field == FocusedField.CONFIRMPASSWORD) focusedField.value =
                    FocusedField.CONFIRMPASSWORD
            },
            enabled = enabled,
            value = confirmPassword,
            onValueChange = onConfirmPasswordChange,
            labelText = stringResource(MR.strings.your_name),
            textStyle1 = CustomTypography().body1,
            textStyle2 = CustomTypography().body2,
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
                unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                cursorColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}

@Composable
fun SignUpHeader() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.background,
            fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
            text = stringResource(MR.strings.you_dont_seem)
        )
        Text(
            modifier = Modifier,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.background,
            fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
            text = stringResource(MR.strings.you_dont_seem_2)
        )
        Text(
            modifier = Modifier,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.background,
            fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
            text = stringResource(MR.strings.you_dont_seem_3)
        )
    }
}


@Composable
fun SignUpFooter(onSignInClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(0.66f),
        horizontalArrangement = Arrangement.End
    ) {

        ClickableText(
            text = AnnotatedString(stringResource(MR.strings.got_an_account)),
            style = TextStyle(
                color = MaterialTheme.colorScheme.background,
                fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
                fontSize = 14.sp
            ),
            onClick = {
                onSignInClick()
            })
        Spacer(modifier = Modifier.width(8.dp)) // отступ между текстами
        ClickableText(
            text = AnnotatedString(stringResource(MR.strings.log_in)),
            style = TextStyle(
                color = MaterialTheme.colorScheme.background,
                fontFamily = fontFamilyResource(MR.fonts.Roboto.regular),
                fontSize = 14.sp,
                textDecoration = TextDecoration.Underline
            ),
            onClick = {
                onSignInClick()
            })
    }
}