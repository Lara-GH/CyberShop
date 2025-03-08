package org.autorepair.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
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
import org.autorepair.presentation.loginsignup.LoginSignUpEvent
import org.autorepair.presentation.loginsignup.LoginSignUpScreenModel

object LoginSignUpScreen : Screen {

    @Composable
    override fun Content() {
        LoginSignUpContent()
    }
}

@Composable
fun Screen.LoginSignUpContent() {
    val screenModel = getScreenModel<LoginSignUpScreenModel>()
    val state by screenModel.state.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val boxHeight = maxHeight
        Image(
            painter = painterResource(MR.images.login),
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
                Spacer(modifier = Modifier.height(boxHeight * 0.32f))
                Image(
                    painter = painterResource(MR.images.logo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.72f),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(boxHeight * 0.091f))

                Button(
                    onClick = { screenModel.onLoginClick() },
                    modifier = Modifier.fillMaxWidth(0.66f)
                        .height(boxHeight * 0.07f),
                    shape = RectangleShape
                ) {
                    Text(
                        text = stringResource(MR.strings.login2),
                        color = MaterialTheme.colorScheme.background,
                        style = TextStyle(
                            fontFamily = fontFamilyResource(MR.fonts.ChakraPetch.bold),
                            fontSize = 16.sp,
                        )
                    )
                }

                Spacer(modifier = Modifier.height(boxHeight * 0.018f))

                Button(
                    onClick = { screenModel.onSignUpClick() },
                    modifier = Modifier.fillMaxWidth(0.66f)
                        .height(boxHeight * 0.07f),
                    shape = RectangleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                ) {
                    Text(
                        text = stringResource(MR.strings.sign_up2),
                        color = MaterialTheme.colorScheme.secondary,
                        style = TextStyle(
                            fontFamily = fontFamilyResource(MR.fonts.ChakraPetch.bold),
                            fontSize = 16.sp,
                        )
                    )
                }
                Spacer(modifier = Modifier.height(boxHeight * 0.3f))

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
                is LoginSignUpEvent.NavigateToLogin -> navigator.replace(LoginScreen)
                is LoginSignUpEvent.NavigateToSignUp -> navigator.replace(SignUpScreen)
            }
        }
    }
}