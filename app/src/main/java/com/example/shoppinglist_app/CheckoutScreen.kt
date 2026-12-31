package com.example.shoppinglist_app

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

@Composable
fun CheckoutScreen(
    shoppingList: ShoppingList,
    remainingBudget: Int,
    modifier: Modifier = Modifier,
    onConfirm: () -> Unit = {},
    onCancel: () -> Unit = {},
    onProductEdit: (ShoppingListEntry) -> Unit = {},
    onProductDelete: (ShoppingListEntry) -> Unit = {},
    onBack: () -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            Modifier.fillMaxWidth(),
            leftButton = IconButtonInfo(
                R.drawable.back_icon, onClick = onBack, contentDescription = "Go back"
            ),
            text = "Checkout"
        )
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("Remaining budget:", style = Typography.headlineSmall)
                            Text(
                                "%.2f€".format(remainingBudget / 100.0),
                                style = Typography.displayMedium,
                                fontWeight = FontWeight.Bold
                            )

                        }
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("Total:", style = Typography.headlineSmall)
                            Text(
                                "%.2f€".format(shoppingList.totalPrice() / 100.0),
                                style = Typography.displayMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Text(
                        "Products:", style = Typography.headlineSmall, textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        items(shoppingList.list) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Card(
                                    modifier = Modifier.weight(1f),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                                    ),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            it.product.name ?: "${it.product.barcode}",
                                            modifier = Modifier.weight(6f)
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.End,
                                            modifier = Modifier.weight(3f),
                                        ) {
                                            Text(
                                                "⨯${it.number}",
                                                fontWeight = FontWeight.Bold,
                                                style = Typography.labelLarge,
                                                maxLines = 1, textAlign = TextAlign.Center,
                                                modifier = Modifier.weight(1f),
                                            )
                                            if (it.pricePerProduct != null) {
                                                Text(
                                                    "%.2f€".format(it.pricePerProduct * it.number / 100.0),
                                                    style = Typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1, textAlign = TextAlign.End,
                                                    modifier = Modifier.weight(2f),
                                                )
                                            } else {
                                                Row(
                                                    horizontalArrangement = Arrangement.End,
                                                    modifier = Modifier.weight(2f)
                                                ) {
                                                    Icon(
                                                        painter = painterResource(R.drawable.warning_icon),
                                                        contentDescription = "Warning: price missing!",
                                                        modifier = Modifier.size(30.dp),
                                                        tint = MaterialTheme.colorScheme.error,
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Spacer(Modifier.padding(4.dp))
                                    IconButton(
                                        onClick = { onProductEdit(it) },
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                        )
                                    ) {
                                        Icon(
                                            painterResource(R.drawable.edit_icon),
                                            contentDescription = "Edit product",
                                            modifier = Modifier.padding(5.dp),
                                        )
                                    }
                                    IconButton(
                                        onClick = { onProductDelete(it) },
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                        )
                                    ) {
                                        Icon(
                                            painterResource(R.drawable.trash_icon),
                                            contentDescription = "Delete product",
                                            modifier = Modifier.padding(5.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        IconButton(
                            onClick = onConfirm,
                            enabled = !shoppingList.isAPriceMissing(),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            )
                        ) {
                            Icon(
                                painterResource(R.drawable.confirm_icon),
                                contentDescription = "Confirm checkout",
                                modifier = Modifier.padding(3.dp)
                            )
                        }
                        Spacer(Modifier.size(8.dp))
                        IconButton(
                            onClick = onCancel,
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer
                            )
                        ) {
                            Icon(
                                painterResource(R.drawable.cancel_icon),
                                contentDescription = "Cancel checkout",
                                modifier = Modifier.padding(3.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckoutScreenPreview() {
    ShoppingListAppTheme {
        CheckoutScreen(
            shoppingList = shoppingLists[1],
            remainingBudget = 5000,
            modifier = Modifier.fillMaxSize(),
            onConfirm = { Log.d(DEBUG_TAG, "onConfirm run") },
            onCancel = { Log.d(DEBUG_TAG, "onCancel run") },
            onProductEdit = { Log.d(DEBUG_TAG, "onConfirm run on ${it.product.name}") },
            onProductDelete = { Log.d(DEBUG_TAG, "onProductDelete run on ${it.product.name}") },
            onBack = { Log.d(DEBUG_TAG, "onBack run") },
        )
    }
}