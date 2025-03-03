package org.autorepair.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.font.FontWeight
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
import org.autorepair.presentation.loginregister.LoginRegisterEvent
import org.autorepair.presentation.loginregister.LoginRegisterScreenModel

object LoginRegisterScreen : Screen {

    @Composable
    override fun Content() {
        LoginRegisterContent()
    }
}

@Composable
fun Screen.LoginRegisterContent() {
    val screenModel = getScreenModel<LoginRegisterScreenModel>()
    val state by screenModel.state.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(MR.images.login),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top, // Элементы будут выровнены по верхнему краю
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Spacer для отступа сверху в процентах от высоты Column

            Column(
                horizontalAlignment = Alignment.CenterHorizontally // Центрируем логотип и кнопки
            ) {
                Spacer(modifier = Modifier.weight(0.32f))
                Image(
                    painter = painterResource(MR.images.logo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.72f),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.weight(0.088f))

                Button(
                    onClick = { /* Действие для первой кнопки */ },
                    modifier = Modifier.fillMaxWidth(0.65f)
                        .height(56.dp),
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

                Spacer(modifier = Modifier.weight(0.018f))

                Button(
                    onClick = { /* Действие для второй кнопки */ },
                    modifier = Modifier.fillMaxWidth(0.65f)
                        .height(56.dp),
                    shape = RectangleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                ) {
                    Text(
                        text = stringResource(MR.strings.register),
                        color = MaterialTheme.colorScheme.secondary,
                        style = TextStyle(
                            fontFamily = fontFamilyResource(MR.fonts.ChakraPetch.bold),
                            fontSize = 16.sp,
                        )
                    )
                }
                Spacer(modifier = Modifier.weight(0.358f))
            }
        }
    }


    LaunchedEffect(true) {
        screenModel.events.collect { event ->
            when (event) {
                is LoginRegisterEvent.NavigateToLogin -> navigator.replace(LoginScreen)
                is LoginRegisterEvent.NavigateToRegister -> navigator.replace(SignUpScreen)
            }
        }
    }
}