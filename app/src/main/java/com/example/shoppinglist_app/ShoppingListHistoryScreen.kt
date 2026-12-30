package com.example.shoppinglist_app

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

@Composable
fun ShoppingListHistoryScreen(
    shoppingListHistory: List<ShoppingList>,
    budget: Int, currentMonth: Int,
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onListClick: (ShoppingList) -> Unit = {},
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(
                R.drawable.back_icon, onBack, "Go back"
            ),
            text = "Past shopping lists"
        )
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                val monthlyCentsSpent = shoppingListHistory
                    .filter { it.status == ShoppingListState.CONFIRMED }
                    .filter { it.date != null && it.date.month.value == currentMonth }
                    .sumOf { it.totalPrice() }
                Text("This month:", style = Typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(
                    "%.2f$ / %.2f$".format(monthlyCentsSpent / 100.0, budget / 100.0),
                    style = Typography.displaySmall, fontWeight = FontWeight.Bold,
                    color = if (monthlyCentsSpent > budget) MaterialTheme.colorScheme.error else
                        Color.Unspecified
                )
            } //TODO: Decidere se implementare o meno la cosa di avere più di una lista non confermata
              // Se decidi di sì, vedi quale aprire al login (ci sarebbe da salvare una data
              // anche per le planned).
              // Propendo per il NO.
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(shoppingListHistory.filter { it.date == null }) {
                    ShoppingListCard(
                        it, modifier = Modifier,
                        onClick = { onListClick(it) }
                    )
                }
                items(shoppingListHistory.filter { it.date != null }
                    .sortedByDescending { it.date }) {
                    ShoppingListCard(
                        it, modifier = Modifier,
                        onClick = { onListClick(it) }
                    )
                }
            }

        }
    }
}

@Composable
fun ShoppingListCard(
    shoppingList: ShoppingList,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    val date = shoppingList.date
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.Start,
            ) {
                val txt: String = shoppingList.getName()

                Text(txt, style = Typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    "${shoppingList.list.size} product" +
                            (if (shoppingList.list.size > 1) "s" else "")
                )
            }
            val priceText: String = when (shoppingList.status) {
                ShoppingListState.CONFIRMED,
                ShoppingListState.ACTIVE -> shoppingList.totalPriceAsString()

                else -> ""
            }
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.End,
            ) {
                Text(priceText, style = Typography.titleLarge, fontWeight = FontWeight.Bold)
                if (shoppingList.isAPriceMissing()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                    ) {
                        Icon(
                            painterResource(R.drawable.warning_icon), contentDescription = "",
                            modifier = Modifier
                                .size(30.dp)
                                .padding(5.dp),
                            tint = MaterialTheme.colorScheme.error
                        )
                        Text(
                            "A product is missing its price!", style = Typography.labelSmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShoppingListHistoryScreenPreview() {
    ShoppingListAppTheme() {
        ShoppingListHistoryScreen(
            shoppingListHistory = shoppingLists,
            budget = 1000, currentMonth = 12,
            onBack = { Log.d(DEBUG_TAG, "onBack run") },
            onListClick = {
                Log.d(DEBUG_TAG, "onListClick run for ${it.date ?: "current"} list")
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}