package com.example.shoppinglist_app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import java.time.LocalDate

@Composable
fun DailyDiaryScreen(
    dayDiary: DayDiary,
    modifier: Modifier = Modifier,
    isToday: Boolean = false,
    onFoodClick: (ProductConsumation) -> Unit = {},
    onProfileClick: () -> Unit = {},
    onFoodAdd: () -> Unit = {},
    onHistoryClick: () -> Unit = {},
    onShoppingClick: () -> Unit = {},
    onRecipeClick: () -> Unit = {},
    onBack: () -> Unit = {},
) {
    val date = dayDiary.date
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TopBar(
            modifier = Modifier.fillMaxWidth(),
            leftButton = when (isToday) {
                false -> IconButtonInfo(R.drawable.back_icon, onBack,
                    "Go back")
                true -> null
            },
            text = when (isToday) {
                false -> "Diary: ${date.dayOfMonth}/${date.month.value}/${date.year}"
                true -> "Today's Diary"
            },
            rightButton = when (isToday) {
                true -> IconButtonInfo(
                    resId = R.drawable.profile_icon,
                    onClick = onProfileClick,
                    contentDescription = "Go to your profile"
                )
                false -> null
            }
        )
        Box(
            modifier = Modifier.fillMaxSize().padding(10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                IconButton(
                    onClick = onRecipeClick,
                    modifier = Modifier.size(50.dp)
                ) { Icon(
                    painter = painterResource(R.drawable.recipe_icon),
                    contentDescription = "Go to recipe AI",
                    modifier = Modifier
//                        .size(50.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(5.dp),
                ) }
                IconButton(
                    onClick = onShoppingClick,
                    modifier = Modifier.size(50.dp)
                ) { Icon(
                    painter = painterResource(R.drawable.cart_icon),
                    contentDescription = "Go to shopping list",
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(5.dp),
                ) }
                IconButton(
                    onClick = onHistoryClick,
                    modifier = Modifier.size(50.dp)
                ) { Icon(
                    painter = painterResource(R.drawable.calendar_icon),
                    contentDescription = "Go to diary history",
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(5.dp),
                ) }
                IconButton(
                    onClick = onFoodAdd,
                    modifier = Modifier.size(50.dp)
                ) { Icon(
                    painter = painterResource(R.drawable.add_icon),
                    contentDescription = "Add product to diary",
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .padding(5.dp),
                ) }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DailyDiaryScreenPreview() {
    ShoppingListAppTheme {
        DailyDiaryScreen(
            modifier = Modifier.fillMaxSize(),
            dayDiary = DayDiary(
                date = LocalDate.of(2026, 12, 27),
                kcalRequires = 2000,
                breakfastProducts = listOf(
                    ProductConsumation(
                        product = Product(
                            barcode = 10001,
                            kcalPer100g = 200.0, proteinPer100g = 10.0, carbsPer100g = 50.0,
                            fatsPer100g = 2.0,
                        ),
                        grams = 200,
                    )
                )
            ),
//            isToday = true,
        )
    }
}