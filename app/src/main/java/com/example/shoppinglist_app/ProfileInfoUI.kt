package com.example.shoppinglist_app

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography
import java.util.Locale

@Composable
fun ProfileInfoUi(
    username: String, profileInfo: ProfileInfo,
    modifier: Modifier = Modifier,
    onEdit: (ProfileInfo) -> Unit = {},
    onBack: () -> Unit = {}
) {
    Column(
        modifier = modifier.background(MaterialTheme.colorScheme.primaryContainer),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(
                resId = R.drawable.back_icon, onClick = onBack, contentDescription = "Go back"
            ),
            text = "Your profile",
            rightButton = IconButtonInfo(
                resId = R.drawable.edit_icon, onClick = { onEdit(profileInfo) },
                contentDescription = "Edit your profile"
            )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                profileInfo.name, style = Typography.displayMedium,
                fontWeight = FontWeight.Bold
            )
            ProfileInfoEntry("Username: ", username)
            ProfileInfoEntry("Email: ", "TODO:[Inserire campo email]")
            Spacer(Modifier.size(32.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    ProfileInfoEntry("Age: ", "${profileInfo.age} years old")
                    ProfileInfoEntry("Height: ", "${profileInfo.height} cm")
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.End,
                ) {
                    ProfileInfoEntry("Gender: ", "${profileInfo.gender}")
                    ProfileInfoEntry("Weight: ", "${profileInfo.weight} kg")
                }
            }
            Spacer(Modifier.size(12.dp))
            ProfileInfoEntry("Activity level: ", profileInfo.activityLevel.name)
            ProfileInfoEntry("Monthly budget: ",
                String.format(Locale.ENGLISH,
                    "%.2f €", profileInfo.budget / 100.0))
        }
    }
}

@Composable
fun ProfileInfoEntry(label: String, value: String) {
    Text(buildAnnotatedString {
        // Per avere più stili nello stesso testo: https://developer.android.com/develop/ui/compose/quick-guides/content/style-parts-text#style_parts_of_text_2
        withStyle(Typography.labelLarge.toSpanStyle()) { append(label) }
        withStyle(Typography.bodyMedium.toSpanStyle()) { append(value) }
    })
}

@Preview(showBackground = true)
@Composable
fun ProfileInfoUiPreview() {
    ShoppingListAppTheme(darkTheme = true) {
        ProfileInfoUi(
            username = "arcibobis",
            ProfileInfo(
                name = "Arcimboldo", age = 22, gender = 'M', height = 210, weight = 100,
                activityLevel = ActivityLevel.Light, budget = 10_000_000__01
            ),
            modifier = Modifier.fillMaxSize(),
            onEdit = { Log.d(DEBUG_TAG, "ProfileInfoUI: onEdit run") },
            onBack = { Log.d(DEBUG_TAG, "ProfileInfoUI: onBack run") },
        )
    }
}