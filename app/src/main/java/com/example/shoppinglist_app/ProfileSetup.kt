package com.example.shoppinglist_app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

enum class ActivityLevel(val multiplier: Double) {
    // Appunti: Questo è un enum di associazione:
    //          Oltre a dichiarare i possibili valori, ne definisce per
    //          ognuno di essi altri valori associati.
    SEDENTARY(1.2), LIGHT(1.375),
    MODERATE(1.55), INTENSE(1.725),
}

data class ProfileInfo(
    val name: String,
    val age: Int,
    val gender: Char,
    val height: Int, // In cm
    val weight: Int, // In kg
    val activityLevel: ActivityLevel,
    val budget: Int, // In centesimi di euro
)

@Composable
fun ProfileSetupScreen(
    modifier: Modifier = Modifier,
    onConfirmClick: (info: ProfileInfo) -> Unit = { _ -> },
    onBack: () -> Unit = {},
) {
    val nameState = rememberTextFieldState()
    //TODO: Vedere come gestire user input per i vari tipi di dato

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(R.drawable.back_icon),
            text = "Profile Setup"
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Setup your profile", style = Typography.displaySmall)
            Spacer(Modifier.size(24.dp))
            OutlinedTextField(
                nameState, label = { Text("Name") }, lineLimits = TextFieldLineLimits.SingleLine,
                modifier = Modifier.fillMaxWidth(0.75f)
            )
            Row(
                modifier = Modifier.fillMaxWidth(0.75f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                NumberField(
                    modifier = Modifier.fillMaxWidth(),
                    label = "Age", validCondition = { num -> num in 14..100}
                )
                //TODO: Vedi dropdown menu per gli enums
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ProfileSetupScreenPreview() {
    ShoppingListAppTheme {
        ProfileSetupScreen(modifier = Modifier.fillMaxSize())
    }
}