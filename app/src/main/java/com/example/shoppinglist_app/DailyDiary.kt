package com.example.shoppinglist_app

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist_app.ui.theme.ShoppingListAppTheme
import com.example.shoppinglist_app.ui.theme.Typography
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
                false -> IconButtonInfo(
                    R.drawable.back_icon, onBack,
                    "Go back"
                )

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
            modifier = Modifier
                .fillMaxSize(),
//                .padding(10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primaryContainer),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("Today's calories", style = Typography.headlineMedium)

                val kcalColor = when {
                    dayDiary.kcalConsumed < dayDiary.kcalRequired * 0.75 ->
                        Color(255, 235, 59)

                    dayDiary.kcalConsumed <= dayDiary.kcalRequired ->
                        Color(50, 200, 50)

                    else -> MaterialTheme.colorScheme.error //TODO: Vedere se c'è un modo migliore per gestire i colori
                }

                Text(
                    "${dayDiary.kcalConsumed}/${dayDiary.kcalRequired} kcal",
                    style = Typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = kcalColor,
                )
                if (dayDiary.kcalRequired > dayDiary.kcalConsumed)
                    Text(
                        "(${dayDiary.kcalRequired - dayDiary.kcalConsumed} kcal remaining)",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = kcalColor,
                    )
                Spacer(Modifier.size(64.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start,
                ) {
                    Text(
                        "Breakfast (${dayDiary.breakfastTotalKcal}/${dayDiary.kcalRequired * 0.25} kcal)",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.size(12.dp))
                    if (dayDiary.breakfastProducts.isNotEmpty()) {
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start,
                        ) {
                            items(dayDiary.breakfastProducts) {
                                ConsumedProductCard(
                                    it,
                                    modifier = Modifier.width(250.dp),
                                    onClick = { onFoodClick(it) },
                                )
                                Spacer(Modifier.size(12.dp))
                            }
                        }
                    } else {
                        AddSomethingCard("breakfast", Modifier.fillMaxWidth(), onFoodAdd)
                    }
                    Spacer(Modifier.size(32.dp))
                    Text(
                        "Lunch (${dayDiary.lunchTotalKcal}/${dayDiary.kcalRequired * 0.35} kcal)",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.size(12.dp))
                    if (dayDiary.lunchProducts.isNotEmpty()) {
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start,
                        ) {
                            items(dayDiary.lunchProducts) {
                                ConsumedProductCard(
                                    it,
                                    modifier = Modifier.width(250.dp),
                                    onClick = { onFoodClick(it) },
                                )
                                Spacer(Modifier.size(12.dp))
                            }
                        }
                    } else {
                        AddSomethingCard("lunch", Modifier.fillMaxWidth(), onFoodAdd)
                    }
                    Spacer(Modifier.size(32.dp))
                    Text(
                        "Dinner (${dayDiary.dinnerTotalKcal}/${dayDiary.kcalRequired * 0.30} kcal)",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.size(12.dp))
                    if (dayDiary.dinnerProducts.isNotEmpty()) {
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start,
                        ) {
                            items(dayDiary.dinnerProducts) {
                                ConsumedProductCard(
                                    it,
                                    modifier = Modifier.width(250.dp),
                                    onClick = { onFoodClick(it) },
                                )
                                Spacer(Modifier.size(12.dp))
                            }
                        }
                    } else {
                        AddSomethingCard("dinner", Modifier.fillMaxWidth(), onFoodAdd)
                    }
                    Spacer(Modifier.size(32.dp))
                    Text(
                        "Breaks (${dayDiary.breakTotalKcal}/${dayDiary.kcalRequired * 0.10} kcal)",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.size(12.dp))
                    if (dayDiary.breakProducts.isNotEmpty()) {
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Start,
                        ) {
                            items(dayDiary.breakProducts) {
                                ConsumedProductCard(
                                    it,
                                    modifier = Modifier.width(200.dp),
                                    onClick = { onFoodClick(it) },
                                )
                                Spacer(Modifier.size(12.dp))
                            }
                        }
                    } else {
                        AddSomethingCard("breaks", Modifier.fillMaxWidth(), onFoodAdd)
                    }
                }

            }
            if (isToday) {
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .fillMaxHeight(0.33f)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    IconButton(
                        onClick = onRecipeClick,
                        modifier = Modifier.size(50.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.recipe_icon),
                            contentDescription = "Go to recipe AI",
                            modifier = Modifier
//                        .size(50.dp)
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(5.dp),
                        )
                    }
                    IconButton(
                        onClick = onShoppingClick,
                        modifier = Modifier.size(50.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.cart_icon),
                            contentDescription = "Go to shopping list",
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(5.dp),
                        )
                    }
                    IconButton(
                        onClick = onHistoryClick,
                        modifier = Modifier.size(50.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.calendar_icon),
                            contentDescription = "Go to diary history",
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(5.dp),
                        )
                    }
                    IconButton(
                        onClick = onFoodAdd,
                        modifier = Modifier.size(50.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.add_icon),
                            contentDescription = "Add product to diary",
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(5.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AddSomethingCard(
    meal: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier,
        onClick = onClick ?: {}
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
        ) {
            Icon(
                painterResource(R.drawable.add_icon),
                contentDescription = "Add something",
                modifier = Modifier.size(50.dp)
            )
            Column {
                Text(
                    "No product eaten yet",
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
                Text(
                    "Add something you ate for $meal",
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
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
                kcalRequired = 2000.0,
                breakfastProducts = listOf(
                    ProductConsumation(
                        product = Product(
                            barcode = 10001,
                            kcalPer100g = 200.0, proteinPer100g = 10.0, carbsPer100g = 50.0,
                            fatsPer100g = 2.0,
                        ),
                        grams = 200,
                    ),
                    ProductConsumation(
                        product = Product(
                            barcode = 10001,
                            kcalPer100g = 200.0, proteinPer100g = 10.0, carbsPer100g = 50.0,
                            fatsPer100g = 2.0, imageId = R.drawable.calendar_icon,
                        ),
                        grams = 200,
                    ),
                    ProductConsumation(
                        product = Product(
                            barcode = 10001,
                            kcalPer100g = 200.0, proteinPer100g = 10.0, carbsPer100g = 50.0,
                            fatsPer100g = 2.0,
                        ),
                        grams = 200,
                    )
                ),
                lunchProducts = listOf(
                    ProductConsumation(
                        product = Product(
                            barcode = 10002, kcalPer100g = 100.0, proteinPer100g = 20.0,
                            carbsPer100g = 20.0, fatsPer100g = 1.0,
                        ), grams = 500
                    )
                )
            ),
            isToday = true,
            onFoodClick = {
                Log.d(DEBUG_TAG, "On food click run")
            },
            onFoodAdd = {
                Log.d(DEBUG_TAG, "On food add run")
            }
        )
    }
}