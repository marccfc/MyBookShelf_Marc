package com.example.mybookshelf.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mybookshelf.R

@Composable
fun UserName(userName:String, updateUserName: (String) -> Unit) {
    TextField(
        value = userName,
        onValueChange = { updateUserName(it) },
        placeholder = {
            Text(
                text = "Usuario",
                color = Color.Gray,
                fontStyle = FontStyle.Italic
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
    )
}

@Composable
fun Password(password: String, updatePassword: (String) -> Unit) {
    var passVisibility by rememberSaveable { mutableStateOf(false) }
    TextField(
        value = password,
        onValueChange = { updatePassword(it) },
        placeholder = {
            Text(
                text = "Contraseña",
                color = Color.Gray,
                fontStyle = FontStyle.Italic
            )
        },
        trailingIcon = {
            val eyeIcon = if(passVisibility) R.drawable.ic_visible
            else R.drawable.ic_not_visible
            Icon(
                painter = painterResource(eyeIcon),
                contentDescription = if (passVisibility) "Contraseña visible"
                else "Contraseña oculta",
                    modifier = Modifier.clickable {
                        passVisibility = !passVisibility
                    }
            )
        },
        visualTransformation = if (passVisibility) VisualTransformation.None
        else PasswordVisualTransformation(),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
    )
}

@Composable
fun RegisterButton() {
    Button(
        onClick = { /* Registrar nuevo usuario */ },
        modifier = Modifier.width(100.dp)
    ) {
        Text("Registro")
    }
}

@Composable
fun LoginButton(userName: String, goToLogin: (String) -> Unit) {
    Button(
        onClick = {goToLogin(userName)},
        modifier = Modifier.width(100.dp)
    ) {
        Text("Entrar")
    }
}
@Composable
fun SocialLogin() {
    Row(modifier = Modifier
        .clickable { /* Iniciar sesión con Google */ }
    ) {
        Image(
            painter = painterResource(R.drawable.google_logo),
            contentDescription = "Google logo",
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = "Iniciar sesión con Google",
            color = MaterialTheme.colorScheme.onBackground,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}