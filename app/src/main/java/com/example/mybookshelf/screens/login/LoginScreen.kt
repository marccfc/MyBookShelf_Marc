package com.example.mybookshelf.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mybookshelf.R
import kotlin.system.exitProcess

@Composable
fun LoginScreen(loginViewModel: LoginViewModel, doLogin: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).safeDrawingPadding()) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            contentAlignment = Alignment.TopEnd) {
            Header()
            Logo(Modifier.align(Alignment.Center))
        }
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            contentAlignment = Alignment.TopCenter) {
            Body(doLogin, loginViewModel)
            Footer(Modifier.align(Alignment.BottomCenter))
        }
    }
}

@Composable
fun Header() {
    IconButton(
        onClick = { exitProcess(0) },
    ) {
        Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Cerrar",
            tint = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun Logo(modifier: Modifier) {
    Image(
        painter = painterResource(R.drawable.logo_levelup),
        contentDescription = "Logo de LevelUp",
        modifier = modifier.size(220.dp)
    )
}

@Composable
fun Body(goToLogin: (String) -> Unit, loginViewModel: LoginViewModel) {


    val userName by loginViewModel.userName.observeAsState("")
    val password by loginViewModel.password.observeAsState("")
    Column(modifier = Modifier
        .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        UserName(userName) { loginViewModel.onLoginChange(it, password) }
        Password(password) { loginViewModel.onLoginChange(userName, it) }
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            RegisterButton()
            LoginButton(userName, goToLogin)
        }
        HorizontalDivider(modifier = Modifier
            .padding(18.dp),
            thickness = 1.dp
        )
        SocialLogin()
    }
}

@Composable
fun Footer(modifier: Modifier) {
    Text(
        text = "Creado por Marc Giménez (v:1.0.0)",
        modifier = modifier.padding(bottom = 16.dp),
        color = MaterialTheme.colorScheme.onBackground
    )
}