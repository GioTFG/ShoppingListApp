package com.example.shoppinglist_app

import android.util.Log
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

data class IconButtonInfo(
    @param:DrawableRes val resId: Int, // Ho aggiunto param come consigliato dal warning del
    // compilatore, dato che segnalava possibili modifiche
    // al comportamento dell'annotazione in futuro.
    // https://developer.android.com/reference/kotlin/androidx/annotation/package-summary
    val onClick: (() -> Unit)? = null,
    val contentDescription: String? = null,
)

@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    leftButton: IconButtonInfo? = null,
    text: String? = null,
    rightButton: IconButtonInfo? = null
) {
    Row(
        modifier = modifier
            .background(MaterialTheme.colorScheme.tertiaryContainer)
            .padding(10.dp, 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        if (leftButton != null) {
            IconButton(onClick = leftButton.onClick ?: {}) {
                Icon(
                    painter = painterResource(leftButton.resId),
                    contentDescription = leftButton.contentDescription,
                )
            }
        }

        if (text != null) {
            Text(text, style = Typography.headlineSmall, fontWeight = FontWeight.Bold)
        }

        if (rightButton != null) {
            IconButton(onClick = rightButton.onClick ?: {}) {
                Icon(
                    painter = painterResource(rightButton.resId),
                    contentDescription = rightButton.contentDescription,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TopBarPreview() {
    ShoppingListAppTheme {
        TopBar(
            Modifier.fillMaxWidth(),
            IconButtonInfo(
                R.drawable.back_icon, {}, "blabla"
            ),
            "Prova",
            IconButtonInfo(
                R.drawable.ic_launcher_foreground, {}, "ciao"
            )
        )
    }
}


// Composable che è l'equivalente per gli Int di quello che è il classico TextField per le stringhe
// Ho cercato la documentazione ma non ho trovato nulla di built-in, solo cose custom.
// Quindi faccio la mia cosa custom.
@Composable
fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    validCondition: (Int) -> Boolean = { _ -> true },
    label: String? = null

) {
    val fieldInt = value.toIntOrNull()

    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = { input ->
            if (input.all { it.isDigit() }) {
                onValueChange(input)
            }
        },
        label = if (label != null) {
            { Text(label) }
        } else null,
        isError = value.isNotEmpty() && !(fieldInt?.let(validCondition) ?: false),
        // https://kotlinlang.org/docs/scope-functions.html#let
        // Per usare ?. e ?:
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Preview(showBackground = true)
@Composable
fun NumberFieldPreview() {
    ShoppingListAppTheme {
        var value by rememberSaveable { mutableStateOf("") }
        NumberField(
            value = value,
            onValueChange = { input ->
                value = input

            },
            modifier = Modifier.fillMaxWidth(),
            label = "Prova",
            validCondition = { num -> num in 14..100 }
        )
    }
}

@Composable
fun ConsumedProductCard(
    consumedProduct: ProductConsumation,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    Card(
        modifier = modifier,
        onClick = onClick ?: {}
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            if (consumedProduct.product.imageId != null)
                Image(
                    painterResource(consumedProduct.product.imageId),
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.Start,
            ) {
                if (consumedProduct.product.name == null) Text(
                    "Barcode:",
                    style = Typography.labelLarge
                )
                Text(
                    text = consumedProduct.product.name
                        ?: consumedProduct.product.barcode.toString(),
                    style = Typography.titleLarge,
                    modifier = Modifier,
                )
            }
            Column(
                modifier = Modifier.padding(vertical = 5.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.End,
            ) {
                Text("${consumedProduct.grams} g")
                Text("${consumedProduct.totalKcal} kcal")
            }
        }
    }
}

@Composable
fun ShoppingListEntryCard(
    entry: ShoppingListEntry,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val p = entry.product   // Per rendere meno verboso il codice
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    p.name ?: "#${p.barcode}", style = Typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                if (p.brand != null)
                    Text(buildAnnotatedString {
                        withStyle(Typography.labelLarge.toSpanStyle()) { append("by ") }
                        withStyle(Typography.bodyLarge.toSpanStyle()) { append(p.brand) }
                    })
            }
            Text(buildAnnotatedString {
                if (p.gramsPerPackage != null)
                    withStyle(Typography.headlineSmall.toSpanStyle()) {
                        append("${p.gramsPerPackage} g")
                    }
                withStyle(Typography.headlineMedium.toSpanStyle()) {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(" ⨯ ${entry.number}")
                    }
                }
            }, maxLines = 1, modifier = Modifier.padding(start = 12.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConsumedProductCardPreview() {
    ShoppingListAppTheme {
        ConsumedProductCard(
            ProductConsumation(
                product = Product(
                    barcode = 10010, name = "Cereali wow",
                    kcalPer100g = 150.0, // imageId = R.drawable.recipe_icon
                ), grams = 100
            ),
//            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview
@Composable
fun ShoppingListEntryCardPreview() {
    ShoppingListAppTheme {
        ShoppingListEntryCard(
            ShoppingListEntry(
                number = 5,
                product = Product(
                    barcode = 10010, name = "Cereali buonissimissimi",
                    kcalPer100g = 100.0, brand = "Marca wow",
                    gramsPerPackage = 500, lastUpdate = "2026-12-29T11:22Z"
                )
            ),
            onClick = { Log.d(DEBUG_TAG, "Product clicked") }
        )
    }
}