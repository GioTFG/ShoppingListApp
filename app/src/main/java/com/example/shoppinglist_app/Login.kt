package com.example.shoppinglist_app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

//TODO: LoginViewModel, capire come gestire database utenti

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginClick: (username: String, password: String) -> Unit = { _, _ -> },
    onLoginError: (e: Exception) -> Unit = { _ -> },
    onRegisterClick: () -> Unit = {},
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val usernameState = rememberTextFieldState()
        val passwordState = rememberTextFieldState()

        Text(
            "Welcome to the app!", //TODO: Messaggio di benvenuto decente
            style = Typography.displayMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
        Spacer(Modifier.size(50.dp))
        OutlinedTextField(
            state = usernameState,
            label = { Text("Username") },
            lineLimits = TextFieldLineLimits.SingleLine
        )
        OutlinedSecureTextField(
            state = passwordState,
            label = { Text("Password") },
        )
        Spacer(Modifier.size(20.dp))
        ElevatedButton(
            onClick = {
                onLoginClick(
                    usernameState.text.toString(),
                    passwordState.text.toString()
                )
            },
            enabled = usernameState.text.isNotEmpty() && passwordState.text.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(0.75f)
        ) { Text("Login") }
        Spacer(Modifier.size(40.dp))
        Button(
            onClick = onRegisterClick
        ) { Text("Or register here") }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    ShoppingListAppTheme {
        LoginScreen(
            modifier = Modifier.fillMaxSize(),
            onLoginClick = { _, _ -> },
            onLoginError = { _ -> },
            onRegisterClick = {},
        )
    }
}