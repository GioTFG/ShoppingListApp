package com.example.shoppinglist_app

import android.util.Log
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography

@Composable
fun ProductInfo(
    product: Product,
    modifier: Modifier = Modifier,
    onEdit: (newData: Product) -> Unit = {},
    onDelete: () -> Unit = {},
    onBack: () -> Unit = {},
    confirmButtonInfo: IconButtonInfo? = null,
) {
    Column(
        modifier = modifier.padding(10.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (product.imageId != null) {
            Image(
                painter = painterResource(product.imageId),
                contentDescription = null,
                Modifier.size(150.dp),
            )
            Spacer(Modifier.size(24.dp))
        }
        if (product.name != null) {
            Text(
                product.name, style = Typography.displayMedium
            )
        } else {
            Text(
                "Product #${product.barcode}", style = Typography.displaySmall
            )
        }
        if (product.brand != null) {
            Text(
                "by ${product.brand}"
            )
        }
        Spacer(Modifier.size(24.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
        ) {
            if (product.gramsPerPackage != null)
                ProductInfoRow("Grams per package:", "${product.gramsPerPackage} g")
            if (product.gramsPerPortion != null)
                ProductInfoRow("Grams per portion:", "${product.gramsPerPortion} g")
            ProductInfoRow(
                "Kcal per 100g:", "${product.kcalPer100g} kcal",
                note = if (product.areKcalUserInput) " (input by user)" else null
            )
            ProductInfoRow(
                "Proteins per 100g:", "${product.proteinPer100g} g",
                note = if (product.areProteinUserInput) " (input by user)" else null
            )
            ProductInfoRow(
                "Carbohydrates per 100g:", "${product.carbsPer100g} g",
                note = if (product.areCarbsUserInput) " (input by user)" else null
            )
            ProductInfoRow(
                "Fats per 100g:", "${product.fatsPer100g} g",
                note = if (product.areFatsUserInput) " (input by user)" else null
            )
        }
        Spacer(Modifier.size(24.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ActionButton(
                R.drawable.edit_icon, "Edit", modifier = Modifier.weight(1f),
                onClick = { onEdit(product) },
            )
            ActionButton(
                R.drawable.trash_icon, "Delete", modifier = Modifier.weight(1f),
                onClick = onDelete
            )
            ActionButton(
                R.drawable.back_icon, "Back", modifier = Modifier.weight(1f),
                onClick = onBack
            )
        }
        if (confirmButtonInfo != null)
            ActionButton(
                confirmButtonInfo.resId, label = confirmButtonInfo.contentDescription ?: "",
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                onClick = confirmButtonInfo.onClick ?: {}
            )
    }
}

@Composable
fun ProductInfoRow(
    name: String,
    value: String,
    modifier: Modifier = Modifier,
    note: String? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(name, style = Typography.labelMedium)
        Canvas(
            // Tecnica presa da https://stackoverflow.com/questions/68789204/how-do-i-make-a-dotted-dashed-line-in-jetpack-compose
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
                .height(1.dp)
        ) {
            drawLine(
                color = Color.Gray,
                start = Offset(0f, size.height / 2),
                end = Offset(size.width, size.height / 2),
                strokeWidth = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 3.dp.toPx())),
            )
        }
        Text(value, style = Typography.bodyMedium)
        if (note != null)
            Text(note, style = Typography.bodySmall)
    }
}

@Composable
fun ActionButton(
    @DrawableRes icon: Int,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    TextButton(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.textButtonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        )
    ) {
        Icon(
            painterResource(icon), contentDescription = null,
            modifier = Modifier.size(30.dp)
        )
        Spacer(Modifier.size(4.dp))
        Text(label, style = Typography.labelSmall)
    }

}


@Preview(showBackground = true)
@Composable
fun ProductInfoPreview() {
    ShoppingListAppTheme {
        ProductInfo(
            Product(
                barcode = 10010, name = "Cereali buonissimi", brand = "Azienda bella wow",
                kcalPer100g = 200.0, gramsPerPackage = 200, gramsPerPortion = 20,
                proteinPer100g = 20.0, fatsPer100g = 0.0, carbsPer100g = 50.0,
                areCarbsUserInput = true, lastUpdate = "2026-12-28T11:18:00Z",
                imageId = R.drawable.recipe_icon
            ),
            onEdit = { Log.d(DEBUG_TAG, "onEdit run") },
            onBack = { Log.d(DEBUG_TAG, "onBack run") },
            onDelete = { Log.d(DEBUG_TAG, "onDelete run") },
            confirmButtonInfo = IconButtonInfo(
                resId = R.drawable.confirm_icon, onClick = { Log.d(DEBUG_TAG, "onConfirm run") },
                contentDescription = "Confirm"
            )
        )
    }
}