package com.example.shoppinglist_app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    onRegister: (username: String, email: String, password: String) -> Unit = { _, _, _ -> },
    onLogin: () -> Unit = {},
    onError: (e: Exception) -> Unit = {},
    onBack: () -> Unit = {},
) {
    val usernameState = rememberTextFieldState()
    val emailState = rememberTextFieldState()
    val passwordState = rememberTextFieldState()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .fillMaxWidth(),
            leftButton = IconButtonInfo(
                R.drawable.back_icon, onBack,
                "Back button"
            ),
            text = "Register a new account",
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                "Register a new account", style = Typography.displayMedium,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.size(24.dp))
            OutlinedTextField(
                usernameState, label = { Text("Username") },
                lineLimits = TextFieldLineLimits.SingleLine
            )
            OutlinedTextField(
                emailState, label = { Text("Email") }, lineLimits = TextFieldLineLimits.SingleLine
            )
            OutlinedSecureTextField(
                passwordState, label = { Text("Password") },
            )

            Spacer(Modifier.size(16.dp))
            Button(
                onClick = {
                    onRegister(
                        usernameState.text.toString(), emailState.text.toString(),
                        passwordState.text.toString()
                    )
                },
                modifier = Modifier.fillMaxWidth(0.75f)
            ) { Text("Register") }
            OutlinedButton(
                onClick = onLogin,
                modifier = Modifier.fillMaxWidth(0.75f),
            ) {
                Text("Or login to an existing account")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    ShoppingListAppTheme() {
        RegisterScreen(modifier = Modifier.fillMaxSize())
    }
}