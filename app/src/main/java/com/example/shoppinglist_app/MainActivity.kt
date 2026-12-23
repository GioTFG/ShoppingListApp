package com.example.shoppinglist_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoppingListAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                        ShoppingApp(
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShoppingApp(modifier: Modifier = Modifier) {
//    LoginScreen(
//        modifier = modifier,
//        onLoginClick = { _, _ -> },
//        onLoginError = { _ -> },
//        onRegisterClick = {},
//    )

    //TODO: Parte per testare la UI senza la logica. Poi da togliere.
    LoginScreen(modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun ShoppingAppPreview() {
    ShoppingListAppTheme {
        ShoppingApp(modifier = Modifier.fillMaxSize())
    }
}