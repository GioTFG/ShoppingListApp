package com.example.shoppinglist_app

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme

@Composable
fun ShoppingListScreen(
    list: ShoppingList,
    modifier: Modifier = Modifier,
    onAddProduct: () -> Unit = {},
    onProductClick: (ShoppingListEntry) -> Unit = {},
    onHistoryClick: () -> Unit = {},
    onCheckoutClick: () -> Unit = {},
    onBack: () -> Unit = {},
) {
    val isCurrent = list.date == null
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(
                resId = R.drawable.back_icon, contentDescription = "Go back",
                onClick = onBack
            ),
            text = if (isCurrent) "Current shopping list" else "${list.date} Shopping List"
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer),
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                items(list.list) { entry ->
                    ShoppingListEntryCard(
                        entry, modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        onClick = { onProductClick(entry) }
                    )
                }
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.End
            ) {
                IconButton(
                    onClick = onHistoryClick,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    ), modifier = Modifier.size(50.dp)
                ) {
                    Icon(
                        painterResource(R.drawable.calendar_icon),
                        contentDescription = "Check shopping list history",
                        modifier = Modifier.padding(3.dp)
                    )
                }
                if (isCurrent)
                    IconButton(
                        onClick = onAddProduct, colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            disabledContainerColor = MaterialTheme.colorScheme.tertiaryContainer
                        ), modifier = Modifier.size(50.dp)
                    ) {
                        Icon(
                            painterResource(R.drawable.add_icon),
                            contentDescription = "Add new product to the current shopping list"
                        )
                    }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.Start
            ) {
                if (isCurrent) {
                    IconButton(
                        onClick = onCheckoutClick, colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        ),
                        modifier = Modifier
                            .size(50.dp)
                    ) {
                        Icon(
                            painterResource(R.drawable.confirm_icon),
                            contentDescription = "Checkout the current shopping list",
                            modifier = Modifier.padding(3.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShoppingListScreenPreview() {
    ShoppingListAppTheme {
        ShoppingListScreen(
            list = ShoppingList(
//                date = LocalDate.parse("2026-12-29"),
                list = listOf(
                    ShoppingListEntry(
                        number = 5,
                        product = Product(
                            barcode = 10010, name = "Cereali buonissimissimi",
                            kcalPer100g = 100.0, brand = "Marca wow",
                            gramsPerPackage = 500, lastUpdate = "2026-12-29T11:22Z"
                        )
                    ),
                    ShoppingListEntry(
                        number = 2,
                        product = Product(
                            barcode = 10011, name = "Olè",
                            kcalPer100g = 10.0, gramsPerPackage = 1000
                        )
                    ),
                    ShoppingListEntry(
                        number = 1,
                        product = Product(
                            barcode = 10012, name = "Prova senza quantità",
                            kcalPer100g = 20.0
                        )
                    ),
                    ShoppingListEntry(
                        number = 100,
                        product = Product(
                            barcode = 10013, name = "Nome lunghissimissimo senza quantità",
                            kcalPer100g = 300.0, brand = "Ma il nome è proprio lungo eh"
                        )
                    )
                )
            ),
            modifier = Modifier.fillMaxSize(),
            onBack = { Log.d(DEBUG_TAG, "onBack run") },
            onAddProduct = { Log.d(DEBUG_TAG, "onAddProduct run") },
            onProductClick = {
                Log.d(
                    DEBUG_TAG, "onProductClick run" +
                            if (it.product.name != null) " for ${it.product.name}" else ""
                )
            },
            onHistoryClick = { Log.d(DEBUG_TAG, "onHistoryClick run") },
            onCheckoutClick = { Log.d(DEBUG_TAG, "onCheckoutClick run") },
        )
    }
}