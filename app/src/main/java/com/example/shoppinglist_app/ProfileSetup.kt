package com.example.shoppinglist_app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

enum class ActivityLevel(val multiplier: Double) {
    // Appunti: Questo è un enum di associazione:
    //          Oltre a dichiarare i possibili valori, ne definisce per
    //          ognuno di essi altri valori associati.
    Sedentary(1.2), Light(1.375),
    Moderate(1.55), Intense(1.725),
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
    initialValues: ProfileInfo? = null
) {
    //TODO: Prendi valore iniziale da parametri perché se il profilo è in modifica vanno
    // auto-inseriti i valori correnti
    val nameState = rememberTextFieldState(initialValues?.name ?: "")
    var ageInput: String by rememberSaveable {
        mutableStateOf(
            initialValues?.age?.toString() ?: ""
        )
    }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var chosenActivityLevel: ActivityLevel? by rememberSaveable {
        mutableStateOf(initialValues?.activityLevel)
    }
    var chosenGender: Char? by rememberSaveable { mutableStateOf(initialValues?.gender) }
    var heightInput: String by rememberSaveable {
        mutableStateOf(
            initialValues?.height?.toString() ?: ""
        )
    }
    var weightInput: String by rememberSaveable {
        mutableStateOf(
            initialValues?.weight?.toString() ?: ""
        )
    }
    var budgetInput: String by rememberSaveable {
        mutableStateOf(
            (initialValues?.budget?.div(100.0))?.toString() ?: ""
        )
    }

    val ageInt = ageInput.toIntOrNull()
    val heightInt = heightInput.toIntOrNull()
    val weightInt = weightInput.toIntOrNull()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(
                R.drawable.back_icon,
                onBack,
                "Go back",
            ),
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
                    value = ageInput,
                    onValueChange = { num ->
                        ageInput = num
                    },
                    modifier = Modifier.weight(1f),
                    label = "Age", validCondition = { num -> num in 14..100 }
                )
                Row( // Layout ispirato da https://developer.android.com/develop/ui/compose/components/radio-button?hl=en#create-basic
                    modifier = Modifier
                        .weight(2f)
                        .selectableGroup()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text("Sex:", style = Typography.headlineSmall)
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(
                                selected = chosenGender == 'F',
                                onClick = { chosenGender = 'F' },
                                role = Role.RadioButton,
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        RadioButton(
                            selected = chosenGender == 'F',
                            onClick = null,
                        )
                        Text("F", style = Typography.titleLarge)
                    }
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(
                                selected = chosenGender == 'M',
                                onClick = { chosenGender = 'M' },
                                role = Role.RadioButton,
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        RadioButton(
                            selected = chosenGender == 'M',
                            onClick = null,
                        )
                        Text("M", style = Typography.titleLarge)
                    }
                }
            }
            Spacer(Modifier.size(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(0.75f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                NumberField(
                    value = heightInput,
                    onValueChange = { num ->
                        heightInput = num
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 10.dp),
                    validCondition = { num -> num in 120..230 },
                    label = "Height",
                )
                NumberField(
                    value = weightInput,
                    onValueChange = { num ->
                        weightInput = num
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 10.dp),
                    validCondition = { num -> num in 30..250 },
                    label = "Weight",
                )
            }
            Spacer(Modifier.size(12.dp))
            Box(
                modifier = Modifier.fillMaxWidth(0.75f)
            ) {
                Button(
                    onClick = { expanded = !expanded },
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                ) {
//                Text(chosenActivityLevel?.name ?: "Activity level")
                    Text("Activity level: " + (chosenActivityLevel?.name ?: "select one"))
                    Icon(
                        painter = when (expanded) {
                            false -> painterResource(R.drawable.arrow_drop_down_rounded)
                            true -> painterResource(R.drawable.arrow_drop_up_rounded)
                        },
                        contentDescription = "Choose an activity level",
                        modifier = Modifier.size(30.dp)
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                ) {
                    ActivityLevel.entries.forEach {
                        DropdownMenuItem(
                            text = { Text(it.name) },
                            onClick = {
                                chosenActivityLevel = it
                                expanded = false
                            }
                        )
                    }
                }
            }
            Spacer(Modifier.size(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(0.75f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                OutlinedTextField(
                    value = budgetInput,
                    onValueChange = { budgetInput = it },
                    label = { Text("Budget") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.weight(18f),
                    isError = budgetInput.isNotEmpty() && !budgetInput
                        .replace(',', '.')
                        .matches(Regex("\\d+(\\.\\d{1,2})?"))
                )
                Spacer(Modifier.weight(1f))
                Text("€", style = Typography.headlineMedium, modifier = Modifier.weight(2f))
            }
            Spacer(Modifier.size(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(0.75f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Button(
                    onClick = {
                        nameState.edit { replace(0, length, "") }
                        ageInput = ""
                        chosenGender = null
                        heightInput = ""
                        weightInput = ""
                        chosenActivityLevel = null
                        budgetInput = ""
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Reset") }
                Spacer(Modifier.weight(0.2f))
                Button(
                    onClick = {
                        onConfirmClick(
                            ProfileInfo(
                                name = nameState.text.toString(),
                                age = ageInt!!, // Garantito dall'enabled
                                gender = chosenGender!!,
                                height = heightInt!!,
                                weight = weightInt!!,
                                activityLevel = chosenActivityLevel!!,
                                budget = (budgetInput.toBigDecimal() * 100.toBigDecimal()).intValueExact()
                            )
                        )
                    },
                    enabled = nameState.text.isNotEmpty()
                            && ageInt != null && ageInt in 14..100
                            && chosenGender != null
                            && heightInt != null && heightInt in 120..230
                            && weightInt != null && weightInt in 30..250
                            && chosenActivityLevel != null
                            && budgetInput.isNotEmpty()
                            && budgetInput.replace(',', '.')
                        .matches(Regex("\\d+(\\.\\d{1,2})?")),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Confirm")
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ProfileSetupScreenPreview() {
    ShoppingListAppTheme {
        ProfileSetupScreen(
            modifier = Modifier.fillMaxSize(),
            initialValues = ProfileInfo(
                name = "Prova",
                age = 33,
                gender = 'F',
                height = 200,
                weight = 90,
                activityLevel = ActivityLevel.Sedentary,
                budget = 2000
            )
        )
    }
}